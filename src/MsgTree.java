

public class MsgTree {

    public char payloadChar;
    public MsgTree left;
    public MsgTree right;
    /*Can use a static char idx to the tree string for recursive
    solution, but it is not strictly necessary*/
    private static int staticCharIdx = 0;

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

    //Constructor for a single node with null children
    public MsgTree(char payloadChar){

        this.payloadChar = payloadChar;
        this.left = null;
        this.right = null;

    }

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
            System.out.printf("%5s     %s%n", display, code);
        } else {
            root.printCodes(root.left, code + "0");
            root.printCodes(root.right, code + "1");
        }

    }

    public static void decode(MsgTree codes, String msg) {

        StringBuilder result = new StringBuilder();
        MsgTree current = codes;

        for(int i = 0; i < msg.length(); i++){

            if(msg.charAt(i) == '0') {
                current = current.left;
            } else {
                current = current.right;
            }

            if(current.left == null && current.right == null){
                result.append(current.payloadChar);
                current = codes;
            }

        }

        System.out.print(result);

    }


}
