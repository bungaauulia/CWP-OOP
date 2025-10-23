package classRelationships;

// Bagian dari Composition: Task "dimiliki" Manager
public class Task {
    private String taskName;

    public Task(String taskName) {
        this.taskName = taskName;
    }

    public String getTaskName() {
        return taskName;
    }
}
