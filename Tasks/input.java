import java.util.Scanner;

public class input {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to our Salary Page \n Please Enter Your Name");
        String name;
        name = input.next();
        System.out.println("Please Enter Your ID Number");
        int ID_Number;
        ID_Number = input.nextInt();
        System.out.println("Please Enter Your Salary");
        float salary, net_salary;
        salary = input.nextFloat();
        net_salary = (salary - 0.10f);
        System.out.println("Your net salary is: " + net_salary);

    }
}