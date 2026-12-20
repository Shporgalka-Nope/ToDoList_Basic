package Task;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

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
        validateUpdateDateTime(updatedAt);
        this.updatedAt = updatedAt;
    }

    private static void validateDescription(String desc) {
        if(desc == null || desc.isBlank())
            throw new IllegalArgumentException("Task description cannot be null or empty");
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
        validateUpdateDateTime(updatedAt);
        this.updatedAt = updatedAt;
    }

    private void validateUpdateDateTime(LocalDateTime updateDateTime) {
        if(updateDateTime == null || updateDateTime.isBefore(createdAt))
            throw new IllegalArgumentException();
    }

    @Override
    public String toString() {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        return String.format(
                "{ Task: %d; " +
                        "status: %s; " +
                        "description: %s; " +
                        "created at: %s " +
                        "updated at: %s }",
                id,
                status,
                description,
                createdAt.format(format),
                updatedAt.format(format)
        );
    }
}
