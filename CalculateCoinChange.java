import java.util.Scanner;

public class CalculateCoinChange{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int paid = sc.nextInt();
        int ticketFare = sc.nextInt();
        int changeOwed = paid - ticketFare;
        System.out.println("Changed Owed: " + changeOwed);
        int[] coins = {500,200,100,50,20,10,5,2,1};
        for(int c: coins){
            int count = changeOwed / c;
            changeOwed -= count * c;
            if(count != 0){
                System.out.print(c + "*" + count + "  ");
            }
        } 
    }
}