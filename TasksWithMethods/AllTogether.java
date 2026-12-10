package TasksWithMethods;

import java.util.Scanner;

public class AllTogether {
    static void menu(){
        System.out.println("Select the operation: ");
        System.out.println("1 - multiplication");
        System.out.println("2 - division");
        System.out.println("3 - substruction");
        System.out.println("4 - addition");
    }
    static int multiply(int a, int b){
        return a * b;
    }
    static double division(int a, int b){
        return (double) a / b;
    }
    static int substrect(int a, int b){
        return a - b;
    }
    static int addition(int a, int b){
        return a + b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int first_number = sc.nextInt();
        System.out.print("Enter the second number: ");
        int second_number = sc.nextInt();

        menu();
        int menu1 = sc.nextInt();
        switch (menu1){
            case 1:
                 System.out.println("Result: " + multiply(first_number, second_number));
                 break;
            case 2:
                if (second_number==0) {
                    System.out.println("Second number cannot be zero");
                } else {
                    System.out.println("Result: " + division(first_number, second_number));
                }
                break;
            case 3:
                System.out.println("Result: " + substrect(first_number, second_number));
                break;
            case 4:
                System.out.println("Result: " + addition(first_number, second_number));
        }
    }
}
