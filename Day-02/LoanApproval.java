import java.util.*;
public class LoanApproval {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Credit score: ");
        int score=sc.nextInt();
        System.out.println("Annual income: ");
        double income=sc.nextDouble();
        System.out.println("Debt ratio: ");
        double debt=sc.nextDouble();
        
        String decision;

        if(score<600){
            decision="Rejected";
        }
        else if(score>=750 && debt<=40){
            decision="Approved(Prime 9.0%)";
        }
        else if(score>=600 && score<=749 && debt<=35 && income>=400000){
            decision="Approved(Standard 11.5%)";
        }
        else{
            decision="Manual Review";
        }
        System.out.println("Loan Decision: "+ decision);
    }
}
