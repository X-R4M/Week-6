package methodsInJava;

public class example4 {
    static int square(int a){
        return a*a;
    }
    static int sumOfSquare(int b, int c){
        return square(b) + square(b);
    }

    static void main(String[] args) {
        System.out.println(sumOfSquare(6, 7));

    }
}
