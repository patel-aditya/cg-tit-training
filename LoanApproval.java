import java.util.Scanner;

public class LoanApproval{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int creditScore = sc.nextInt();
        int income = sc.nextInt();
        double debt = sc.nextInt();

        if(creditScore < 600){
            System.out.println("Rejected");
        }else if(creditScore < 750 && debt <= 35 && income >= 400000){
            System.out.println("Approved (Standard 11.5%");
        }else if(debt <= 40){
            System.out.println("Approved (Prime 9.0%)");
        }else{
            System.out.println("Manual Review");
        }
        
    }
}