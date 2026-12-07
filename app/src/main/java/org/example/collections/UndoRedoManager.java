package org.example.collections;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

/**
 * Tracks edits to a piece of text and supports undoing and redoing them,
 * using two {@link ArrayDeque}s as stacks.
 *
 * <p>Each call to {@link #edit(String)} saves the previous text on the undo
 * stack and clears the redo stack. {@link #undo()} and {@link #redo()} move
 * the current text between the two stacks. The undo history is capped at a
 * fixed size; when it overflows, the oldest entry is discarded.
 *
 * <p>The text starts as the empty string. This class is not thread-safe.
 */
public class UndoRedoManager {

    private final Deque<String> undoStack = new ArrayDeque<>();
    private final Deque<String> redoStack = new ArrayDeque<>();

    private String currentText = "";
    private final int maxHistorySize;

    /**
     * Creates a manager with empty text and no history.
     *
     * @param maxHistorySize the maximum number of previous states kept for undo
     * @throws IllegalArgumentException if {@code maxHistorySize} is less than 1
     */
    public UndoRedoManager(int maxHistorySize) {
        if (maxHistorySize < 1) {
            throw new IllegalArgumentException(
                "Maximum history size must be at least 1"
            );
        }        
        this.maxHistorySize = maxHistorySize;
    }

    /**
     * Replaces the current text, saving the previous text so it can be undone.
     *
     * <p>Any redo history is discarded. If the undo history is already at its
     * maximum size, its oldest entry is dropped.
     *
     * @param text the new text
     * @throws NullPointerException if {@code text} is {@code null}
     */
    public void edit(String text) {
        Objects.requireNonNull(text, "Text must not be null");

        undoStack.push(currentText);

        if (undoStack.size() > maxHistorySize) {
            undoStack.removeLast();
        }

        currentText = text;
        redoStack.clear();
    }

    /**
     * Restores the text to its state before the most recent edit or redo.
     * The current text is saved so it can be redone. Does nothing if there is
     * nothing to undo.
     *
     * @see #canUndo()
     */
    public void undo() {
        if (canUndo()) {
            redoStack.push(currentText);
            currentText = undoStack.pop();
        }
    }

    /**
     * Reapplies the most recently undone change. The current text is saved so
     * it can be undone again. Does nothing if there is nothing to redo.
     *
     * @see #canRedo()
     */
    public void redo() {
        if (canRedo()) {
            undoStack.push(currentText);
            currentText = redoStack.pop();
        }
    }

    /**
     * Returns the current text.
     *
     * @return the current text; never {@code null}
     */
    public String getText() {
        return currentText;
    }

    /**
     * Returns whether there is a previous state to undo to.
     *
     * @return {@code true} if {@link #undo()} would change the text
     */
    public boolean canUndo() {
        return !undoStack.isEmpty();
    }

    /**
     * Returns whether there is an undone state to redo.
     *
     * @return {@code true} if {@link #redo()} would change the text
     */
    public boolean canRedo() {
        return !redoStack.isEmpty();
    }

    /**
     * Returns the number of states available to undo.
     *
     * @return the size of the undo history
     */
    public int getUndoCount() {
        return undoStack.size();
    }

    /**
     * Returns the number of states available to redo.
     *
     * @return the size of the redo history
     */
    public int getRedoCount() {
        return redoStack.size();
    }

    /**
     * Discards all undo and redo history. The current text is kept.
     */
    public void clearHistory() {
        redoStack.clear();
        undoStack.clear();
    }

}
