package edu.iastate.cs2280.hw4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * @author Rylan Larson
 */

public class Main {
    public static void main(String[] args) {

        if (args.length < 1) {
            System.out.println("Usage: java -jar Main.jar <input_file>");
            return;
        }

        List<String> list = new ArrayList<>();
        File file = new File(args[0]);
        String message;
        String treeString;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                list.add(scanner.nextLine());
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
            return;
        }

        //The binary message is always the last line
        message = list.remove(list.size() - 1);

        //if there are mulitple lines append them together but preserve the newline
        if (list.size() > 1) {
            String treeString1 = list.get(0);
            String treeString2 = list.get(1);

            treeString = treeString1 + "\n" + treeString2;

        } else {
            treeString = list.get(0);
        }

        MsgTree.resetStaticCharIdx();
        MsgTree root = new MsgTree(treeString);

        System.out.println();
        System.out.println("Character      code");
        System.out.println("-----------------------");
        MsgTree.printCodes(root, "");

        System.out.println();
        System.out.println("MESSAGE: ");
        root.decode(root, message);

        System.out.println();
        System.out.println();
        root.statistics();

    }
}


