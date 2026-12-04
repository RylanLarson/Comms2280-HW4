package edu.iastate.cs2280.hw4;

/**
 * @author Rylan Larson
 */

public class MsgTree {

    public char payloadChar;
    public MsgTree left;
    public MsgTree right;
    /*Can use a static char idx to the tree string for recursive
    solution, but it is not strictly necessary*/
    private static int staticCharIdx = 0;
    public static double numChars = 0;
    public static double numBits = 0;


    /**
     * Creates a left and right branch when "^" is detected in the message
     * when there is no branch to create it assigns the leaf to whatever
     * char is at the staticCharIndex
     *
     * @param encodingString the tree in preorder for where "^" is a node
     */
    //Constructor building the tree from a string
    public MsgTree(String encodingString){
        char c = encodingString.charAt(staticCharIdx);
        staticCharIdx++;

        if (c == '^') {
            this.left = new MsgTree(encodingString);
            this.right = new MsgTree(encodingString);
        } else {
            this.payloadChar = c;
        }
    }

    //resets the index so that other new trees can be built
    public static void resetStaticCharIdx(){
        staticCharIdx = 0;
    }


    /**
     * creates a leaf node with null children
     *
     * @param payloadChar the character that is stored in the node
     */
    //Constructor for a single node with null children
    public MsgTree(char payloadChar){

        this.payloadChar = payloadChar;
        this.left = null;
        this.right = null;

    }

    /**
     *
     * recursive method that iterates through the tree and assigns a binary
     * code to a given character
     *
     * @param root current node
     * @param code the path in bits that the node traverses
     */
    //method to print characters and their binary codes
    public static void printCodes(MsgTree root, String code){


        if (root == null) {
            return;
        }

        //if both right and left node is null that must mean it
        //is a leaf, check for character and display it along
        //with the binary code created by the recursion in the else statement
        if(root.left == null && root.right == null){
            String display;
            if (root.payloadChar == '\n') {
                display = "\\n";
            } else if(root.payloadChar == ' '){
                display = "Space";
            } else {
                display = String.valueOf(root.payloadChar);
            }
            System.out.printf("%4s           %s%n", display, code);
        } else {
            printCodes(root.left, code + "0");
            printCodes(root.right, code + "1");
        }

    }


    /**
     *
     * Iterates through the binaray number that has been provided in file
     * then follows the binary tree until it is a leaf node and prints the
     * character
     *
     * @param codes the root of the tree
     * @param msg the encoded message as a string
     */
    public void decode(MsgTree codes, String msg) {

        StringBuilder result = new StringBuilder();
        MsgTree current = codes;


        for(int i = 0; i < msg.length(); i++){

            if(msg.charAt(i) == '0') {
                current = current.left;
                numBits++;
            } else {
                current = current.right;
                numBits++;
            }

            if(current.left == null && current.right == null){
                result.append(current.payloadChar);
                current = codes;
                numChars++;
            }

        }

        System.out.print(result);

    }

    /**
     * Prints the average bits per char and the estimated
     * space savings that this program produces
     */
    public void statistics() {

        double uncompressedBits = numChars * 16.0;
        double avgBitsChar = numBits/numChars;
        double spaceSave = (1.0 - (numBits/uncompressedBits)) * 100.0;

        System.out.println("STATISTICS: ");
        System.out.printf("Total Charectors: %.0f\n", numChars);
        System.out.printf("Avg bits/char: %.2f\n", avgBitsChar);
        System.out.printf("Space Savings: %.2f%%\n", spaceSave);
    }

}
