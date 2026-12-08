package StringParser;

import Task.Task;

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

    public static Task jsonStringToTask(String jsonString) {
        String rawData = jsonString.replace("\\{(.*?)\\}", "$1");
        // A value ends at its closing quote followed by a comma or, for the last
        // field, the closing brace, so every field is captured.
        Pattern dataLinePattern = Pattern.compile("\"(.*?)\":\"(.*?)\"(?=\\s*[,}])");
        Matcher matcher = dataLinePattern.matcher(rawData);
        //Use list in case field amount changes
        Map<String, String> dataLines = matcher
                .results()
                .map(mr
                        -> Map.entry(
                                mr.group(1),
                        mr.group(2))
                )
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue)
                );
        return new Task(dataLines);
    }
}
