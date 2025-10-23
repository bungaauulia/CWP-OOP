package classRelationships;

// Association: Project memiliki hubungan dengan Employee (tidak harus dimiliki secara permanen)
public class Project {
    private String projectName;
    private Employee leader; // asosiasi

    public Project(String projectName, Employee leader) {
        this.projectName = projectName;
        this.leader = leader;
    }

    public String getLeaderName() {
        return leader.getName(); // menggunakan relasi asosiasi
    }
}
