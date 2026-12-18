package Command;

import Logger.SimpleLogger;
import Storage.JsonStorage;
import Task.*;

import java.io.IOException;

public class AddCommand implements Command {
    private final JsonStorage jsonStorage;
    private final SimpleLogger logger;

    public AddCommand(JsonStorage jsonStorage, SimpleLogger logger) {
        this.jsonStorage = jsonStorage;
        this.logger = logger;
    }

    @Override
    public void execute(String[] args) {
        try {
            Task task = Task.create(jsonStorage.getAvailableId(), args[0]);
            jsonStorage.add(task);
            logger.logInfo(String.format("Task added successfully (ID: %d)", task.getId()));
        } catch (IOException e) {
            logger.logError("An error occurred while trying to create a new task.", e);
        }
    }
}
