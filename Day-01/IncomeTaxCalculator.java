import java.util.Scanner;

public class IncomeTaxCalculator{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter income");
        double income=sc.nextDouble();
        double tax=0;
        if(income<=300000){
            tax=0;
        }
        else if(income<=700000){
            tax=(income-300000)*0.05;
        }
        else if(income<=1200000){
            tax=20000+(income-700000)*0.10;
        }
        else{
            tax=70000+(income-1200000)*0.15;
        }
        double cess=tax*0.04;
        double total_tax=tax+cess;
        double take_home=income-total_tax;
        System.out.println("Base tax:"+tax);
        System.out.println("cess 4% "+cess);
        System.out.println("net take home"+take_home);
    }
}