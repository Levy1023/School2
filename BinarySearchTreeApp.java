import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Main application class for Binary Search Tree operations
 * Provides a menu-driven interface for users to interact with the BST
 * 
 * @author Christopher Garcia
 * @version 1.0
 */
public class BinarySearchTreeApp {
    
    /**
     * Main method - entry point of the application
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create scanner for user input
        Scanner scanner = new Scanner(System.in);
        
        // Create binary search tree instance
        BinarySearchTree bst = new BinarySearchTree();
        
        // Flag to control the main loop
        boolean running = true;
        
        // Display welcome message
        System.out.println("========================================");
        System.out.println("  Binary Search Tree Application");
        System.out.println("========================================");
        System.out.println();
        
        // Main program loop
        while (running) {
            // Display menu
            displayMenu();
            
            // Get user choice
            int choice = getUserChoice(scanner);
            
            // Process user choice
            switch (choice) {
                case 1:
                    // Create binary search tree
                    handleCreateTree(bst);
                    break;
                    
                case 2:
                    // Add a node
                    handleAddNode(bst, scanner);
                    break;
                    
                case 3:
                    // Delete a node
                    handleDeleteNode(bst, scanner);
                    break;
                    
                case 4:
                    // Print InOrder
                    handlePrintInOrder(bst);
                    break;
                    
                case 5:
                    // Print PreOrder
                    handlePrintPreOrder(bst);
                    break;
                    
                case 6:
                    // Print PostOrder
                    handlePrintPostOrder(bst);
                    break;
                    
                case 7:
                    // Exit program
                    running = false;
                    handleExit();
                    break;
                    
                default:
                    // Invalid choice
                    System.out.println("Error: Invalid option. Please select 1-7.");
            }
            
            // Add spacing between operations
            System.out.println();
        }
        
        // Close scanner to prevent resource leak
        scanner.close();
    }
    
    /**
     * Displays the main menu options to the user
     */
    private static void displayMenu() {
        System.out.println("========================================");
        System.out.println("            MENU OPTIONS");
        System.out.println("========================================");
        System.out.println("1. Create a binary search tree");
        System.out.println("2. Add a node");
        System.out.println("3. Delete a node");
        System.out.println("4. Print nodes by InOrder");
        System.out.println("5. Print nodes by PreOrder");
        System.out.println("6. Print nodes by PostOrder");
        System.out.println("7. Exit program");
        System.out.println("========================================");
        System.out.print("Enter your choice (1-7): ");
    }
    
    /**
     * Gets and validates user's menu choice
     * Handles invalid input gracefully
     * @param scanner Scanner object for reading input
     * @return Valid menu choice (1-7) or -1 for invalid input
     */
    private static int getUserChoice(Scanner scanner) {
        try {
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline character
            return choice;
        } catch (InputMismatchException e) {
            // Handle non-integer input
            scanner.nextLine(); // Clear invalid input
            return -1;
        }
    }
    
    /**
     * Handles option 1: Create a binary search tree
     * Creates a balanced BST with values 1-7
     * @param bst The BinarySearchTree object
     */
    private static void handleCreateTree(BinarySearchTree bst) {
        System.out.println("\n--- Create Binary Search Tree ---");
        bst.createBalancedTree();
        System.out.println("\nTree structure:");
        System.out.println("       4");
        System.out.println("      / \\");
        System.out.println("     2   6");
        System.out.println("    / \\ / \\");
        System.out.println("   1  3 5  7");
    }
    
    /**
     * Handles option 2: Add a node
     * Prompts user for value and inserts it into the tree
     * @param bst The BinarySearchTree object
     * @param scanner Scanner object for reading input
     */
    private static void handleAddNode(BinarySearchTree bst, Scanner scanner) {
        System.out.println("\n--- Add a Node ---");
        
        // Check if tree exists
        if (bst.isEmpty()) {
            System.out.println("Warning: Tree is empty. Create a tree first (option 1)");
            return;
        }
        
        // Get value from user
        System.out.print("Enter the value for the new node: ");
        
        try {
            int value = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            // Insert the value
            bst.insert(value);
            
        } catch (InputMismatchException e) {
            // Handle invalid input
            scanner.nextLine(); // Clear invalid input
            System.out.println("Error: Invalid input. Please enter an integer value.");
        }
    }
    
    /**
     * Handles option 3: Delete a node
     * Prompts user for value and deletes the node from the tree
     * @param bst The BinarySearchTree object
     * @param scanner Scanner object for reading input
     */
    private static void handleDeleteNode(BinarySearchTree bst, Scanner scanner) {
        System.out.println("\n--- Delete a Node ---");
        
        // Check if tree exists
        if (bst.isEmpty()) {
            System.out.println("Error: Tree is empty. Nothing to delete.");
            return;
        }
        
        // Get value from user
        System.out.print("Enter the value of the node to delete: ");
        
        try {
            int value = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            // Delete the value
            bst.delete(value);
            
        } catch (InputMismatchException e) {
            // Handle invalid input
            scanner.nextLine(); // Clear invalid input
            System.out.println("Error: Invalid input. Please enter an integer value.");
        }
    }
    
    /**
     * Handles option 4: Print nodes by InOrder
     * Displays nodes in sorted order (left, root, right)
     * @param bst The BinarySearchTree object
     */
    private static void handlePrintInOrder(BinarySearchTree bst) {
        System.out.println("\n--- Print Nodes by InOrder ---");
        bst.printInOrder();
    }
    
    /**
     * Handles option 5: Print nodes by PreOrder
     * Displays nodes in pre-order (root, left, right)
     * @param bst The BinarySearchTree object
     */
    private static void handlePrintPreOrder(BinarySearchTree bst) {
        System.out.println("\n--- Print Nodes by PreOrder ---");
        bst.printPreOrder();
    }
    
    /**
     * Handles option 6: Print nodes by PostOrder
     * Displays nodes in post-order (left, right, root)
     * @param bst The BinarySearchTree object
     */
    private static void handlePrintPostOrder(BinarySearchTree bst) {
        System.out.println("\n--- Print Nodes by PostOrder ---");
        bst.printPostOrder();
    }
    
    /**
     * Handles option 7: Exit program
     * Displays goodbye message and terminates the application
     */
    private static void handleExit() {
        System.out.println("\n========================================");
        System.out.println("  Thank you for using BST Application!");
        System.out.println("========================================");
        System.out.println("Program terminated successfully.");
    }
}
