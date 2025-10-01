// CopyCommand.java
public class CopyCommand implements Command {
    private TextEditor textEditor;
    private String copiedText;

    public CopyCommand(TextEditor textEditor) {
        this.textEditor = textEditor;
    }

    @Override
    public void execute() {
        copiedText = textEditor.copy();
    }

    @Override
    public void undo() {
        // Copy typically doesn't alter state, so nothing to undo
        System.out.println("Undo Copy: No action performed.");
    }
}
