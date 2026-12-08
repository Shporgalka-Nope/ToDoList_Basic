package Command;

import Storage.JsonStorage;
import Task.*;

import java.io.IOException;

public class AddCommand implements Command {
    private final String[] args;
    private final JsonStorage jsonStorage;

    public AddCommand(String[] args, JsonStorage jsonStorage) {
        this.args = args;
        this.jsonStorage = jsonStorage;
    }

    @Override
    public void execute() {
        try {
            Task task = new Task(
                    jsonStorage.getAvailableId(),
                    args[0],
                    TaskStatus.TODO,
                    java.time.LocalDateTime.now(),
                    java.time.LocalDateTime.now()
            );
            jsonStorage.save(task);
        } catch (IOException e) {
            System.out.println("Error: An error occurred while trying to create a new task.");
            System.out.println("Probable cause: " + e.getMessage());
        }
    }
}
