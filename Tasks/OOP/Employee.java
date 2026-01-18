package OOP;

public class Employee {

    int id;
    String name;
    String department;
    double salary;
    double bonus;
    boolean resident;

    public Employee() {
        id = 442;
        name = "ahmed";
        department = "collection";
        salary = 33330;
        bonus = 1500;
        resident = true;
    }

    public Employee(int idn, String num) {
        id = idn;
        name = num;
    }

    public Employee(int idn, String num, boolean r) {
        // id=idn;
        // name=num;
        this(idn, num);
        resident = r;
    }

    public Employee(int idn, String num, String dep, double s, double b, boolean r) {
        //id=idn;
        //name=num;
        //resident=r;
        this(idn, num, r);
        department = dep;
        salary = s;
        bonus = b;
    }

    public void setSalary(double s) {
        salary = s;
    }

    public void setSalaryBonus(double s, double b) {
        //salary= s;
        this.setSalary(s);
        bonus = b;
    }

    public void setDepartment(String d) {
        department = d;
    }

    public void setId(int idn) {
        id = idn;
    }


    public void printData() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Resident: " + resident);
    }
}

