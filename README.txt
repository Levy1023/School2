Binary Search Tree Application
===============================

Author: Christopher Garcia
Course: Data Structures
Date: January 2025

DESCRIPTION
-----------
This Java application implements a Binary Search Tree (BST) data structure with a 
user-friendly menu-driven interface. Users can create a balanced BST, add nodes, 
delete nodes, and display the tree using three different traversal methods.

FILES INCLUDED
--------------
1. Node.java - Node class representing individual tree nodes
2. BinarySearchTree.java - BST implementation with all operations
3. BinarySearchTreeApp.java - Main application with menu interface
4. README.txt - This file with instructions

SYSTEM REQUIREMENTS
-------------------
- Java Development Kit (JDK) 8 or higher
- Windows Operating System (or any OS with Java installed)
- Command Prompt or Terminal

COMPILATION INSTRUCTIONS
------------------------
1. Open Command Prompt (Windows) or Terminal
2. Navigate to the directory containing the Java files:
   cd path\to\java\files

3. Compile all Java files:
   javac Node.java BinarySearchTree.java BinarySearchTreeApp.java

   OR compile them individually:
   javac Node.java
   javac BinarySearchTree.java
   javac BinarySearchTreeApp.java

EXECUTION INSTRUCTIONS
----------------------
After compilation, run the application:
   java BinarySearchTreeApp

MENU OPTIONS
------------
1. Create a binary search tree
   - Creates a balanced BST with values 1, 2, 3, 4, 5, 6, 7
   - Tree structure:
          4
         / \
        2   6
       / \ / \
      1  3 5  7

2. Add a node
   - Prompts for an integer value
   - Inserts the value into the existing tree
   - Maintains BST property (left < parent < right)

3. Delete a node
   - Prompts for the value to delete
   - Removes the node from the tree
   - Handles three cases: leaf node, one child, two children

4. Print nodes by InOrder
   - Displays: Left -> Root -> Right
   - Results in sorted order
   - Example: 1 2 3 4 5 6 7

5. Print nodes by PreOrder
   - Displays: Root -> Left -> Right
   - Example: 4 2 1 3 6 5 7

6. Print nodes by PostOrder
   - Displays: Left -> Right -> Root
   - Example: 1 3 2 5 7 6 4

7. Exit program
   - Terminates the application

SAMPLE USAGE
------------
Example 1: Basic Operations
1. Select option 1 to create the tree
2. Select option 4 to view InOrder (should show: 1 2 3 4 5 6 7)
3. Select option 2 to add a node (enter 8)
4. Select option 4 to view InOrder (should show: 1 2 3 4 5 6 7 8)
5. Select option 7 to exit

Example 2: Testing Deletion
1. Select option 1 to create the tree
2. Select option 3 to delete a node (enter 2)
3. Select option 4 to view InOrder (should show: 1 3 4 5 6 7)
4. Select option 7 to exit

Example 3: All Traversals
1. Select option 1 to create the tree
2. Select option 4 (InOrder: 1 2 3 4 5 6 7)
3. Select option 5 (PreOrder: 4 2 1 3 6 5 7)
4. Select option 6 (PostOrder: 1 3 2 5 7 6 4)
5. Select option 7 to exit

FEATURES
--------
- Clean, object-oriented design
- Comprehensive error handling
- Input validation for all user inputs
- Clear, descriptive output messages
- Well-documented code with comments
- Efficient recursive algorithms
- Proper memory management

ALGORITHM COMPLEXITY
--------------------
- Insert: O(log n) average, O(n) worst case
- Delete: O(log n) average, O(n) worst case
- Search: O(log n) average, O(n) worst case
- Traversal: O(n) for all three methods

ERROR HANDLING
--------------
The application handles the following errors:
- Invalid menu choices (non-numeric or out of range)
- Attempting operations on an empty tree
- Invalid input for node values
- Deleting non-existent nodes
- Adding duplicate values (warning displayed)

TESTING CHECKLIST
-----------------
✓ Create tree with values 1-7
✓ Display all three traversal methods
✓ Add nodes (single values, multiple values)
✓ Delete leaf nodes
✓ Delete nodes with one child
✓ Delete nodes with two children
✓ Delete root node
✓ Attempt invalid inputs
✓ Test with empty tree
✓ Exit program properly

TROUBLESHOOTING
---------------
Problem: "javac is not recognized as an internal or external command"
Solution: Ensure JDK is installed and added to system PATH

Problem: "Could not find or load main class BinarySearchTreeApp"
Solution: Ensure you compiled all files and are in the correct directory

Problem: NoClassDefFoundError
Solution: Make sure all three .class files are in the same directory

ADDITIONAL NOTES
----------------
- The initial tree is balanced for optimal performance
- Subsequent insertions maintain BST property but may create unbalanced tree
- All methods use recursion for elegant and efficient implementation
- The application is cross-platform compatible (Windows, Mac, Linux)

CONTACT
-------
For questions or issues, please contact your instructor.
