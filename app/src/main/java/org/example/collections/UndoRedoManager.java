package org.example.collections;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

public class UndoRedoManager {

    private final Deque<String> undoStack = new ArrayDeque<>();
    private final Deque<String> redoStack = new ArrayDeque<>();

    private String currentText = "";
    private final int maxHistorySize;

    public UndoRedoManager(int maxHistorySize) {
        if (maxHistorySize < 1) {
            throw new IllegalArgumentException(
                "Maximum history size must be at least 1"
            );
        }        
        this.maxHistorySize = maxHistorySize;
    }

    public void edit(String text) {
        Objects.requireNonNull(text, "Text must not be null");

        undoStack.push(currentText);

        if (undoStack.size() > maxHistorySize) {
            undoStack.removeLast();
        }

        currentText = text;
        redoStack.clear();
    }

    public void undo() {
        if (canUndo()) {
            redoStack.push(currentText);
            currentText = undoStack.pop();
        }
    }

    public void redo() {
        if (canRedo()) {
            undoStack.push(currentText);
            currentText = redoStack.pop();
        }
    }

    public String getText() {
        return currentText;
    }

    public boolean canUndo() {
        return !undoStack.isEmpty();
    }

    public boolean canRedo() {
        return !redoStack.isEmpty();
    }

    public int getUndoCount() {
        return undoStack.size();
    }

    public int getRedoCount() {
        return redoStack.size();
    }

    public void clearHistory() {
        redoStack.clear();
        undoStack.clear();
    }

}
