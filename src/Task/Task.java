package Task;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * A task class of a To-Do list.
 */
public class Task {
    private final int id;
    private String description;
    private TaskStatus status;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Task(int id, String description, TaskStatus status, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Task(Map<String, String> dataLines) {
        id = Integer.parseInt(dataLines.get("id"));
        description = dataLines.get("description");
        status = TaskStatus.valueOf(dataLines.get("status"));
        createdAt = LocalDateTime.parse(dataLines.get("created_at"));
        updatedAt = LocalDateTime.parse(dataLines.get("updated_at"));
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
