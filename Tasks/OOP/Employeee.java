package OOP;

public abstract class Employeee extends Student {

    double salary;
    int rank;
    String job;

    public Employeee() {

    }

    public Employeee(String n, double a, String ad, String na, int sl, String sp, double g, double salary, int rank, String job) {
        super(n, a, ad, na, sl, sp, g);
        this.salary = salary;
        this.rank = rank;
        this.job = job;
    }

    public abstract double getSalary();

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }

    @Override

    public void printAllData() {
        super.printAllData();
        System.out.println(" Salary: " + salary + "\n Rank: " + rank + "\n Job: " + job);
    }
}
