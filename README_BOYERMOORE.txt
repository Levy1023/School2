Boyer-Moore String Search Application
======================================

Author: Christopher Garcia
Course: Data Structures
Date: January 2025

DESCRIPTION
-----------
This Java application implements the Boyer-Moore string searching algorithm
using the bad character rule to search for patterns within the names of the
50 United States. The application provides a user-friendly menu interface
for displaying the text and performing pattern searches.

FILE INCLUDED
-------------
BoyerMooreSearch.java - Complete application with menu interface and algorithm

ALGORITHM OVERVIEW
------------------
The Boyer-Moore algorithm is an efficient string searching algorithm that:
1. Scans the pattern from right to left
2. Uses the bad character rule to skip comparisons
3. Achieves O(n/m) best case performance (n = text length, m = pattern length)

The Bad Character Rule:
- When a mismatch occurs, shift the pattern based on the rightmost occurrence
  of the mismatched character in the pattern
- If the character doesn't exist in the pattern, shift by the pattern length
- This allows the algorithm to skip unnecessary comparisons

SYSTEM REQUIREMENTS
-------------------
- Java Development Kit (JDK) 8 or higher
- Windows Operating System (or any OS with Java installed)
- Command Prompt or Terminal

COMPILATION INSTRUCTIONS
------------------------
1. Open Command Prompt (Windows) or Terminal
2. Navigate to the directory containing BoyerMooreSearch.java:
   cd path\to\java\file

3. Compile the Java file:
   javac BoyerMooreSearch.java

EXECUTION INSTRUCTIONS
----------------------
After compilation, run the application:
   java BoyerMooreSearch

MENU OPTIONS
------------
1. Display the text
   - Shows all 50 US state names in a formatted grid
   - Displays the concatenated search text
   - Shows total text length

2. Search
   - Prompts for a search pattern
   - Uses Boyer-Moore bad character rule to search
   - Displays all match indices
   - Shows matches with surrounding context
   - Reports number of matches found

3. Exit program
   - Terminates the application gracefully

SAMPLE USAGE SCENARIOS
----------------------

Example 1: Basic Search
-----------------------
1. Select option 1 to display all states
2. Select option 2 to search
3. Enter pattern: "New"
   Expected results: Matches in "New Hampshire", "New Jersey", "New Mexico", "New York"
   Indices will be displayed for each occurrence

Example 2: Case-Sensitive Search
---------------------------------
1. Select option 2
2. Enter pattern: "new"
   Expected result: No matches (search is case-sensitive)

Example 3: Partial State Name
------------------------------
1. Select option 2
2. Enter pattern: "Carolina"
   Expected results: Matches in "North Carolina" and "South Carolina"

Example 4: Single Character
----------------------------
1. Select option 2
2. Enter pattern: "a"
   Expected results: Multiple matches throughout various state names

Example 5: Complete State Name
-------------------------------
1. Select option 2
2. Enter pattern: "California"
   Expected result: One match at the beginning of the text

UNDERSTANDING THE OUTPUT
------------------------
When a match is found, the application displays:
1. Total number of matches
2. List of all starting indices
3. Each match with context showing surrounding text
4. The matched portion is shown in [brackets]

Example output:
Number of matches: 2
Indices of matches: [45, 123]

Index 45: ...Arkansas [California] Colorado...
Index 123: ...(context with match)...

ALGORITHM EFFICIENCY
--------------------
Time Complexity:
- Best case: O(n/m) where n = text length, m = pattern length
- Average case: O(n)
- Worst case: O(nm) (rare with bad character rule)

Space Complexity:
- O(k) where k = alphabet size (256 for ASCII)
- Bad character table uses fixed 256-element array

The Boyer-Moore algorithm is particularly efficient for:
- Long patterns
- Large alphabets
- Texts where pattern doesn't occur frequently

HOW THE BAD CHARACTER RULE WORKS
---------------------------------
Step-by-step example:
Text:    "New York"
Pattern: "York"

1. Align pattern with text starting at position 0:
   New York
   York
   
2. Compare from right to left:
   - 'k' matches 'w'? NO (mismatch at position 3)
   
3. Apply bad character rule:
   - Bad character is 'w'
   - 'w' does not appear in "York"
   - Shift pattern by length (4 positions)
   
4. New alignment:
   New York
       York
   
5. Compare again from right to left:
   - All characters match!
   - Record index 4 as a match

ERROR HANDLING
--------------
The application handles:
- Invalid menu choices (non-numeric or out of range)
- Empty patterns
- Patterns longer than text
- Invalid character input
- Case sensitivity (uppercase/lowercase matters)

TESTING CHECKLIST
-----------------
✓ Compile without errors
✓ Menu displays correctly
✓ Option 1 shows all 50 states
✓ Option 2 accepts pattern input
✓ Search finds correct matches
✓ Indices are accurate
✓ Multiple matches handled correctly
✓ No matches handled gracefully
✓ Option 3 exits cleanly
✓ Invalid input handled properly

PATTERN SEARCH TIPS
--------------------
1. Search is case-sensitive:
   - "new" ≠ "New"
   - Use exact capitalization

2. Spaces are part of the text:
   - "New " will match differently than "New"

3. Common patterns to try:
   - State prefixes: "New", "North", "South", "West"
   - Common endings: "ia", "na", "ton"
   - Single letters: "a", "o", "i"
   - Complete names: "Texas", "Ohio", "Iowa"

ALGORITHM COMPARISON
--------------------
Boyer-Moore vs Naive Search:

Naive Search:
- Compares left to right
- Always shifts by 1 on mismatch
- O(nm) time complexity

Boyer-Moore (with bad character rule):
- Compares right to left
- Can skip multiple positions
- O(n/m) best case
- More efficient for long patterns

TROUBLESHOOTING
---------------
Problem: "javac is not recognized"
Solution: Ensure JDK is installed and added to system PATH

Problem: "Could not find or load main class"
Solution: Ensure .class file is in the same directory

Problem: No matches found when expected
Solution: Check case sensitivity and exact spelling

Problem: Pattern too long error
Solution: Ensure pattern is shorter than total text length

TECHNICAL DETAILS
-----------------
Text Composition:
- 50 state names concatenated with spaces
- Maintains original capitalization
- No special characters or punctuation
- Total length varies based on state names

Bad Character Table:
- 256-element array (full ASCII range)
- Stores rightmost occurrence of each character
- -1 indicates character not in pattern
- Built in O(m) time where m = pattern length

Search Process:
- Starts at position 0
- Compares pattern right to left
- Shifts pattern based on bad character rule
- Records all matches
- Returns list of indices

ACADEMIC INTEGRITY
------------------
This code is original work created for educational purposes.
All algorithms are implemented from scratch based on standard
textbook descriptions of the Boyer-Moore algorithm.

ADDITIONAL NOTES
----------------
- Application works on any platform with Java installed
- Portable and standalone (no external dependencies)
- Efficient memory usage
- Clean, professional output formatting
- Comprehensive error handling
- Well-documented code

CONTACT
-------
For questions or issues, please contact your course instructor.
