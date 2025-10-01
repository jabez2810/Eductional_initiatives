// UndoCommand.java
public class UndoCommand implements Command {
    private CommandInvoker invoker;

    public UndoCommand(CommandInvoker invoker) {
        this.invoker = invoker;
    }

    @Override
    public void execute() {
        invoker.undoLastCommand();
    }

    @Override
    public void undo() {
        // Undo of Undo can be a Redo, left unimplemented for simplicity
        System.out.println("Undo Undo: Not implemented.");
    }
}
