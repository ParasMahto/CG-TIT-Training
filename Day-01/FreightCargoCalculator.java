import java.util.Scanner;

public class FreightCargoCalculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Zone (N/S/E/W): ");
        char zone=sc.next().charAt(0);
        System.out.println("Enter weight: ");
        double weight=sc.nextDouble();
        System.out.println("Hazardous(Yes/No): ");
        String hazardous=sc.next();
        System.out.println("Priority (Yes/No): ");
        String priority=sc.next();
        double rate=0;
        switch (zone) {
            case 'N':
                rate=12;
                break;
            case 'S':
                rate=15;
                break;
            case 'E':
                rate=18;
                break;
            case 'W':
                rate=14;
                break;
        
            default: System.out.println("invalid zone");
                return;
        }
        double baseCharge=weight*rate;
        double heavyFee=0;
        double hazardFee=0;

        if(weight>50){
            heavyFee=baseCharge*0.10;
        }
        if(hazardous.equals("Yes")){
            hazardFee=500;
        }
        double total=baseCharge+heavyFee+hazardFee;
        if(priority.equals("Yes")){
            total=total*1.25;
        }
        System.out.println("zone charge: "+baseCharge);
        System.out.println("Heavy fee: "+ heavyFee);
        System.out.println("Hazard fee: "+hazardFee);
        System.out.println("priority total :"+ total);
    }
}
