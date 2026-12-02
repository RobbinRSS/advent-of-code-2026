
import java.nio.file.Files;
import java.util.List;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws IOException {
        List<Character> colors = new ArrayList<>(
            List.of('r', 'o', 'y', 'g', 'b', 'v')
        );

        int currentColorIndex = 0;
        int totalSteps = 0;

        String route = Files.readString(Path.of("route.txt")).trim();

        // Loop through every instruction in the route
        for (int i = 0; i < route.length(); i++) {
            char targetColor = route.charAt(i);

            // Find the index of the target color
            int targetColorIndex = colors.indexOf(targetColor);

            // Calculate the distance to the next waypoint (the math formula was like this or something: distance = (target - current + total) mod total)
            int distance = (targetColorIndex - currentColorIndex + colors.size())
                    % colors.size();

            // If the target is the current color, travel one full cycle
            if (distance == 0) {
                distance = colors.size();
            }

            // Add the distance to the total
            totalSteps += distance;

            // Update the robot's current position
            currentColorIndex = targetColorIndex;
        }

        System.out.println("Total steps: " + totalSteps);
    }
}
