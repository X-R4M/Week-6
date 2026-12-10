public class Task2 {
    public static double calculateDiscount(double price, double discountPercent) {
        return price - (price * discountPercent / 100);
    }

    public static void main(String[] args) {
        System.out.println(calculateDiscount(200, 15)); // 170.0
    }
}
