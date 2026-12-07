package Composite;

import java.util.*;

public class FileSystemViewerApplication {
    public static void main(String[] args) {
        File l1 = new File("file1");
        File l2 = new File("file2");
        File l3 = new File("file3");
        File l4 = new File("file4");
        File l5 = new File("file5");

        Folder c1 = new Folder("folder1");
        Folder c2 = new Folder("folder2");
        Folder c3 = new Folder("folder3");

        c1.addCom(l1);
        c1.addCom(c2);
        c1.addCom(c3);

        c2.addCom(l2);
        c2.addCom(l3);
        c3.addCom(l4);
        c3.addCom(l5);

        c1.showName();
    }
}
