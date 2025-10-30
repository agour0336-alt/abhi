public class electricitybill {
    public static void main(String[] args) {
        int consumer = -22;

        if (consumer < 0)
            System.out.println(5 * consumer);
        if (consumer > 0 && consumer <= 100) {
            System.out.println(5 * consumer);
        }
        if (consumer > 100 && consumer <= 200) {
            System.out.println(7 * consumer);

        }
        if (consumer > 200) {
            System.out.println(10 * consumer);
        }
    }

}
