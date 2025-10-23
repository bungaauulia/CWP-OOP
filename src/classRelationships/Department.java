package classRelationships;

// Aggregation: Department memiliki manager, tapi manager bisa hidup tanpa department
public class Department {
    private String deptName;
    private Manager manager; // agregasi

    public Department(String deptName) {
        this.deptName = deptName;
    }

    public void setManager(Manager manager) {
        this.manager = manager;
    }

    public String getManagerName() {
        return manager.getName();
    }
}