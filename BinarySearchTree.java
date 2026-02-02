/**
 * BinarySearchTree class implements a binary search tree data structure
 * Provides methods for insertion, deletion, and three types of traversal
 */
public class BinarySearchTree {
    // Root node of the binary search tree
    private Node root;
    
    /**
     * Constructor initializes an empty binary search tree
     */
    public BinarySearchTree() {
        this.root = null;
    }
    
    /**
     * Creates a balanced binary search tree with values 1 through 7
     * The tree structure is:
     *        4
     *       / \
     *      2   6
     *     / \ / \
     *    1  3 5  7
     */
    public void createBalancedTree() {
        // Clear any existing tree
        root = null;
        
        // Create the root node with value 4
        root = new Node(4);
        
        // Create left subtree
        root.left = new Node(2);
        root.left.left = new Node(1);
        root.left.right = new Node(3);
        
        // Create right subtree
        root.right = new Node(6);
        root.right.left = new Node(5);
        root.right.right = new Node(7);
        
        System.out.println("Binary search tree created successfully with values 1-7");
    }
    
    /**
     * Public method to insert a new value into the tree
     * @param value The value to insert
     */
    public void insert(int value) {
        root = insertRecursive(root, value);
        System.out.println("Node with value " + value + " added successfully");
    }
    
    /**
     * Private recursive helper method to insert a value
     * Maintains BST property: left children < parent < right children
     * @param current The current node being examined
     * @param value The value to insert
     * @return The updated node
     */
    private Node insertRecursive(Node current, int value) {
        // Base case: if current position is null, create new node here
        if (current == null) {
            return new Node(value);
        }
        
        // Recursive case: navigate to correct position
        if (value < current.value) {
            // Value is less than current, go left
            current.left = insertRecursive(current.left, value);
        } else if (value > current.value) {
            // Value is greater than current, go right
            current.right = insertRecursive(current.right, value);
        } else {
            // Value already exists, no insertion needed
            System.out.println("Warning: Value " + value + " already exists in the tree");
        }
        
        return current;
    }
    
    /**
     * Public method to delete a node with the specified value
     * @param value The value of the node to delete
     */
    public void delete(int value) {
        if (root == null) {
            System.out.println("Error: Tree is empty, cannot delete");
            return;
        }
        
        root = deleteRecursive(root, value);
        System.out.println("Node with value " + value + " deleted successfully");
    }
    
    /**
     * Private recursive helper method to delete a node
     * Handles three cases: node with no children, one child, or two children
     * @param current The current node being examined
     * @param value The value to delete
     * @return The updated node
     */
    private Node deleteRecursive(Node current, int value) {
        // Base case: value not found
        if (current == null) {
            System.out.println("Warning: Value " + value + " not found in tree");
            return null;
        }
        
        // Search for the node to delete
        if (value < current.value) {
            // Value is in left subtree
            current.left = deleteRecursive(current.left, value);
        } else if (value > current.value) {
            // Value is in right subtree
            current.right = deleteRecursive(current.right, value);
        } else {
            // Found the node to delete
            
            // Case 1: Node has no children (leaf node)
            if (current.left == null && current.right == null) {
                return null;
            }
            
            // Case 2: Node has one child
            if (current.left == null) {
                // Only right child exists
                return current.right;
            }
            if (current.right == null) {
                // Only left child exists
                return current.left;
            }
            
            // Case 3: Node has two children
            // Find the minimum value in the right subtree (inorder successor)
            int smallestValue = findMinValue(current.right);
            
            // Replace current node's value with successor's value
            current.value = smallestValue;
            
            // Delete the successor node
            current.right = deleteRecursive(current.right, smallestValue);
        }
        
        return current;
    }
    
    /**
     * Helper method to find the minimum value in a subtree
     * @param node The root of the subtree
     * @return The minimum value
     */
    private int findMinValue(Node node) {
        // Minimum value is the leftmost node
        while (node.left != null) {
            node = node.left;
        }
        return node.value;
    }
    
    /**
     * Public method to perform InOrder traversal
     * InOrder: Left -> Root -> Right
     * Results in sorted order for BST
     */
    public void printInOrder() {
        if (root == null) {
            System.out.println("Tree is empty");
            return;
        }
        
        System.out.print("InOrder Traversal: ");
        inOrderRecursive(root);
        System.out.println();
    }
    
    /**
     * Private recursive helper for InOrder traversal
     * @param node The current node
     */
    private void inOrderRecursive(Node node) {
        if (node != null) {
            inOrderRecursive(node.left);      // Visit left subtree
            System.out.print(node.value + " "); // Visit root
            inOrderRecursive(node.right);     // Visit right subtree
        }
    }
    
    /**
     * Public method to perform PreOrder traversal
     * PreOrder: Root -> Left -> Right
     * Used for creating a copy of the tree
     */
    public void printPreOrder() {
        if (root == null) {
            System.out.println("Tree is empty");
            return;
        }
        
        System.out.print("PreOrder Traversal: ");
        preOrderRecursive(root);
        System.out.println();
    }
    
    /**
     * Private recursive helper for PreOrder traversal
     * @param node The current node
     */
    private void preOrderRecursive(Node node) {
        if (node != null) {
            System.out.print(node.value + " "); // Visit root
            preOrderRecursive(node.left);      // Visit left subtree
            preOrderRecursive(node.right);     // Visit right subtree
        }
    }
    
    /**
     * Public method to perform PostOrder traversal
     * PostOrder: Left -> Right -> Root
     * Used for deleting the tree
     */
    public void printPostOrder() {
        if (root == null) {
            System.out.println("Tree is empty");
            return;
        }
        
        System.out.print("PostOrder Traversal: ");
        postOrderRecursive(root);
        System.out.println();
    }
    
    /**
     * Private recursive helper for PostOrder traversal
     * @param node The current node
     */
    private void postOrderRecursive(Node node) {
        if (node != null) {
            postOrderRecursive(node.left);     // Visit left subtree
            postOrderRecursive(node.right);    // Visit right subtree
            System.out.print(node.value + " "); // Visit root
        }
    }
    
    /**
     * Check if the tree is empty
     * @return true if tree is empty, false otherwise
     */
    public boolean isEmpty() {
        return root == null;
    }
}
