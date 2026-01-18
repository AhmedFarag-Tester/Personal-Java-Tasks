package OOP;

public class TestEmployee {
    public static void main(String[] args) {

        Employee e1 = new Employee();
        e1.printData();

        Employee e2 = new Employee(455, "omar");
        e2.printData();

        e2.setSalaryBonus(5000, 500);
        e2.printData();
    }
}
