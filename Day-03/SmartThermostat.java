import java.util.*;
public class SmartThermostat {
    static String summerMode(double temp){
        if(temp>28){
            return "High Cool";
        }
        else if(temp>=23){
            return "Eco Cool";
        }
        else{
            return "Fan Only";
        }
    }

    static String winterMode(double temp){
        if(temp<16){
            return "High Heat";
        }
        else if(temp<=22){
            return "Eco Heat";
        }
        else{
            return "Fan Only";
        }
    }

    static String selectMode(char season, double temp){
        if(season=='S'){
            return summerMode(temp);
        }
        else if(season=='W'){
            return winterMode(temp);
        }
        else return "Invalid Season";
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter season (S/W): ");
        char season=sc.next().toUpperCase().charAt(0);
        System.out.println("Enter room temperature: ");
        double temp=sc.nextDouble();
        String mode=selectMode(season, temp);
        System.out.println("Temperature: "+ temp +" C");
        System.out.println("Mode: "+ mode);
    }
}
