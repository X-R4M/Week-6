package tasks2;

public class task03 {
    static int max(int a, int b){
        if (a>b){
            return a;
        } else {
            return b;
        }
    }

    static void main(String[] args) {
        System.out.println(max(11, 13));
    }
}
