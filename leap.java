public class leap {
    public static void main(String[] args) {

        int leapyear = 2024;

        if ((leapyear % 4 == 0 && leapyear % 100 != 0) || leapyear % 400 == 0) {
            System.out.println(true);

        } else {
            System.out.println(false);
        }

    }

}
