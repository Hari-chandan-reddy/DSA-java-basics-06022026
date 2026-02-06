public class Employee {
    int eId;
    String eName;

    public Employee(int eId, String eName) {
        this.eId = eId;
        this.eName = eName;
    }

    @Override
    public String toString() {
        return "Employee [eId=" + eId + ", eName= " + eName + "]";
    }
}