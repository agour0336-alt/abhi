public class nn {
    public static void main(String[] args) {
        String name = "ritendra";
        int salery = 25000;
        int workingday_inmonth = 28;
        int yearlyholiday = 15;
        int holiday = 13;
        int totalholiday = holiday - yearlyholiday;
        int perdaysalery = salery / workingday_inmonth;
        int totalsalery = salery - totalholiday * perdaysalery;
        if (yearlyholiday <= holiday) {
            System.out.println(name + totalsalery);
        } else {
            System.out.println(name + salery);
        }

    }
}
