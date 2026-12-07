package Memento;

import java.util.ArrayList;

import java.util.List;

import java.util.List;

import java.util.Stack;

public class Main {
    static void main(String[] args) {
        Canvas canvas = new Canvas();
        HistoryManager history = new HistoryManager();

        // Add Circle
        history.save(canvas);
        canvas.addShape(Shape.CIRCLE);
        canvas.display();

        // Add Square
        history.save(canvas);
        canvas.addShape(Shape.SQUARE);
        canvas.display();

        // Undo
        history.undo(canvas);
        canvas.display();

        // Redo
        history.redo(canvas);
        canvas.display();

        // Add Triangle
        history.save(canvas);
        canvas.addShape(Shape.TRIANGLE);
        canvas.display();

        // Undo
        history.undo(canvas);
        canvas.display();

        // Redo
        history.redo(canvas);
        canvas.display();
    }
}
