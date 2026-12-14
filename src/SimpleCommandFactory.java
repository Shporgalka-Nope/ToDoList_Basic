import Command.*;
import Logger.SimpleLogger;
import Storage.JsonStorage;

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
            case "delete" -> throw new RuntimeException("Command " + commandName + " is not implemented.");
            case "list" -> throw new RuntimeException("Command " + commandName + " is not implemented.");
            default -> throw new IllegalArgumentException("Invalid command: " + commandName);
        };
    }
}
