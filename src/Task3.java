public class Task3 {
    public static boolean canVote(int age) {
        return age >= 18;
    }

    public static void main(String[] args) {
        System.out.println(canVote(20)); // true
        System.out.println(canVote(15)); // false
    }
}