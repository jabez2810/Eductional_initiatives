import java.util.Set;

public class Grid {
    int width;
    int height;
    Set<Position> obstacles;

    public Grid(int width, int height, Set<Position> obstacles) {
        this.width = width;
        this.height = height;
        this.obstacles = obstacles;
    }

    public boolean isInside(Position pos) {
        return pos.x >= 0 && pos.x < width && pos.y >= 0 && pos.y < height;
    }

    public boolean isObstacle(Position pos) {
        return obstacles.contains(pos);
    }
}
