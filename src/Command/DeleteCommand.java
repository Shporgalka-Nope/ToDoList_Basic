package Command;

import Exceptions.TaskNotFoundException;
import Logger.SimpleLogger;
import Storage.JsonStorage;

public class DeleteCommand implements Command {
    private final JsonStorage storage;
    private final SimpleLogger logger;

    public DeleteCommand(JsonStorage storage, SimpleLogger logger) {
        this.storage = storage;
        this.logger = logger;
    }

    @Override
    public void execute(String[] args) {
        if(args.length < 1) {
            logger.logInfo("This command requires additional arguments");
            return;
        }

        try {
            int taskId = Integer.parseInt(args[0]);
            storage.deleteTaskById(taskId);
        } catch (TaskNotFoundException e) {
            logger.logInfo("Task with such id doesnt exist");
        } catch (NumberFormatException e) {
            logger.logInfo("Invalid task id");
        } catch (Exception e) {
            logger.logError("Failed to update a task", e);
        }
    }
}
