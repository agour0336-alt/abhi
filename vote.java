public class vote {
    public static void main(String[] args) {
        int a = 18;
        int b = 65;
        int voter = 17;
        if (voter >= a && b >= voter) {
            System.out.println("vote");
        }
        if (voter < a || b < voter) {
            System.out.println("not eligeble for vote");
        }
        // second
        if (voter >= a && b >= voter) {
            System.out.println("voter");
        } else {
            System.out.println("not eligeble for vote");
        }
    }
}
