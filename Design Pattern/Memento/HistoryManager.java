package Memento;

import java.util.ArrayList;

import java.util.List;

import java.util.List;

import java.util.Stack;

public class HistoryManager {
    private Stack<CanvasState> undoStack = new Stack<>();
    private Stack<CanvasState> redoStack = new Stack<>();

    public void save(Canvas canvas) {
        undoStack.push(canvas.saveState());
        redoStack.clear();
    }

    public void undo(Canvas canvas) {

        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo!");
            return;
        }

        redoStack.push(canvas.saveState());

        CanvasState previousState = undoStack.pop();

        canvas.restoreState(previousState);

        System.out.println("Undo performed.");
    }

    public void redo(Canvas canvas) {

        if (redoStack.isEmpty()) {
            System.out.println("Nothing to redo!");
            return;
        }

        undoStack.push(canvas.saveState());

        CanvasState nextState = redoStack.pop();

        canvas.restoreState(nextState);

        System.out.println("Redo performed.");
    }
}
