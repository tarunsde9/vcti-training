package Command;

import java.util.Stack;

public class TextEditor {
    private Stack<TypeCommand> history = new Stack<>();
    private Stack<TypeCommand> redoHistory = new Stack<>();

    public void executeCommand(Command command) {
        command.execute();

        if (command instanceof TypeCommand) {
            history.push((TypeCommand) command);
            redoHistory.clear();
        }
    }

    public void undo() {
        if (!history.empty()) {
            TypeCommand command = history.pop();
            command.undo();
            redoHistory.push(command);
        }
    }

    public void redo() {
        if (!redoHistory.empty()) {
            TypeCommand command = redoHistory.pop();
            command.execute();
            history.push(command);
        }
    }
}
