package Command;

public class Document {
    private StringBuilder text = new StringBuilder();

    public void typeText(String newText) {
        text.append(newText);
    }

    public void deleteText(int length) {
        int start = Math.max(0, text.length() - length);
        text.delete(start, text.length());
    }

    public String getText() {
        return text.toString();
    }
}
