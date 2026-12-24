import java.util.*;
public class TrainArrival {
    static int calculateTotalMinutes(int hour, int minute, int duration){
        return (hour*60+minute)+duration;
    }

    static int calculateDays(int totalMinutes){
        return totalMinutes/1440;
    }

    static int calculateHour(int totalMinutes){
        return (totalMinutes%1440)/60;
    }

    static int calculateMinute(int totalMinutes){
        return totalMinutes%60;
    }


    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter departure hour: ");
        int hour = sc.nextInt();

        System.out.print("Enter departure minute: ");
        int minute = sc.nextInt();

        System.out.print("Enter travel duration: ");
        int duration = sc.nextInt();

        int total = calculateTotalMinutes(hour, minute, duration);

        int days = calculateDays(total);
        int arrivalHour = calculateHour(total);
        int arrivalMinute = calculateMinute(total);

        System.out.printf("Arrival Time: "+ arrivalHour+":"+arrivalMinute+" "+"+"+ days+ "day");
    }
}
