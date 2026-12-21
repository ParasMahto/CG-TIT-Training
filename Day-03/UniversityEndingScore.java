import java.util.*;

public class UniversityEndingScore {
     static double calculatePercentage(int a, int b, int c){
            return (a+b+c)/3.0;
        }

        static double calculateScore(double perecentage){
            return perecentage/10.0;
        }

        static String calculateStanding(int a, int b, int c, double score){
            if(a<40 || b<40 || c<40){
                return "Fail";
            }
            else if(score>=8.5 && a>=50 && b>=50 && c>=50){
                return "First Division with Distinction";
            }
            else if(score>=6.0){
                return "First Division";
            }
            else if(score>=4.0){
                return "Pass";
            }
            else{
                return "Fail";
            }
        }
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter three subject marks: ");
       int a=sc.nextInt();
       int b=sc.nextInt();
       int c=sc.nextInt();

       double percentage=calculatePercentage(a, b, c);
       double score=calculateScore(percentage);
       String standing=calculateStanding(a, b, c, score);
       System.out.println("Percentage: "+percentage+" | Score: "+score+" | standing: "+standing);
    }
}
