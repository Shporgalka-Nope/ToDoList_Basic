import Command.*;
import Logger.SimpleLogger;
import Storage.JsonStorage;
import Task.TaskStatus;

public class SimpleCommandFactory {
    private final JsonStorage storage;
    private final SimpleLogger logger;

    public SimpleCommandFactory(JsonStorage storage, SimpleLogger logger) {
        this.storage = storage;
        this.logger = logger;
    }

    public Command createCommand(String commandName) {
        return switch(commandName) {
            case "add" -> new AddCommand(storage, logger);
            case "update" -> new UpdateCommand(storage, logger);
            case "delete" -> new DeleteCommand(storage, logger);
            case "list" -> new ListCommand(storage, logger);
            case "mark-in-progress" -> new MarkCommand(storage, logger, TaskStatus.IN_PROGRESS);
            case "mark-done" -> new MarkCommand(storage, logger, TaskStatus.DONE);
            default -> throw new IllegalArgumentException("Invalid command: " + commandName);
        };
    }
}
