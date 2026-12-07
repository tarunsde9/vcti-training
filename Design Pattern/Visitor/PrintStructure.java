package Visitor;

import java.util.ArrayList;

import java.util.List;

public class PrintStructure implements Visitor {

    private int level = 0;

    @Override
    public void visit(File file) {
        System.out.println("  ".repeat(level) +
                "File: " + file.getName());
    }

    @Override
    public void visit(Directory directory) {
        System.out.println("  ".repeat(level) +
                "Directory: " + directory.getName());

        level++;

        for (Element element : directory.getElements()) {
            element.accept(this);
        }

        level--;
    }
}
