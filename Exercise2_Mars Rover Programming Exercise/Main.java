import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Grid dimensions
        System.out.print("Enter grid width: ");
        int width = scanner.nextInt();
        System.out.print("Enter grid height: ");
        int height = scanner.nextInt();

        // Obstacles
        System.out.print("Enter number of obstacles: ");
        int obstacleCount = scanner.nextInt();
        Set<Position> obstacles = new HashSet<>();
        scanner.nextLine(); // consume newline
        for (int i = 0; i < obstacleCount; i++) {
            System.out.print("Enter obstacle " + (i + 1) + " (x y or x,y): ");
            String input = scanner.nextLine().trim();
            String[] parts = input.contains(",") ? input.split(",") : input.split(" ");
            int ox = Integer.parseInt(parts[0].trim());
            int oy = Integer.parseInt(parts[1].trim());
            obstacles.add(new Position(ox, oy));
        }

        // Rover initial position
        System.out.print("Enter rover initial X: ");
        int rx = scanner.nextInt();
        System.out.print("Enter rover initial Y: ");
        int ry = scanner.nextInt();
        System.out.print("Enter rover initial direction (N/E/S/W): ");
        String dir = scanner.next().trim().toUpperCase();

        Rover rover = new Rover(new Position(rx, ry), Direction.valueOf(dir), width, height, obstacles);

        // Commands
        System.out.print("Enter number of commands: ");
        int commandCount = scanner.nextInt();
        System.out.println("Enter commands (L=Left, R=Right, M=Move):");
        for (int i = 0; i < commandCount; i++) {
            String command = scanner.next().trim().toUpperCase();
            rover.executeCommand(command);
        }

        System.out.println("Final Position: " + rover.getPosition() + " facing " + rover.getDirection());

        scanner.close();
    }
}
