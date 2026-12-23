import java.util.Scanner;
public class SaddlePoint {
    static boolean isSaddlePoint(int[][] grid, int row, int col){
        //check row
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < grid.length; i++){
            max = Math.max(max, grid[i][col]);
        }

        // column 
        int min= Integer.MAX_VALUE;
        for(int i = 0; i < grid.length; i++){
            min = Math.min(min, grid[row][i]);
        }
        return grid[row][col] == min && grid[row][col] == max;
    }
    public static void main(String[] args) {
        int[][] grid = new int[3][3];
        int n = grid.length;
        Scanner sc = new Scanner(System.in);
        for(int i= 0; i< n; i++){
            for(int j= 0; j< n; j++){
                grid[i][j] = sc.nextInt();
            }
        }

        for(int i = 0; i< n; i++){
            boolean foundSaddlePoint = false;
            for(int j = 0; j< n; j++){
                if(isSaddlePoint(grid, i, j)){
                    System.out.printf("Saddle Point: %d at (Row %d  Col %d)", grid[i][j], i, j);
                    foundSaddlePoint = true;
                    break;
                }
            }
            if(foundSaddlePoint){
                break;
            }
        }

    }
}
