
import java.util.Scanner;

public class IF {
    public static void main(String[] args) {
        Scanner ControlFlow = new Scanner(System.in);
        System.out.println("Please Enter a Number");
        int number = ControlFlow.nextInt();
        if (number >= 0) {

            System.out.println("The Number is Positive");
            if (number % 2 == 0) {
                System.out.println("The Number is even");
            } else
                System.out.println("The Number is odd");

        } else
            System.out.println("The Number is Negative");


    }

}
