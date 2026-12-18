package Task;

import java.time.LocalDateTime;

/**
 * A task class of a To-Do list.
 */
public class Task {
    private final int id;
    private String description;
    private TaskStatus status;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static Task create(int id, String description) {
        LocalDateTime now = LocalDateTime.now();
        return new Task(id, description, TaskStatus.TODO, now, now);
    }

    public Task(int id,
                String description,
                TaskStatus status,
                LocalDateTime createdAt,
                LocalDateTime updatedAt
    ) {
        validateDescription(description);
        this.id = id;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    private static void validateDescription(String desc) {
        if(desc == null || desc.isBlank())
            throw new IllegalArgumentException("Task description cannot be null");
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        validateDescription(description);
        this.description = description;
        setUpdatedAt(LocalDateTime.now());
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setDone() {
        this.status = TaskStatus.DONE;
        setUpdatedAt(LocalDateTime.now());
    }

    public void setInProgress() {
        this.status = TaskStatus.IN_PROGRESS;
        setUpdatedAt(LocalDateTime.now());
    }

    public void setToDo() {
        this.status = TaskStatus.TODO;
        setUpdatedAt(LocalDateTime.now());
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    private void setUpdatedAt(LocalDateTime updatedAt) {
        if(updatedAt == null)
            throw new IllegalArgumentException("Task updatedAt cannot be null");
        this.updatedAt = updatedAt;
    }
}
