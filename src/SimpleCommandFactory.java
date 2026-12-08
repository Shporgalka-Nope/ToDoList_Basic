import Command.*;
import Storage.JsonStorage;

public class SimpleCommandFactory {
    public Command createCommand(String commandName, String[] args) {
        return switch(commandName) {
            case "add" -> new AddCommand(args, new JsonStorage());
            case "update" -> throw new RuntimeException("Command " + commandName + " is not implemented.");
            case "delete" -> throw new RuntimeException("Command " + commandName + " is not implemented.");
            case "list" -> throw new RuntimeException("Command " + commandName + " is not implemented.");
            default -> throw new IllegalArgumentException("Invalid command: " + commandName);
        };
    }
}
