import java.util.Scanner;

public class Loop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter a number");
        double sum = 0.0;
        boolean positiveinput = true;

        while (positiveinput == true) {
            //System.out.println("enter the next number");
            double number;
            number = input.nextDouble();
            sum += number;
            if (number < 0) {
                positiveinput = false;
            } else
                System.out.println("enter the next number");
        }
        System.out.println(" the sum is: " + sum);








        /*int counter= 1,grade=0, sum=0;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter 5 Grades to get the Average or -1 to Exit");
        while (counter<=5 && grade!= -1){
            System.out.println("Please enter The Grade for Student Number: "+counter);
            grade =input.nextInt();
            sum+=grade;
            counter++;
        }
        System.out.println("The Sum of The Students Grades is: "+sum);

        System.out.println("The Average of The Students Grades is: "+sum/6);*/





        /*int grade = 0, sum = 0, counter = 1;
        while (counter <= 6) {

            System.out.println("Please Enter The Grade for Student Number " + counter);
            grade = input.nextInt();
            sum += grade;
            counter++;
        }
        System.out.println("The Sum of The Students Grades is "+sum);
        System.out.println("The Average of The Students Grades is "+sum/6);
*/

    }
}