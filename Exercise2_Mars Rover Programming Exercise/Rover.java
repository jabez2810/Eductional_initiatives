public class Rover {
    private Position position;
    private Direction direction;

    public Rover(Position start, Direction direction) {
        this.position = start;
        this.direction = direction;
    }

    public void executeCommand(Command command) {
        command.execute();
    }

    public void move(Grid grid) {
        Position newPos = position.move(direction);
        if (grid.isInside(newPos) && !grid.isObstacle(newPos)) {
            position = newPos;
        } else {
            System.out.println("Move blocked at " + newPos);
        }
    }

    public void turnLeft() {
        direction = direction.turnLeft();
    }

    public void turnRight() {
        direction = direction.turnRight();
    }

    public String getStatusReport() {
        return "Rover is at " + position + " facing " + direction + ".";
    }

    public Position getPosition() {
        return position;
    }

    public Direction getDirection() {
        return direction;
    }
}
