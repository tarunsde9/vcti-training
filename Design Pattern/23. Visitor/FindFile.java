package Visitor;

import java.util.ArrayList;

import java.util.List;

public class FindFile implements Visitor {

    private String targetName;
    private boolean found = false;

    public FindFile(String targetName) {
        this.targetName = targetName;
    }

    @Override
    public void visit(File file) {
        if (file.getName().equalsIgnoreCase(targetName)) {
            System.out.println("File found: " + file.getName());
            found = true;
        }
    }

    @Override
    public void visit(Directory directory) {
        for (Element element : directory.getElements()) {
            element.accept(this);
        }
    }

    public boolean isFound() {
        return found;
    }
}
