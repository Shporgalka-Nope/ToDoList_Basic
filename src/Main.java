import Command.Command;
import Logger.SimpleLogger;
import Storage.JsonStorage;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String normalizedInput = NormalizeString(args[0]);
        Command command = new SimpleCommandFactory(
                new JsonStorage(),
                new SimpleLogger()
        ).createCommand(normalizedInput);

        command.execute(Arrays.stream(args)
                .skip(1)
                .toArray(String[]::new));
    }

    private static String NormalizeString(String input) {
        return input.trim().toLowerCase();
    }
}
