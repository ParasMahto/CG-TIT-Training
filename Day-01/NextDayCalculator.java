import java.util.Scanner;

public class NextDayCalculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter day: ");
        int day=sc.nextInt();
        System.out.println("Enter month: ");
        int month=sc.nextInt();
        System.out.println("Enter year: ");
        int year=sc.nextInt();
        int maxDays;
        boolean leapYear=(year % 400==0)||(year%4==0 && year%100!=0);
        if (month == 2) {
            if (leapYear) {
                maxDays = 29;
            } else {
                maxDays = 28;
            }
        } 
        else if (month == 4 || month == 6 ||
                 month == 9 || month == 11) {
            maxDays = 30;
        } 
        else {
            maxDays = 31;
        }

        day++;

        if (day > maxDays) {
            day = 1;
            month++;
        }

        if (month > 12) {
            month = 1;
            year++;
        }

        System.out.printf("Next Date: "+ day+ "-"+ month+ "-" + year);
    }
}
