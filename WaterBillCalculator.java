import java.util.Scanner;

public class WaterBillCalculator {
    static double calculateRebate(double usage){
        if(usage < 15){
            return 100; // rebate Rs 100 on usage less than 15kL
        }
        return 0;
    }

    static double calculateLevy(double usageCharge, double usage){
        if(usage > 60){
            return  usageCharge * 0.12; // 12% levy usage charge above 60kL
        }
        return 0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double usage = sc.nextDouble();
        double usageCharge = 0;
        double temp = usage;

        if(temp >= 15){
            usageCharge += (Math.min(temp, 20) * 15);
            temp -= Math.min(temp, 20);
        }
        if(temp != 0){
            usageCharge += (Math.min(temp, 30) * 28);
            temp -= Math.min(temp, 30);
        }
        if(temp != 0){
            usageCharge += temp * 42;
            temp -= temp;
        }
        
        double levy = calculateLevy(usageCharge, usage);
        double rebate = calculateRebate(usageCharge);

        System.out.printf("Usage Charge: %.2f\n", usageCharge);
        System.out.printf("Rebate : Rs%.2f\n", rebate);
        System.out.printf("Levy(12%%) : Rs%.2f\n", levy);
        System.out.printf("Total: Rs %.2f", (usageCharge - rebate + levy));

        

    }    
}
