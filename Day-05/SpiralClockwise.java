import java.util.*;
public class SpiralClockwise {
    static void spiralOrder(int[][] arr){
        int top=0;
        int bottom=arr.length-1;
        int left=0;
        int right=arr[0].length-1;
        ArrayList<Integer> result=new ArrayList<>();
        while(top<=bottom){
            //L->R
            for(int i=left;i<=right;i++){
                result.add(arr[top][i]);
            }
            top++;
            //T->B
            for(int i=top;i<=bottom;i++){
                result.add(arr[i][right]);
            }
            right--;
            //R->L
            if(top<=bottom){
                for(int i=right;i>=left;i--){
                    result.add(arr[bottom][i]);
                }
                bottom--;
            }
            //B->T
            if(left<=right){
                for(int i=bottom;i>=top;i--){
                    result.add(arr[i][left]);
                }
                left++;
            }
        }
        System.out.println("Spiral Order: "+result);
    }
    public static void main(String[] args) {
        int [][]arr={{1,2,3},{4,5,6},{7,8,9}};
        spiralOrder(arr);
    }
}
