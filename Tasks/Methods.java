import java.util.Scanner;

public class Methods {
    public static void main(String[] args) {
        int num1 = 10, num2 = 50;
        char ch1 = 'a', ch2 = 'b';
        double d1 = 7.5, d2 = 22.5;
        System.out.println(larger(num1, num2));
      /*  Scanner input = new Scanner(System.in);
        System.out.println("please enter 3 numbers");
        int num1= input.nextInt();
        int num2= input.nextInt();
        int num3= input.nextInt();
       double total = sum(num1,num2,num3);
       double average = avg(num1,num2,num3);
       disply(total,average);  */
      /*  System.out.println("welcome to the calculate program");
        System.out.println("please enter first number");
        int num1= input.nextInt();
        System.out.println("please enter second number");
        int num2= input.nextInt();
        System.out.println("please enter an operator");
        char operator = input.next().charAt(0);
       int sum = calc(num1,num2,operator);   */

       /* System.out.println("please enter the numbers of students");
        int numbersOfStudents = input.nextInt();
        input.nextLine();
        for (int i= 1; i <=numbersOfStudents;i++) {

            System.out.println("please enter the name of the student number " +i);
            String name = input.nextLine();
            System.out.println("please enter score 1: ");
            double score1 = input.nextDouble();
            System.out.println("please enter score 2: ");
            double score2 = input.nextDouble();
            System.out.println("please enter score 3: ");
            double score3 = input.nextDouble();
            input.nextLine();
            double avg =average(score1,score2,score3);
            char grade = getGrade(avg);
            System.out.println("the average is "+avg);
            System.out.println("the grade is "+grade);
        }*/


       /* System.out.println("Welcome to the home page");
        drowLine('*',15);
        System.out.println("Welcome to the home page");
        drowLine('#',30);

        sum(50,30);
    }
    public static void drowLine(char ch, int gh){
        for (int i=0;i<=gh;i++){
            System.out.print(ch);
        }
        System.out.println();
    }
    public static int sum (int x, int z){
        System.out.println(x+z);
        return x+z;*/

    /* int num1, num2, num3, total;
    double avg;
        System.out.println("please enter 3 numbers");
        num1= input.nextInt();
        num2= input.nextInt();
        num3= input.nextInt();
        total =sum(num1,num2,num3);
        avg=average(num1,num2,num3);
        disply(total,avg);
    }
    public static int sum (int n1, int n2, int n3){
        return n1+n2+n3;
    }
    public static double average (int n1, int n2, int n3){
        return sum(n1,n2,n3)/3;
    }
    public static void disply (int x, double z){
        System.out.println(" the sum is "+ x);
        System.out.println(" the average is "+ z); */

      /*  System.out.println("enter 3 numbers");
        int num1 = input.nextInt();
        int num2 = input.nextInt();
        int num3 = input.nextInt();
        int total =sum(num1,num2,num3);
        double avg = average(num1,num2,num3);
        disply(total,avg);

    }
    public static int sum (int n1, int n2, int n3){
        return n1+n2+n3;
    }
    public static double average (int n1, int n2, int n3){
        return sum(n1,n2,n3)/3;
    }
    public static void disply (int x, double z){
        System.out.println("the sum of numbers is: "+x);
        System.out.println("the average of numbers is: "+z); */

    /*public static double average (double num1, double num2, double num3){
        return (num1+num2+num3)/3;
    }
    public static char getGrade (double avg){
          if (avg >=85)
              return 'A';
          else if (avg>=70)
              return 'B';
          else if (avg>=50)
              return  'C';
          else
              return 'F'; */

    /*public static double calc (double x, double y) {
        char operator = 0;
        switch (operator){
            case '+':
            return x + y;
            case '-':
            return x - y;
            case '*':
            return x * y;
            case '/':
                if (operator !=0)
            return x / y;
                else
            return '!';

            default:
                return ("invalid input");
        }*/


 /*   public static int calc (int x, int z, char operator){
        switch (operator){
            case '+':
                System.out.println("the sum is: "+(x+z));
                return x+z;
            case '-':
                System.out.println("the sum is: "+(x-z));
                return x-z;
            case '*':
                System.out.println("the sum is: "+(x*z));
                return x*z;
            case '/':
                if (x==0){
                    System.out.println("the 2nd number can't be zero, please enter another number");
                }else
                    System.out.println("the sum is: "+(x/z));
                return x/z;
            default:
                return 0;

        }     */



  /*  public static double sum (double x, double z, double y){
        return x+z+y;
    }
    public static double avg(double x, double z, double y){
        return sum(x,z,y)/3;
    }
    public static void disply (double s, double avg){
        System.out.println("the sum is: "+ s);
        System.out.println("the average is: "+ avg);  */

    }

    public static int larger(int x, int z) {
        if (x > z) return x;
        else return z;
    }

    public static int larger(char x, char z) {
        if (x > z) return x;
        else return z;
    }

    public static double larger(double x, double z) {
        if (x > z) return x;
        else return z;
    }
}