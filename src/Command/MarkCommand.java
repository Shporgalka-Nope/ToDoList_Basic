package Command;

import Exceptions.TaskNotFoundException;
import Logger.SimpleLogger;
import Storage.JsonStorage;
import Task.Task;
import Task.TaskStatus;
import java.io.IOException;

public class MarkCommand implements Command {
    private final JsonStorage storage;
    private final SimpleLogger logger;
    private final TaskStatus newStatus;

    public MarkCommand(JsonStorage storage, SimpleLogger logger, TaskStatus newStatus) {
        this.storage = storage;
        this.logger = logger;
        this.newStatus = newStatus;
    }

    @Override
    public void execute(String[] args) {
        if(args.length < 1) {
            logger.logInfo("Task id required");
            return;
        }
        try {
            int id = Integer.parseInt(args[0]);
            Task taskToMark = storage.findTaskById(id).orElseThrow(TaskNotFoundException::new);
            if(newStatus == TaskStatus.IN_PROGRESS) taskToMark.setInProgress();
            else taskToMark.setDone();

            storage.saveUpdatedTask(taskToMark);
        } catch (TaskNotFoundException e) {
            logger.logInfo("Task with such Id doesnt exist");
        } catch (NumberFormatException e) {
            logger.logInfo("Invalid task id");
        } catch (IOException e) {
            logger.logError("There was an error trying to read task list", e);
        }
    }
}
