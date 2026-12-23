import java.util.Scanner;

public class MaximumUnbrokenStreak {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int profitOrLoss[] = new int[n];
        for(int i= 0; i< n; i++){
            profitOrLoss[i] = sc.nextInt();
        }

        int maxProfit = 0;
        int currentProfit = 0;

        for(int p: profitOrLoss){
          currentProfit += p;
          maxProfit = Math.max(maxProfit, currentProfit);
          if(currentProfit < 0) currentProfit = 0;
        }
        System.out.println(maxProfit);

    }
}
