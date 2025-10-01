public class Rover {
    private Position position;
    private Direction direction;
    private Grid grid;

    public Rover(Position start, Direction direction, Grid grid) {
        this.position = start;
        this.direction = direction;
        this.grid = grid;
    }

    public void move() {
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

    public Position getPosition() { return position; }
    public Direction getDirection() { return direction; }
}
