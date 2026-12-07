package Memento;

import java.util.ArrayList;

import java.util.List;

import java.util.List;

import java.util.Stack;

public class CanvasState {
    private final List<Shape> shapes;


    public CanvasState(List<Shape> shapes) {
        this.shapes = List.copyOf(shapes);
    }

    public List<Shape> getShapes() {
        return shapes;
    }
}
