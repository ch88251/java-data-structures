package org.example.collections;

public class UndoRedoDemo {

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
