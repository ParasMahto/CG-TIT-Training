import java.util.*;
public class SaddlePoint {
    static int findMinColumn(int[][] arr, int row) {
        int minCol = 0;

        for (int j = 1; j < arr[row].length; j++) {
            if (arr[row][j] < arr[row][minCol]) {
                minCol = j;
            }
        }
        return minCol;
    }

    static boolean isColumnMax(int[][] arr, int row, int col) {

        for (int i = 0; i < arr.length; i++) {
            if (i != row && arr[i][col] >= arr[row][col]) {
                return false;
            }
        }

        return true;
    }

    static void findSaddlePoint(int[][] arr) {

        for (int i = 0; i < arr.length; i++) {

            int col = findMinColumn(arr, i);
            boolean uniqueMin = true;

            for (int j = 0; j < arr[i].length; j++) {
                if (j != col && arr[i][j] == arr[i][col]) {
                    uniqueMin = false;
                    break;
                }
            }

            if (uniqueMin && isColumnMax(arr, i, col)) {

                System.out.println("Saddle Point: "+ arr[i][col] + " at (Row "+ (i + 1) + ", Col " + (col + 1) + ")");
                return;
            }
        }

        System.out.println("No Saddle Point found");
    }
    public static void main(String[] args) {
        int[][] arr={{3,7,8},{9,11,13},{15,16,17}};
        findSaddlePoint(arr);
    }
}
