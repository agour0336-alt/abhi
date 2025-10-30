public class salery {
    public static void main(String[] args) {
        int salery = 15000;
        int target = 150000;
        int totalSall = 190000;
        int incentive = (totalSall - target);

        if (target < totalSall) {
            System.out.println(salery + incentive * 0.05);
        } else {
            System.out.println(salery);
        }
    }

}
