package Command;

import Logger.SimpleLogger;
import Storage.JsonStorage;
import Task.*;

public class AddCommand implements Command {
    private final JsonStorage jsonStorage;
    private final SimpleLogger logger;

    public AddCommand(JsonStorage jsonStorage, SimpleLogger logger) {
        this.jsonStorage = jsonStorage;
        this.logger = logger;
    }

    @Override
    public void execute(String[] args) {
        if(args.length < 1) {
            logger.logInfo("This command requires additional arguments");
        }
        try {
            Task task = Task.create(jsonStorage.getAvailableId(), args[0]);
            jsonStorage.add(task);
            logger.logInfo(String.format("Task added successfully (ID: %d)", task.getId()));
        } catch (Exception e) {
            logger.logError("An error occurred while trying to create a new task.", e);
        }
    }
}
