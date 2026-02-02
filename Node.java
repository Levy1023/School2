/**
 * Node class represents a single node in the Binary Search Tree
 * Each node contains an integer value and references to left and right child nodes
 */
public class Node {
    // Instance variables
    int value;          // The data value stored in this node
    Node left;          // Reference to the left child node
    Node right;         // Reference to the right child node
    
    /**
     * Constructor to create a new node with the given value
     * @param value The integer value to store in this node
     */
    public Node(int value) {
        this.value = value;
        this.left = null;
        this.right = null;
    }
}
