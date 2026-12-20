import Command.Command;
import Logger.SimpleLogger;
import Storage.JsonStorage;

import java.util.Arrays;

public class Main {
    private static final JsonStorage storage = new JsonStorage();
    private static final SimpleLogger logger = new SimpleLogger();

    public static void main(String[] args) {
        if(args.length < 1) {
            displayHelp();
            return;
        }
        String normalizedInput = normalizeString(args[0]);
        Command command;
        try {
            command = new SimpleCommandFactory(storage, logger)
                    .createCommand(normalizedInput);
        } catch (Exception e) {
            logger.logInfo(e.getMessage());
            return;
        }

        command.execute(Arrays.stream(args)
                .skip(1)
                .filter(l -> !l.isBlank())
                .toArray(String[]::new));
    }

    private static String normalizeString(String input) {
        return input.trim().toLowerCase();
    }

    private static void displayHelp() {
        logger.logInfo("add [description] - create a new task\n" +
                "update [id] [new description] - set a new description to the task\n" +
                "delete [id] - delete task with this id\n" +
                "list - list all tasks\n" +
                "list [done/todo/in-progress] - list tasks with this status\n" +
                "mark-in-progress [id] - set task with this id as in-progress\n" +
                "mark-done [id] - set task with this id as done");
    }
}
