// Main.java
public class Main {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        CommandInvoker invoker = new CommandInvoker();

        editor.setText("Hello");

        // Copy
        Command copyCommand = new CopyCommand(editor);
        invoker.executeCommand(copyCommand);

        // Paste
        Command pasteCommand = new PasteCommand(editor);
        invoker.executeCommand(pasteCommand);

        // Undo Paste
        Command undoCommand = new UndoCommand(invoker);
        invoker.executeCommand(undoCommand);

        // Show Final Text
        System.out.println("Final text: " + editor.getText());
    }
}
