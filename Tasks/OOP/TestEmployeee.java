package OOP;

public class TestEmployeee {
    public static void main(String[] args) {

        SalariedEmployeee se1 = new SalariedEmployeee("ahmed", 28, "cairo", "egypiation", 5, "testing", 3.5, 5000, 1, "junior st", 500, 0);

        System.out.println(se1.getSalary());

        Employeee se2 = new SalariedEmployeee("ahmed", 28, "cairo", "egypiation", 5, "testing", 3.5, 3000, 1, "junior st", 500, 0);
        System.out.println(se2.getSalary());

        SalariedEmployeee se4 = new SalariedEmployeee("Omar", 25.5, "cairo");

    }
}
