package Command;

public class TypeCommand implements Command {
    private Document document;
    private String text;

    public TypeCommand(Document document, String text) {
        this.document = document;
        this.text = text;
    }

    @Override
    public void execute() {
        document.typeText(text);
    }

    public void undo() {
        document.deleteText(text.length());
    }
}
