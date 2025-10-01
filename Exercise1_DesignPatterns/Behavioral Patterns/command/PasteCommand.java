// PasteCommand.java
public class PasteCommand implements Command {
    private TextEditor textEditor;
    private String previousText;

    public PasteCommand(TextEditor textEditor) {
        this.textEditor = textEditor;
    }

    @Override
    public void execute() {
        previousText = textEditor.getText();
        textEditor.paste();
    }

    @Override
    public void undo() {
        textEditor.setText(previousText);
        System.out.println("Undo Paste: Restored previous text.");
    }
}
