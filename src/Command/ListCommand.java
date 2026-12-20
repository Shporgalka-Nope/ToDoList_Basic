package Command;

import Logger.SimpleLogger;
import Storage.JsonStorage;
import Task.*;

import java.io.IOException;
import java.util.List;

public class ListCommand implements Command {
    private final JsonStorage storage;
    private final SimpleLogger logger;

    public ListCommand(JsonStorage storage, SimpleLogger logger) {
        this.storage = storage;
        this.logger = logger;
    }

    @Override
    public void execute(String[] args) {
        if(args.length == 0) {
            try {
                displayAllTasks();
            } catch (IOException e) {
                logger.logError("There was a problem reading tasks data", e);
            }
            return;
        }

        args[0] = args[0].toLowerCase();
        try {
            switch(args[0]) {
                case "done":
                    displayFilteredTasks(TaskStatus.DONE);
                    break;
                case "todo":
                    displayFilteredTasks(TaskStatus.TODO);
                    break;
                case "in-progress":
                    displayFilteredTasks(TaskStatus.IN_PROGRESS);
                    break;
                default:
                    logger.logInfo("Unknown type");
                    break;
            }
        } catch (Exception e) {
            logger.logError("There was a problem reading tasks data", e);
        }
    }

    private void displayAllTasks() throws IOException {
        for(Task t : storage.getStoredTasksData()) {
            System.out.println(t.toString());
        }
    }

    private void displayFilteredTasks(TaskStatus status) throws IOException {
        List<Task> doneTasks = storage.getStoredTasksData().stream()
                .filter(t -> t.getStatus() == status)
                .toList();

        for(Task t : doneTasks) {
            System.out.println(t.toString());
        }
    }
}
