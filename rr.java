public class rr {
    public static void main(String[] args) {
        int ram = 14;
        int a = 13;
        int b = 14;
        if (ram > a && ram > b) {
            System.out.println("ram");
        } else if (a > ram && a > b) {
            System.out.println("a");
        } else if (b > a && b > ram) {
            System.out.println("b");
        } else if (a == b) {
            System.out.println("a + b");
        } else if (ram == a) {
            System.out.println("ram + a");
        } else if (ram == b) {
            System.out.println("ram + b");
        } else if (ram == a && a == b) {
            System.out.println("ram + a + b");
        }
    }
}
