package Storage;

import Exceptions.TaskNotFoundException;
import StringParser.JsonStringParser;
import Task.Task;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;

public class JsonStorage {
    private List<Task> cachedTasks;

    /**
     * Appends the given task to the save file. If it doesnt exist, creates it.
     * @param task Task to append
     * @throws IOException
     */
    public void add(Task task) throws IOException {
        List<Task> storedTasks = getStoredTasksData();
        storedTasks.add(task);
        writeToFile(storedTasks);
    }

    /**
     * Parses given tasks to json-ready form and overwrites the save file with it
     * <p>If save file doesnt exist, creates it</p>
     * @param tasks Tasks to save
     * @throws IOException
     */
    private void writeToFile(List<Task> tasks) throws IOException {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("tasks.json"))) {
            String jsonData = JsonStringParser.taskListToJsonString(tasks);
            writer.write(jsonData);
        }
    }

    /**
     * Returns a list of tasks. Returns cached list if it exists, otherwise checks savefile
     * @return List of tasks
     * @throws IOException
     */
    private List<Task> getStoredTasksData() throws IOException {
        if(cachedTasks != null) {
            return cachedTasks;
        }
        Path pathToSavefile = Paths.get("tasks.json");
        if(Files.notExists(pathToSavefile)) {
            Files.createFile(pathToSavefile);
        }
        BufferedReader reader = new BufferedReader(new FileReader("tasks.json"));
        String jsonData = reader.readAllAsString();
        String taskListJson = JsonStringParser.removeOuterFormatting(jsonData);

        List<Task> tasks = JsonStringParser.jsonTaskListToTask(taskListJson);
        cachedTasks = tasks;
        return tasks;
    }

    /**
     * returns an available id by reading stored tasks. If none, returns 1.
     * @return Id as an integer
     * @throws IOException
     */
    public int getAvailableId() throws IOException {
        List<Task> storedTasks = getStoredTasksData();
        return storedTasks.stream()
                .max((t1, t2) -> Integer.compare(t1.getId(), t2.getId()))
                .map(t -> t.getId() + 1)
                .orElse(1);

    }

    /**
     * Searches for task and returns it in Optional<Task>
     * @param id ID of the task to look for
     * @return Optional<Task> with either a task inside or nothing
     * @throws IOException
     */
    public Optional<Task> findTaskById(int id) throws IOException {
        List<Task> tasks = getStoredTasksData();
        return tasks.stream()
                .filter(t -> t.getId() == id)
                .findFirst();
    }

    /**
     * Searches for task in the list by its ID, removes it, and adds the new version
     * @param task Task to update
     * @throws IOException
     * @throws TaskNotFoundException in case task with such ID doesn't exist
     */
    public void saveUpdatedTask(Task task) throws IOException, TaskNotFoundException {
        List<Task> tasks = getStoredTasksData();
        boolean someWasRemoved = tasks.removeIf(t -> t.getId() == task.getId());
        if(!someWasRemoved) {
            throw new TaskNotFoundException(
                    String.format("Task list does not contain task with id: %d", task.getId())
            );
        }
        tasks.add(task);
        writeToFile(tasks);
    }

    /**
     * Finds task by ID and removes it
     * @param id ID value of a task to look for
     * @throws IOException
     * @throws TaskNotFoundException in case task with such ID doesn't exist
     */
    public void deleteTaskById(int id) throws IOException, TaskNotFoundException {
        List<Task> tasks = getStoredTasksData();
        boolean someWasRemoved = tasks.removeIf(t -> t.getId() == id);
        if(!someWasRemoved) {
            throw new TaskNotFoundException(
                    String.format("Task list does not contain task with id: %d", id)
            );
        }
        writeToFile(tasks);
    }
}
