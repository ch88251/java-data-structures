package org.example.collections;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UndoRedoManagerTest {

  @Test
  void shouldAddOneItemToUndoStackAndClearRedoStack() {
    UndoRedoManager manager = new UndoRedoManager(10);
    manager.edit("Hello");
    assertEquals(1, manager.getUndoCount());
    assertEquals(0, manager.getRedoCount());
  }

  @Test
  void shouldAddMultipleItemsToUndoStack() {
    UndoRedoManager manager = new UndoRedoManager(10);
    manager.edit("Hello");
    manager.edit("World");
    assertEquals(2, manager.getUndoCount());
    assertEquals(0, manager.getRedoCount());
  }

  @Test
  void shouldClearRedoStackAfterEdit() {
    UndoRedoManager manager = new UndoRedoManager(10);
    manager.edit("Hello");
    manager.undo();
    manager.edit("World");
    assertEquals(1, manager.getUndoCount());
    assertEquals(0, manager.getRedoCount());
  }

  @Test
  void shouldAddItemToRedoStackAfterUndo() {
    UndoRedoManager manager = new UndoRedoManager(10);
    manager.edit("Hello");
    manager.undo();
    assertEquals(0, manager.getUndoCount());
    assertEquals(1, manager.getRedoCount());
  }

  @Test
  void shouldRemoveItemFromRedoStackAfterRedo() {
    UndoRedoManager manager = new UndoRedoManager(10);
    manager.edit("Hello");
    manager.undo();
    manager.redo();
    assertEquals(1, manager.getUndoCount());
    assertEquals(0, manager.getRedoCount());
  }

  @Test
  void undoRestoresPreviousText() {
    UndoRedoManager manager = new UndoRedoManager(10);
    manager.edit("Hello");
    manager.edit("World");
    manager.undo();
    assertEquals("Hello", manager.getText());
    manager.redo();
    assertEquals("World", manager.getText());
  }

  @Test
  void multipleUndoOperationsRestoresCorrectText() {
    UndoRedoManager manager = new UndoRedoManager(10);
    manager.edit("Hello");
    manager.edit("World");
    manager.edit("!");
    manager.undo();
    manager.undo();
    assertEquals("Hello", manager.getText());
    manager.redo();
    assertEquals("World", manager.getText());
    manager.redo();
    assertEquals("!", manager.getText());
  }

  @Test
  void redoRestoresAnUndoneDocumentState() {
    UndoRedoManager manager = new UndoRedoManager(10);
    manager.edit("Hello");
    manager.edit("World");
    manager.undo();
    manager.redo();
    assertEquals("World", manager.getText()); 
  }

  @Test
  void multipleRedoOperationsRestoreStatesInTheCorrectOrder() {
    UndoRedoManager manager = new UndoRedoManager(10);
    manager.edit("Hello");
    manager.edit("World");
    manager.edit("!");
    manager.undo();
    manager.undo();
    assertEquals("Hello", manager.getText());
    manager.redo();
    assertEquals("World", manager.getText());
    manager.redo();
    assertEquals("!", manager.getText());
    manager.redo();
    assertEquals("!", manager.getText());
  }

  @Test
  void aNewEditClearsTheRedoHistory() {
    UndoRedoManager manager = new UndoRedoManager(10);
    manager.edit("Hello");
    manager.edit("World");
    manager.undo();
    manager.edit("!");
    assertEquals(2, manager.getUndoCount());
    assertEquals(0, manager.getRedoCount());
    assertEquals("!", manager.getText());
  }

  @Test
  void undoWithEmptyStackLeavesDocumentUnchanged() {
    UndoRedoManager manager = new UndoRedoManager(10);
    manager.edit("Hello");
    manager.undo();
    manager.undo(); // Undo with empty stack
    assertEquals("", manager.getText());
  }

  @Test
  void redoWithEmptyStackLeavesDocumentUnchanged() {
    UndoRedoManager manager = new UndoRedoManager(10);
    manager.edit("Hello");
    manager.undo();
    manager.redo();
    manager.redo(); // Redo with empty stack
    assertEquals("Hello", manager.getText());
  }

  @Test
  void editingWithNullThrowsNullPointerExceptionWithoutModifyingStateOrHistory() {
    UndoRedoManager manager = new UndoRedoManager(10);
    manager.edit("Hello");
    assertThrows(NullPointerException.class, () -> manager.edit(null));
    assertEquals(1, manager.getUndoCount());
    assertEquals(0, manager.getRedoCount());
    assertEquals("Hello", manager.getText());
  }

  @Test
  void editingWithEmptyStringIsPermitted() {
    UndoRedoManager manager = new UndoRedoManager(10);
    manager.edit("");
    assertEquals(1, manager.getUndoCount());
    assertEquals(0, manager.getRedoCount());
    assertEquals("", manager.getText());
  }
    
  @Test
  void clearingHistoryEmptiesBothStacksWithoutChangingDocument() {
    UndoRedoManager manager = new UndoRedoManager(10);
    manager.edit("Hello");
    manager.edit("World");
    manager.undo();
    manager.clearHistory();
    assertEquals(0, manager.getUndoCount());
    assertEquals(0, manager.getRedoCount());
    assertEquals("Hello", manager.getText());
  }
}
