import java.util.*;
public class RectangleOverlap {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Zone 1 coordinates: ");
        int x1=sc.nextInt();
        int y1=sc.nextInt();
        int x2=sc.nextInt();
        int y2=sc.nextInt();

        System.out.println("Enter Zone 2 coordinates: ");
        int x3=sc.nextInt();
        int y3=sc.nextInt();
        int x4=sc.nextInt();
        int y4=sc.nextInt();

        int width=Math.min(x2, x4)-Math.max(x1, x3);
        int height=Math.min(y2, y4)-Math.max(y1, y3);

        if(width>0 && height>0){
            int area=width*height;
            System.out.println("Zones Overlap: Yes, overlap area: "+ area+ " sq.m");
        }
        else{
            System.out.println("Zones overlap: No, overlap Area: 0 sq.m");
        }
    }
}
