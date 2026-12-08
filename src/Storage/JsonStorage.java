package Storage;

import StringParser.JsonStringParser;
import Task.Task;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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
        BufferedWriter writer = new BufferedWriter(new FileWriter("tasks.json"));
        writer.write("{");
        writer.write("\"tasks\": [");
        for(Task t : tasks) {
            String jsonStringTask = JsonStringParser.taskToJsonString(t);
            writer.write(jsonStringTask);
        }
        writer.write("]");
        writer.write("}");
        writer.close();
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
        // Remove {tasks: []}, capture tasks inside array
        jsonData = jsonData.replace("\\{tasks: [(.*?)]\\}", "$1");
        Pattern taskPattern = Pattern.compile("\\{(.*?)\\}");
        Matcher matcher = taskPattern.matcher(jsonData);
        List<Task> tasks = new ArrayList<>();

        while(matcher.find()) {
            String stringTask = matcher.group();
            Task newTask = JsonStringParser.jsonStringToTask(stringTask);
            tasks.add(newTask);
        }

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
