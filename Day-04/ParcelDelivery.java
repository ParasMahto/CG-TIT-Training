import java.util.Scanner;

public class ParcelDelivery {

    static int calculateScore(boolean fragile, boolean perishable,
            boolean express, double distance) {

        int score = 0;

        if (fragile) score += 40;

        if (perishable) score += 50;

        if (express) score += 30;

        if (distance > 200) score += 20;

        return score;
    }

    static String calculateTier(int score) {

        if (score >= 80)
            return "Tier-1 Urgent";

        else if (score >= 40)
            return "Tier-2 Fast";

        else
            return "Tier-3 Standard";
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Fragile (Yes/No): ");
        boolean fragile = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Perishable (Yes/No): ");
        boolean perishable = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Express (Yes/No): ");
        boolean express = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Enter distance: ");
        double distance = sc.nextDouble();

        int score = calculateScore(fragile, perishable,
                express, distance);

        String tier = calculateTier(score);

        System.out.println("Priority Score: " + score + " | Tier: " + tier);
    }
}