public class Task5 {
    public static double convert(int value) {
        return value * 2.0;
    }

    public static double convert(double value) {
        return value * 3;
    }

    public static String convert(String text) {
        return "Converted: " + text;
    }

    public static void main(String[] args) {
        System.out.println(convert(5));        // 10.0
        System.out.println(convert(2.5));      // 7.5
        System.out.println(convert("hello"));  // Converted: hello
    }
}