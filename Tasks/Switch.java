/*import java.util.Scanner;

public class Switch {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("Enter Your Choise");
        System.out.println("1. Add two Numbers");
        System.out.println("2. Get the Double of a Positive Number");
        System.out.println("3. Get the square of a number");
        int choise, num1, num2;
        choise= input.nextInt();

        switch (choise)
        {
            case 1:
                System.out.println("Enter two numbers");
                num1 = input.nextInt();
                num2 = input.nextInt();
                System.out.println(num1+num2);
                break;

            case 2:
                System.out.println("enter a positive number");
                int number = input.nextInt();
                if (number<0)
                    System.out.println("invalid input");
                else
                    System.out.println(number+ number);
                break;

            case 3:
                System.out.println("enter a number");
                int numb = input.nextInt();
                System.out.println(numb * numb);

            default:
                System.out.println("invalid input");

        }

    }
}*/

import java.util.Scanner;

public class Switch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter a character to test");
        char ch = input.next().charAt(0);

        switch (ch) {

            case 'a':
            case 'e':
            case 'o':
            case 'u':
            case 'i':
                System.out.println("This is a vowel number");
                break;
            default:
                System.out.println("This is a normal number");


        }


    }
}





