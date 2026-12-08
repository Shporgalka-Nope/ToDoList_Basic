import Command.Command;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String normalizedInput = NormalizeString(args[0]);
        Command command = new SimpleCommandFactory().createCommand(
                normalizedInput,
                Arrays.stream(args)
                        .skip(1)
                        .toArray(String[]::new));

        command.execute();
    }

    private static String NormalizeString(String input) {
        return input.trim().toLowerCase();
    }
}
