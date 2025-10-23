package classRelationships;

// Manager juga merupakan Person (inheritance)
public class Manager extends Person {
    private Task task; // untuk composition (memiliki Task)

    public Manager(String name) {
        super(name);
    }

    // composition: Manager membuat dan memiliki Task
    public void setTask(Task task) {
        this.task = task;
    }

    public String getTaskName() {
        return task.getTaskName();
    }
}