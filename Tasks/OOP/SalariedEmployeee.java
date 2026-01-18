package OOP;

public class SalariedEmployeee extends Employeee {

    double bonus;
    double deduction;

    public SalariedEmployeee() {

    }

    public SalariedEmployeee(String n, double a, String ad, String na,
                             int sl, String sp, double g,
                             double salary, int rank, String job,
                             double bonus, double deduction) {
        super(n, a, ad, na, sl, sp, g, salary, rank, job);
        this.bonus = bonus;
        this.deduction = deduction;

    }

    public SalariedEmployeee(String omar, double v, String cairo) {
    }

    @Override

    public double getSalary() {
        return salary + bonus - deduction;
    }


}