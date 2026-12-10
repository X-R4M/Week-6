import java.util.Scanner;

public class Task1 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Write your name: ");
        String name = sc.nextLine();
        System.out.print("Write your surname: ");
        String surname = sc.nextLine();
        String fullname = name + " " + surname;
        System.out.println("Full name: " + fullname);
    }
}
