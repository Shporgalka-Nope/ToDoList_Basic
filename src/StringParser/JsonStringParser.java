package StringParser;

import Task.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class JsonStringParser {
    public static String taskToJsonString(Task task) {
        return String.format(
                "{" +
                        "\"id\":\"%d\"," +
                        "\"description\":\"%s\"," +
                        "\"status\":\"%s\"," +
                        "\"created_at\":\"%s\"," +
                        "\"updated_at\":\"%s\"" +
                        "}",
                task.getId(),
                task.getDescription(),
                task.getStatus(),
                task.getCreatedAt(),
                task.getUpdatedAt()
        );
    }

    /**
     * Converts a json string into a task object
     * @param jsonString
     * @return
     */
    public static Task jsonStringToTask(String jsonString) {
        String rawData = jsonString.replaceFirst("\\{(.*?)\\}", "$1");
        Pattern dataLinePattern = Pattern.compile("\"(.*?)\":\"(.*?)\",?");
        Matcher matcher = dataLinePattern.matcher(rawData);
        //Use list in case field amount changes
        Map<String, String> dataLines = matcher
                .results()
                .map(mr
                        -> Map.entry(
                            mr.group(1),
                            mr.group(2)
                        )
                )
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue)
                );
        return new Task(
                Integer.parseInt(dataLines.get("id")),
                dataLines.get("description"),
                TaskStatus.valueOf(dataLines.get("status")),
                LocalDateTime.parse(dataLines.get("created_at")),
                LocalDateTime.parse(dataLines.get("updated_at"))
        );
    }

    public static String removeOuterFormatting(String jsonString) {
        return jsonString.replaceFirst("\\{\"tasks\":\\[(.*?)\\]\\}", "$1");
    }

    public static String taskListToJsonString(Iterable<? extends Task> tasks) {
        StringBuilder sb = new StringBuilder("{\"tasks\":[");
        for(Task t : tasks) {
            String jsonStringTask = JsonStringParser.taskToJsonString(t);
            sb.append(jsonStringTask);
            //add a comma between objects in the array
            sb.append(',');
        }
        //remove comma after the last object and close the json
        sb.deleteCharAt(sb.length() - 1);
        sb.append("]}");
        return sb.toString();
    }

    public static List<Task> jsonTaskListToTask(String jsonList) {
        Pattern taskPattern = Pattern.compile("\\{(.*?)\\}");
        Matcher matcher = taskPattern.matcher(jsonList);
        List<Task> tasks = new ArrayList<>();

        while(matcher.find()) {
            String stringTask = matcher.group();
            Task newTask = JsonStringParser.jsonStringToTask(stringTask);
            tasks.add(newTask);
        }
        return tasks;
    }
}
