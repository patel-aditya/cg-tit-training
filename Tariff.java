import java.util.Scanner;

public class Tariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char zone = sc.next().charAt(0);

        int weight = sc.nextInt();
        boolean hazardous = sc.nextBoolean();
        boolean priority = sc.nextBoolean();
        double total = 0;
        double price = 0;
        double heavyFee = 0;
        double hazardFee = 0;
        switch (zone) {
            case 'N':
                price = weight * 12;
                break;
            case 'S':
                price = weight * 15;
                break;
            case 'E':
                price = weight * 18;
                break;
            case 'W':
                price = weight * 14;
                break;
        }

        if(weight > 50){
           heavyFee  += (price * 10)/100.0;
        }

        if(hazardous) hazardFee = 500;

        if(priority) total *= 1.25;

        System.out.println("Zone Base Charge: Rs "+ price);
        System.out.println("Heavy Fee (10%): Rs " + heavyFee);
        System.out.println("Hazard Escort Fee: Rs " + hazardFee);
        System.out.println("Priority Total : Rs " + total);


    }

}
