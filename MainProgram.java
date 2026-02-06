public class MainProgram {
    public static void main(String[] args) {
        Employee employee1 = new Employee(123, "Hari");
        Employee employee2 = new Employee(124, "abc");
        Employee employee3 = new Employee(125, "def");

        System.out.println(employee1.toString());
        System.out.println(employee2.toString());
        System.out.println(employee3.toString());
    }
}