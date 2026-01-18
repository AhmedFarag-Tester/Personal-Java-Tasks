import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the length");
        int len, width, area;
        len = input.nextInt();
        System.out.println("Enter the width");
        width = input.nextInt();
        area = len * width;
        System.out.println("The total area is:" + area);
    }
}