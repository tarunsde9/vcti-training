package Command;

public class Main {
    public static void main(String[] args) {
        Document document = new Document();
        TextEditor editor = new TextEditor();

        editor.executeCommand(new TypeCommand(document, "Hello"));
        editor.executeCommand(new TypeCommand(document, " World"));
        System.out.println("Text: " + document.getText());

        editor.executeCommand(new UndoCommand(editor));
        System.out.println("After undo: " + document.getText());

        editor.executeCommand(new RedoCommand(editor));
        System.out.println("After redo: " + document.getText());
    }
}
