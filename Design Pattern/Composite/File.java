package Composite;

import java.util.*;

public class File implements FileSystemComponent {
    String fileName;
    public File(String fName) {
        this.fileName = fName;
    }

    @Override
    public void showName() {
        System.out.println("File Name: " + fileName);
    }
}
