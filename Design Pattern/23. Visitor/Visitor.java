package Visitor;

import java.util.ArrayList;

import java.util.List;

public interface Visitor {
    void visit(File file);
    void visit(Directory directory);
}
