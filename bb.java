public class bb {
    public static void main(String[] args) {
        int narendra = 78;
        int bjp = 75;
        int current_year = 2025;
        int election_year = 2021;
        int year = (current_year - election_year);
        int past_age = (narendra - year);

        if (past_age <= bjp) {
            System.out.println("yes");

        } else {
            System.out.println("no");
        }
    }
}