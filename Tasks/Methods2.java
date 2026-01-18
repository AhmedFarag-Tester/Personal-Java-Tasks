import java.util.Scanner;

public class Methods2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] sum = {1, 2, 3, 4, 5};
        for (int i = 0; i < sum.length; i++) {
            System.out.println("the target number is " + i);
        }
        System.out.println("***************");
        for (int elements : sum) {
            System.out.println(elements);
        }
        System.out.println("********************************");

        String[] fruits = {"apple", "banana", "orange", "watermelon", "ananas"};
        for (int i = 0; i < fruits.length; i++) {
            System.out.println(fruits[i]);
        }
        System.out.println("********************************");

        for (String fruit : fruits) {
            System.out.println(fruit);
        }






       /* System.out.println("please enter the first number");
        double num1= input.nextDouble();
        System.out.println("please enter the second number");
        double num2= input.nextDouble();
        System.out.println("please enter the operator");
        char operator = input.next().charAt(0);
        calc(num1,num2,operator);
    }
    public static double calc (double num1, double num2, char operator){
        switch (operator){
            case '+':
                System.out.println("the sum is: "+(num1+num2));
                return num1+num2;
            case '-':
                System.out.println("the sum is: "+(num1-num2));
                return num1-num2;
            case '*':
                System.out.println("the sum is: "+(num1*num2));
                return num1*num2;
            case '/':
                if (num2==0){
                    System.out.println("2nd number can't be zero");
                }else
                    System.out.println("the sum is: "+(num1/num2));
                    return num1/num2;
            default:
                System.out.println("invalid input");
                    return 0;

        }*/


    }

}