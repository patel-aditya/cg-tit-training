public class SpiralShelfWalk {
    public static void main(String[] args) {
        int[][] g = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        int top = 0, bot = 2, left = 0, right = 2, cnt = 0;
        System.out.print("Spiral Order: [");
        while (top <= bot && left <= right) {
            for (int c = left; c <= right; c++)
                System.out.print((cnt++ > 0 ? ", " : "") + g[top][c]);
            top++;
            for (int r = top; r <= bot; r++)
                System.out.print(", " + g[r][right]);
            right--;
            if (top <= bot) {
                for (int c = right; c >= left; c--)
                    System.out.print(", " + g[bot][c]);
                bot--;
            }
            if (left <= right) {
                for (int r = bot; r >= top; r--)
                    System.out.print(", " + g[r][left]);
                left++;
            }
        }
        System.out.println("]");
    }
}

// import java.util.Scanner;

// public class SpiralClockWiseInspection{
// public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// int[][] grid = new int[3][3];
// for(int i = 0; i < 3; i++){
// for(int j = 0; j< 3; j++){
// grid[i][j] = sc.nextInt();
// }
// }
// int[] res = new int[9];

// int top = 0, bottom = grid.length -1;
// int left = 0, right = grid[0].length - 1;
// int k = 0;

// while(top <= bottom && left <= right){
// for(int j = left; j <= right; j++){
// res[k++] = grid[top][j];
// }
// top++;

// for(int i = top; i <= bottom; i++){
// res[k++] = grid[i][right];
// }
// right--;

// if(top <= bottom){
// for(int j = right; j >= left; j--){
// res[k++] = grid[bottom][j];
// }
// bottom--;
// }

// if(left <= right){
// for(int i = bottom; i >= top; i--){
// res[k++] = grid[i][left];
// }
// left++;
// }
// }

// for(int i = 0; i < res.length; i++){
// System.out.print(res[i] + (i == res.length - 1 ? "" : " "));
// }
// }
// }