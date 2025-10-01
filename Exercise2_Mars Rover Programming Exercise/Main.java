import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Grid
        System.out.print("Enter grid width: ");
        int width = scanner.nextInt();
        System.out.print("Enter grid height: ");
        int height = scanner.nextInt();

        // Obstacles
        System.out.print("Enter number of obstacles: ");
        int obstacleCount = scanner.nextInt();
        Set<Position> obstacles = new HashSet<>();
        for (int i = 0; i < obstacleCount; i++) {
            System.out.print("Enter obstacle " + (i + 1) + " (x y): ");
            int ox = scanner.nextInt();
            int oy = scanner.nextInt();
            obstacles.add(new Position(ox, oy));
        }

        Grid grid = new Grid(width, height, obstacles);

        // Rover start
        System.out.print("Enter starting X: ");
        int startX = scanner.nextInt();
        System.out.print("Enter starting Y: ");
        int startY = scanner.nextInt();
        System.out.print("Enter starting direction (N/E/S/W): ");
        String dirInput = scanner.next().toUpperCase();

        Direction startDir;
        switch (dirInput) {
            case "N": startDir = Direction.NORTH; break;
            case "E": startDir = Direction.EAST; break;
            case "S": startDir = Direction.SOUTH; break;
            case "W": startDir = Direction.WEST; break;
            default:
                throw new IllegalArgumentException("Invalid direction. Must be N/E/S/W.");
        }

        Rover rover = new Rover(new Position(startX, startY), startDir);

        // Commands
        System.out.print("Enter commands (e.g. MMRMLM): ");
        String commandInput = scanner.next().toUpperCase();

        List<Command> commands = new ArrayList<>();
        for (char c : commandInput.toCharArray()) {
            switch (c) {
                case 'M': commands.add(new MoveCommand(rover, grid)); break;
                case 'L': commands.add(new TurnLeftCommand(rover)); break;
                case 'R': commands.add(new TurnRightCommand(rover)); break;
                default: System.out.println("Ignoring invalid command: " + c);
            }
        }

        // Execute
        for (Command cmd : commands) {
            rover.executeCommand(cmd);
        }

        System.out.println(rover.getStatusReport());
        scanner.close();
    }
}
