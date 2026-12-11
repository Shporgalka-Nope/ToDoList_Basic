package Storage;

import StringParser.JsonStringParser;
import Task.Task;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class JsonStorage {
    private List<Task> cashedTasks;

    /**
     * Appends the given task to the save file. If it doesnt exist, creates it.
     * @param task Task to append
     * @throws IOException
     */
    public void save(Task task) throws IOException {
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

    private List<Task> getStoredTasksData() throws IOException {
        if(cashedTasks != null) {
            return cashedTasks;
        }
        Path pathToSavefile = Paths.get("tasks.json");
        if(Files.notExists(pathToSavefile)) {
            Files.createFile(pathToSavefile);
        }
        BufferedReader reader = new BufferedReader(new FileReader("tasks.json"));
        String jsonData = reader.readAllAsString();
        String taskListJson = JsonStringParser.removeOuterFormatting(jsonData);
        List<Task> tasks = JsonStringParser.jsonTaskListToTask(taskListJson);
        cashedTasks = tasks;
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
}
