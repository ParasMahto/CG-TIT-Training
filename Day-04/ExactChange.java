import java.util.*;

public class ExactChange {
    static int calculateChange(int paid, int fare) {
        return paid - fare;
    }

    static void breakdown(int change) {
        int[] notes = { 500, 200, 100, 50, 20, 10, 5, 2, 1 };
        for (int note : notes) {
            int count = change / note;
            if (count > 0) {
                System.out.print(note + "x" + count);
                change = change % note;
                if (change > 0) {
                    System.out.print(" |");
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter paid amount: ");
        int paid = sc.nextInt();
        System.out.println("Enter ticket fare: ");
        int fare = sc.nextInt();
        int change = calculateChange(paid, fare);
        if (change < 0) {
            System.out.println("Insufficient amount");
        } else {
            System.out.println("Change Owed: Rs" + change);
            breakdown(change);
        }
    }
}
