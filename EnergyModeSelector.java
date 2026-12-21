import java.util.Scanner;

public class EnergyModeSelector {
    static String summer(double temp){
        String mode = "";
        if(temp > 28){
            mode = "High Cool";
        }else if(temp >23){
            mode = "Eco Cool";
        }else{
            mode = "Fan Only";
        }
        return mode; 
    }

    static String winter(double temp){
        String mode = "";
        if(temp < 16){
            mode = "High Heat";
        }else if(temp <23){
            mode = "Eco Heat";
        }else{
            mode = "Fan Only";
        }
        return mode; 
    }

    public static void main(String[] args) {   
        Scanner sc = new Scanner(System.in);
        char season = sc.next().charAt(0);
        double roomTemp = sc.nextDouble();

        switch (season) {
            case 'S':
                    System.out.println("Summer");
                    System.out.println(summer(roomTemp));
                break;
            case 'W':
                System.out.println("Winter");
                System.out.println(winter(roomTemp));
                break;
        }
    }
}
