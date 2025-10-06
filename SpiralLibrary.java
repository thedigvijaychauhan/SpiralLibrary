import java.util.*;

public class SpiralLibrary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] arr = new int[rows][cols];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                arr[i][j] = sc.nextInt();

        List<Integer> spiral = new ArrayList<>();
        int top = 0, bottom = rows - 1, left = 0, right = cols - 1;

        while (top <= bottom && left <= right) {
            for (int j = left; j <= right; j++) spiral.add(arr[top][j]);
            top++;
            for (int i = top; i <= bottom; i++) spiral.add(arr[i][right]);
            right--;
            if (top <= bottom) {
                for (int j = right; j >= left; j--) spiral.add(arr[bottom][j]);
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) spiral.add(arr[i][left]);
                left++;
            }
        }

        System.out.println(spiral);
    }
}

