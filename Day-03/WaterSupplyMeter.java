import java.util.*;
public class WaterSupplyMeter {
    static Double calculateCharge(double usage){
        if(usage<=20){
            return usage*15;
        }
        else if(usage<=50){
            return 20*15+(usage-20)*28;
        }
        else {
            return 20*15 + 30*28 +(usage-50)*42;
        }
    }

    static double calculateRebate(double usage){
        if(usage<15) return 100;
        else return 0;
    }

    static double calculateLevy(double usage, double charge){
        if(usage>60) return charge*0.12;
        else return 0;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Usage: ");
        double usage=sc.nextDouble();
        double charge=calculateCharge(usage);
        double rebate=calculateRebate(usage);
        double levy=calculateLevy(usage, charge);

        double total=charge-rebate+levy;
        System.out.println("Usage Charge: Rs."+ charge);
        if(rebate>0) System.out.println("Rebate: Rs."+rebate);
        if(levy>0) System.out.println("Levy (12%): Rs."+levy);
        System.out.println("Total: Rs."+total);
    }
}
