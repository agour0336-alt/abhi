public class ak {

    public static void main(String[] args) {
        int a = 90;
        int b = 11110;
        int c = 40;

        if (a > b && a > c) {
            System.out.println("bigger" + a);
        }
        if (b > a && b > c) {
            System.out.println("bigger" + b);
        }
        if (c > a && c > b) {
            System.out.println("bigger" + c);
        }
    }
}