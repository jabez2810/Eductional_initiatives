import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter grid width: ");
        int width = sc.nextInt();
        System.out.print("Enter grid height: ");
        int height = sc.nextInt();

        System.out.print("Enter number of obstacles: ");
        int numObs = sc.nextInt();
        Set<Position> obstacles = new HashSet<>();
        for (int i = 0; i < numObs; i++) {
            System.out.print("Enter obstacle " + (i+1) + " (x y): ");
            int ox = sc.nextInt();
            int oy = sc.nextInt();
            obstacles.add(new Position(ox, oy));
        }

        Grid grid = new Grid(width, height, obstacles);

        System.out.print("Enter rover start x: ");
        int rx = sc.nextInt();
        System.out.print("Enter rover start y: ");
        int ry = sc.nextInt();
        System.out.print("Enter rover start direction (NORTH/EAST/SOUTH/WEST): ");
        String dir = sc.next().toUpperCase();

        Rover rover = new Rover(new Position(rx, ry), Direction.valueOf(dir), grid);

        System.out.print("Enter number of commands: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        List<Command> commands = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter command " + (i+1) + " (MOVE/LEFT/RIGHT): ");
            String cmd = sc.nextLine().toUpperCase();
            switch (cmd) {
                case "MOVE":
                    commands.add(new MoveCommand(rover));
                    break;
                case "LEFT":
                    commands.add(new TurnLeftCommand(rover));
                    break;
                case "RIGHT":
                    commands.add(new TurnRightCommand(rover));
                    break;
                default:
                    System.out.println("Invalid command, skipping.");
            }
        }

        for (Command c : commands) {
            c.execute();
            System.out.println("Rover at " + rover.getPosition() + " facing " + rover.getDirection());
        }

        System.out.println("Final Rover Position: " + rover.getPosition() + " facing " + rover.getDirection());
    }
}
