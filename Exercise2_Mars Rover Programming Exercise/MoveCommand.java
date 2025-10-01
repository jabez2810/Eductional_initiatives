public class MoveCommand implements Command {
    private Rover rover;
    private Grid grid;

    public MoveCommand(Rover rover, Grid grid) {
        this.rover = rover;
        this.grid = grid;
    }

    @Override
    public void execute() {
        rover.move(grid);
    }
}
