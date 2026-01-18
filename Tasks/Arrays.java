import javax.swing.*;
import java.util.Scanner;

public class Arrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] x = {5, 6, 7};
        int[] y = new int[3];

        for (int i = 0; i < x.length; i++) {
            System.out.println(x[i]);
        }
        System.out.println("*********");
        for (int s : x) {
            System.out.println(s);
        }

        String[] fruits = {"apple", "banana", "mango", "watermelon"};

        for (String fruit : fruits) {
            System.out.println(fruit);
        }
        System.out.println("*******");

        for (int i = 0; i < fruits.length; i++) {
            System.out.println(fruits[i]);
        }

        int[][] numbers = {{1, 2, 3},
                {4, 5, 6},
        };

        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers[i].length; j++) {
                System.out.println(+numbers[i][j] + "\t");
            }
            System.out.println();
        }

        for (int[] array : numbers) {

            for (int element : array) {
                System.out.println(element + "\t");
            }
            System.out.println();
        }

/*  System.out.println("enter the size of array");
        int size = input .nextInt();
        double [] salaries = new double[size];
        for (int i =0; i <salaries.length; i++){
            System.out.println("enter salary fo employee number: "+(i+1));
            salaries[i]= input.nextDouble();
        }
        double sum=0;
        for (int i =0; i <salaries.length; i++){

            sum+=salaries[i];

        }
        System.out.println("the sum is: "+ sum);
        System.out.println("the average is: "+ sum/salaries.length); */







      /*  System.out.println("enter the size of array");
        int size = input.nextInt();
        double [] salaries = new double[size];
        for (int i =0; i <salaries.length; i++){
            System.out.println("enter salary for employee number: "+(i+1));
            salaries[i] = input.nextDouble();
        }
double sum =0;
        for (int i =0; i <salaries.length; i ++){
            sum+=salaries[i];
        }
        System.out.println("the sum is: "+ sum);
        System.out.println("the average is: "+ sum/salaries.length); */

     /* int num1 =10;
        int [] arr = new int [num1*8];
        int [] ar = {10,20,30};
        int [] sum = new int[50];
        sum [20] = 50;
        sum [21] = 60;
        sum [22] = 70;
        sum [23] = 80;
        sum [24] = 90;
        sum [25] = 10;
        System.out.println(sum [26]);
        System.out.println(sum [26]); */

/*
int [][] numbers = {
        {1,2,3},
        {4,5,6}
        for(int i=0; i<numbers.length; i ++){
         for (int x =0; x<numbers[0].length;x++);

     }

};
*/




       /* System.out.println("Enter the size of array");
        int size = input.nextInt();
        double [] salaries= new double[size];
        for(int i=0; i<salaries.length;i++){
            System.out.println("enter the salary for Employee no: "+(i+1));
            salaries[i]= input.nextDouble();
        }

        double sum=0;
        for (int i =0; i < salaries.length; i++) {

            sum+= salaries[i];
        }
        System.out.println("the sum is: "+sum);
        System.out.println("the sum average is: "+sum/salaries.length); */

       /* System.out.println("enter the size of array");
        int size = input.nextInt();
        double[] salaries = new double[size];
        for (int i =0; i< salaries.length;i++){
            System.out.println("enter the salary for Employee no: "+(i+1));
            salaries[i]= input.nextDouble();
        }

        double sum =0;
        for (int i=0; i< salaries.length;i++){
            sum+= salaries[i];
        }

        System.out.println("the sum is: "+sum);
        System.out.println("the average is:"+sum/salaries.length); */


    }
}
