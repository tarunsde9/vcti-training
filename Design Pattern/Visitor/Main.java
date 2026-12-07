package Visitor;

import java.util.ArrayList;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Create files
        File file1 = new File("file1.txt", 10);
        File file2 = new File("file2.txt", 20);
        File file3 = new File("file3.txt", 30);

        // Create directories
        Directory root = new Directory("Root");
        Directory documents = new Directory("Documents");

        // Add files to directories
        root.addElement(file1);

        documents.addElement(file2);
        documents.addElement(file3);

        root.addElement(documents);

        // 1. Print directory structure
        System.out.println("---- Directory Structure ----");
        root.accept(new PrintStructure());

        // 2. Calculate total size
        System.out.println("\n---- Total Size ----");
        TotalSize totalSize = new TotalSize();
        root.accept(totalSize);
        System.out.println("Total Size: " + totalSize.getTotalSize() + " KB");

        // 3. Find a file
        System.out.println("\n---- Find File ----");
        FindFile findFile = new FindFile("file3.txt");
        root.accept(findFile);

        if (!findFile.isFound()) {
            System.out.println("File not found.");
        }
    }
}
