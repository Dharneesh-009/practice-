import java.util.*;

public class SpiralMatrix{
    public static List<Integer> spiralOrder(int[][] a) {
        List<Integer> out = new ArrayList<>();
        if (a == null || a.length == 0) return out;

        int m = a.length, n = a[0].length;
        int top = 0, bottom = m - 1;
        int left = 0, right = n - 1;

        while (top <= bottom && left <= right) {
            // 1. left -> right
            for (int j = left; j <= right; j++) {
                out.add(a[top][j]);
            }
            top++;

            // 2. top -> bottom
            for (int i = top; i <= bottom; i++) {
                out.add(a[i][right]);
            }
            right--;

            // 3. right -> left (only if row remains)
            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    out.add(a[bottom][j]);
                }
                bottom--;
            }

            // 4. bottom -> top (only if col remains)
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    out.add(a[i][left]);
                }
                left++;
            }
        }
        return out;
    }

    public static void main(String[] args) {
        int[][] a = {
            {1,  2,  3,  4},
            {5,  6,  7,  8},
            {9, 10, 11, 12}
        };

        System.out.println(spiralOrder(a)); 
        // Output: [1,2,3,4,8,12,11,10,9,5,6,7]
    }
}
