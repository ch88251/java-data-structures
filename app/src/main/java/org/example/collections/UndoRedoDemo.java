package org.example.collections;

/**
 * Demonstrates {@link UndoRedoManager} by making a series of edits, then
 * undoing and redoing them and printing the text after each step.
 */
public class UndoRedoDemo {

    private UndoRedoDemo() {
        // Not instantiable: this class only holds the demo's entry point.
    }

    /**
     * Runs the demo.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        var editor = new UndoRedoManager(10);

        editor.edit("Hello");
        editor.edit("Hello World");
        editor.edit("Hello World!");

        System.out.println("Current: " + editor.getText());

        editor.undo();
        System.out.println("Undo: " + editor.getText());

        editor.undo();
        System.out.println("Undo: " + editor.getText());

        editor.redo();
        System.out.println("Redo: " + editor.getText());

        editor.edit("Hello Java");
        System.out.println("Edit: " + editor.getText());

        System.out.println("Can undo: " + editor.canUndo());
        System.out.println("Can redo: " + editor.canRedo());

        System.out.println("Undo count: " + editor.getUndoCount());
        System.out.println("Redo count: " + editor.getRedoCount());
    }
}
