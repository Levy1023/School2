import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

/**
 * Boyer-Moore String Search Application
 * 
 * This application implements the Boyer-Moore algorithm with the bad character rule
 * to search for patterns within the names of the 50 United States.
 * 
 * The bad character rule shifts the pattern based on the rightmost occurrence
 * of the mismatched character in the pattern, improving search efficiency.
 * 
 * @author Christopher Garcia
 * @version 1.0
 */
public class BoyerMooreSearch {
    
    // Text containing all 50 US state names separated by spaces
    private static String stateText;
    
    // Array containing individual state names for display purposes
    private static final String[] US_STATES = {
        "Alabama", "Alaska", "Arizona", "Arkansas", "California",
        "Colorado", "Connecticut", "Delaware", "Florida", "Georgia",
        "Hawaii", "Idaho", "Illinois", "Indiana", "Iowa",
        "Kansas", "Kentucky", "Louisiana", "Maine", "Maryland",
        "Massachusetts", "Michigan", "Minnesota", "Mississippi", "Missouri",
        "Montana", "Nebraska", "Nevada", "New Hampshire", "New Jersey",
        "New Mexico", "New York", "North Carolina", "North Dakota", "Ohio",
        "Oklahoma", "Oregon", "Pennsylvania", "Rhode Island", "South Carolina",
        "South Dakota", "Tennessee", "Texas", "Utah", "Vermont",
        "Virginia", "Washington", "West Virginia", "Wisconsin", "Wyoming"
    };
    
    /**
     * Main method - entry point of the application
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Initialize the state text by concatenating all state names
        initializeStateText();
        
        // Create scanner for user input
        Scanner scanner = new Scanner(System.in);
        
        // Flag to control main program loop
        boolean running = true;
        
        // Display welcome message
        displayWelcome();
        
        // Main program loop
        while (running) {
            // Display menu and get user choice
            displayMenu();
            int choice = getUserChoice(scanner);
            
            // Process user selection
            switch (choice) {
                case 1:
                    // Display the text (all 50 states)
                    displayText();
                    break;
                    
                case 2:
                    // Search for a pattern
                    performSearch(scanner);
                    break;
                    
                case 3:
                    // Exit the program
                    running = false;
                    displayExit();
                    break;
                    
                default:
                    // Invalid choice
                    System.out.println("Error: Invalid option. Please select 1, 2, or 3.");
            }
            
            System.out.println(); // Add spacing between operations
        }
        
        // Close scanner to prevent resource leak
        scanner.close();
    }
    
    /**
     * Initializes the state text by concatenating all state names with spaces
     * This creates a single string containing all 50 states for searching
     */
    private static void initializeStateText() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < US_STATES.length; i++) {
            sb.append(US_STATES[i]);
            if (i < US_STATES.length - 1) {
                sb.append(" "); // Add space between state names
            }
        }
        stateText = sb.toString();
    }
    
    /**
     * Displays the welcome message when the application starts
     */
    private static void displayWelcome() {
        System.out.println("========================================");
        System.out.println("  Boyer-Moore String Search");
        System.out.println("  US States Pattern Finder");
        System.out.println("========================================");
        System.out.println();
    }
    
    /**
     * Displays the main menu options
     */
    private static void displayMenu() {
        System.out.println("========================================");
        System.out.println("            MENU OPTIONS");
        System.out.println("========================================");
        System.out.println("1. Display the text");
        System.out.println("2. Search");
        System.out.println("3. Exit program");
        System.out.println("========================================");
        System.out.print("Enter your choice (1-3): ");
    }
    
    /**
     * Gets and validates the user's menu choice
     * @param scanner Scanner object for reading input
     * @return Valid menu choice (1-3) or -1 for invalid input
     */
    private static int getUserChoice(Scanner scanner) {
        try {
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline character
            return choice;
        } catch (Exception e) {
            scanner.nextLine(); // Clear invalid input
            return -1;
        }
    }
    
    /**
     * Displays all 50 US state names
     * Shows both the formatted list and the actual search text
     */
    private static void displayText() {
        System.out.println("\n--- Display Text ---");
        System.out.println("\nAll 50 United States:");
        System.out.println("========================================");
        
        // Display states in a formatted grid (5 columns)
        for (int i = 0; i < US_STATES.length; i++) {
            System.out.printf("%-20s", US_STATES[i]);
            if ((i + 1) % 5 == 0) {
                System.out.println();
            }
        }
        
        System.out.println("\n========================================");
        System.out.println("\nSearch Text (concatenated):");
        System.out.println(stateText);
        System.out.println("\nText length: " + stateText.length() + " characters");
    }
    
    /**
     * Performs pattern search using Boyer-Moore algorithm
     * Prompts user for pattern, searches text, and displays results
     * @param scanner Scanner object for reading input
     */
    private static void performSearch(Scanner scanner) {
        System.out.println("\n--- Search ---");
        System.out.print("Enter a pattern to search for: ");
        String pattern = scanner.nextLine();
        
        // Validate pattern
        if (pattern == null || pattern.isEmpty()) {
            System.out.println("Error: Pattern cannot be empty.");
            return;
        }
        
        if (pattern.length() > stateText.length()) {
            System.out.println("Error: Pattern is longer than the text.");
            return;
        }
        
        System.out.println("\nSearching for pattern: \"" + pattern + "\"");
        System.out.println("Using Boyer-Moore algorithm with bad character rule...");
        
        // Perform search and get all match indices
        List<Integer> matches = boyerMooreSearch(stateText, pattern);
        
        // Display results
        System.out.println("\nSearch Results:");
        System.out.println("========================================");
        if (matches.isEmpty()) {
            System.out.println("No matches found.");
        } else {
            System.out.println("Number of matches: " + matches.size());
            System.out.println("Indices of matches: " + matches);
            
            // Display each match with context
            System.out.println("\nMatches with context:");
            for (int index : matches) {
                displayMatchContext(index, pattern.length());
            }
        }
    }
    
    /**
     * Implements the Boyer-Moore algorithm using the bad character rule
     * Searches for all occurrences of the pattern in the text
     * 
     * Algorithm steps:
     * 1. Build bad character table for the pattern
     * 2. Align pattern with text starting from position 0
     * 3. Compare pattern with text from right to left
     * 4. On mismatch, shift pattern based on bad character rule
     * 5. Record match if entire pattern matches
     * 6. Continue until end of text is reached
     * 
     * @param text The text to search in
     * @param pattern The pattern to search for
     * @return List of starting indices where pattern matches
     */
    private static List<Integer> boyerMooreSearch(String text, String pattern) {
        List<Integer> matches = new ArrayList<>();
        
        int textLength = text.length();
        int patternLength = pattern.length();
        
        // Build the bad character table
        int[] badCharTable = buildBadCharTable(pattern);
        
        int shift = 0; // Current position of pattern in text
        
        // Continue searching until pattern goes beyond text
        while (shift <= textLength - patternLength) {
            int j = patternLength - 1; // Start from rightmost character of pattern
            
            // Compare pattern with text from right to left
            while (j >= 0 && pattern.charAt(j) == text.charAt(shift + j)) {
                j--;
            }
            
            // If j becomes -1, we found a complete match
            if (j < 0) {
                matches.add(shift);
                
                // Shift pattern to align next character in text with its
                // last occurrence in pattern
                if (shift + patternLength < textLength) {
                    shift += patternLength - badCharTable[text.charAt(shift + patternLength)];
                } else {
                    shift += 1;
                }
            } else {
                // Mismatch occurred at position j
                // Get the bad character (character in text that caused mismatch)
                char badChar = text.charAt(shift + j);
                
                // Calculate shift using bad character rule
                int badCharShift = j - badCharTable[badChar];
                
                // Ensure we always move forward (at least by 1)
                shift += Math.max(1, badCharShift);
            }
        }
        
        return matches;
    }
    
    /**
     * Builds the bad character table for the Boyer-Moore algorithm
     * 
     * The bad character table stores the rightmost occurrence of each character
     * in the pattern. For characters not in the pattern, the value is -1.
     * 
     * This table is used to determine how far to shift the pattern when a
     * mismatch occurs.
     * 
     * @param pattern The pattern to build the table for
     * @return Array where index represents ASCII value and value represents
     *         rightmost position of that character in pattern (-1 if not present)
     */
    private static int[] buildBadCharTable(String pattern) {
        final int TABLE_SIZE = 256; // Size for ASCII characters
        int[] table = new int[TABLE_SIZE];
        
        // Initialize all positions to -1 (character not in pattern)
        for (int i = 0; i < TABLE_SIZE; i++) {
            table[i] = -1;
        }
        
        // Fill in the rightmost position of each character in the pattern
        for (int i = 0; i < pattern.length(); i++) {
            table[pattern.charAt(i)] = i;
        }
        
        return table;
    }
    
    /**
     * Displays a match with surrounding context for better readability
     * Shows characters before and after the match
     * 
     * @param matchIndex The starting index of the match
     * @param patternLength The length of the matched pattern
     */
    private static void displayMatchContext(int matchIndex, int patternLength) {
        final int CONTEXT_SIZE = 20; // Number of characters to show before/after
        
        // Calculate start and end positions for context
        int contextStart = Math.max(0, matchIndex - CONTEXT_SIZE);
        int contextEnd = Math.min(stateText.length(), matchIndex + patternLength + CONTEXT_SIZE);
        
        // Extract context
        String beforeMatch = stateText.substring(contextStart, matchIndex);
        String match = stateText.substring(matchIndex, matchIndex + patternLength);
        String afterMatch = stateText.substring(matchIndex + patternLength, contextEnd);
        
        // Display with formatting
        System.out.println("\nIndex " + matchIndex + ": ..." + beforeMatch + 
                          "[" + match + "]" + afterMatch + "...");
    }
    
    /**
     * Displays the exit message when the program terminates
     */
    private static void displayExit() {
        System.out.println("\n========================================");
        System.out.println("  Thank you for using Boyer-Moore Search!");
        System.out.println("========================================");
        System.out.println("Program terminated successfully.");
    }
}
