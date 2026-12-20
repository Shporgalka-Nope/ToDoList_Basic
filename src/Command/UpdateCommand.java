package Command;

import Exceptions.TaskNotFoundException;
import Logger.SimpleLogger;
import Storage.JsonStorage;
import Task.Task;

public class UpdateCommand implements Command {
    private final JsonStorage storage;
    private final SimpleLogger logger;

    public UpdateCommand(JsonStorage storage, SimpleLogger logger) {
        this.storage = storage;
        this.logger = logger;
    }

    @Override
    public void execute(String[] args) {
        if(args.length < 2) {
            logger.logInfo("This command requires additional arguments");
            return;
        }
        try {
            // Get task ID and new description
            int id = Integer.parseInt(args[0]);
            String newDescription = args[1];

            Task foundTask = storage.findTaskById(id)
                    .orElseThrow(TaskNotFoundException::new);
            foundTask.setDescription(newDescription);

            storage.saveUpdatedTask(foundTask);
        } catch (TaskNotFoundException e) {
            logger.logInfo("Task with such id doesnt exist");
        } catch (NumberFormatException e) {
            logger.logInfo("Invalid task id");
        } catch (Exception e) {
            logger.logError("Failed to update a task", e);
        }
    }
}
