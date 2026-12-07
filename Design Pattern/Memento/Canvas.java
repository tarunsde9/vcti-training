package Memento;

import java.util.ArrayList;

import java.util.List;

import java.util.List;

import java.util.Stack;

public class Canvas {

    private List<Shape> shapes = new ArrayList<>();

    public void addShape(Shape shape) {
        shapes.add(shape);
        System.out.println("Added: " + shape);
    }

    public CanvasState saveState() {
        return new CanvasState(shapes);
    }

    public void restoreState(CanvasState state) {
        shapes = new ArrayList<>(state.getShapes());
    }

    public void display() {
        System.out.println("Canvas: " + shapes);
    }
}
