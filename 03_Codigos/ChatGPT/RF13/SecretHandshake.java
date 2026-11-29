import java.util.*;

public class SecretHandshake {
    public List<String> getCommands(int number) {
        if (number < 0 || number > 31) {
            throw new IllegalArgumentException(
                    "Invalid number");
        }

        List<String> commands = new ArrayList<>();

        if ((number & 1) != 0) {
            commands.add("wink");
        }

        if ((number & 2) != 0) {
            commands.add("double blink");
        }

        if ((number & 4) != 0) {
            commands.add("close your eyes");
        }

        if ((number & 8) != 0) {
            commands.add("jump");
        }

        if ((number & 16) != 0) {
            Collections.reverse(commands);
        }

        return commands;
    }
}
