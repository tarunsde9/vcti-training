package Composite;

import java.util.*;

public class Folder implements FileSystemComponent {
    String folderName;
    List<FileSystemComponent> components;
    public Folder(String fName) {
        this.folderName = fName;
        this.components = new ArrayList<>();
    }

    @Override
    public void showName() {
        System.out.println("Folder Name: " + folderName);
        for(FileSystemComponent c: components) {
            c.showName();
        }
    }

    public void addCom(FileSystemComponent newCom) {
        components.add(newCom);
    }
}
