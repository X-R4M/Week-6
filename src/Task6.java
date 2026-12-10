public class Task6 {
    public static boolean isEven(int n) {
        return n % 2 == 0;
    }

    public static int countEven(int a, int b, int c) {
        int count = 0;
        if (isEven(a)) count++;
        if (isEven(b)) count++;
        if (isEven(c)) count++;
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countEven(7, 3, 4)); // 2
    }
}