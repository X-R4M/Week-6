package tasks1;

public class task5 {
    static String getName(){
        return "Askhat";
    }

    static boolean getAge(int a) {
        return a > 18;
    }

    static void main(String[] args) {
        System.out.println(getName());
        System.out.println(getAge(19));
    }
}
