import  java.util.*;
public class ParcelPriorityAssigner {
    // string to boolean converter
    static boolean convertBoolean(String str){
        if(str.toLowerCase().equals("yes")){
            return true;
        }

        return false;
    }

    // calculate rating
    static int calculateScore(boolean isFragile, boolean isPerishable, boolean express, int distance){
        int score = 0;
        if(isFragile){
            score += 40;
        }
        if(isPerishable){
            score += 50;
        }
        if(express){
            score += 30;
        }
        if(distance > 200){
            score += 20;
        }
        return score;
    }


    // decide urgency
    static String calculateUrgency(int rating){
        String tier = "";
        if(rating >= 80){
            tier = "Tier-1 Urgent";
        }else if(rating >= 40){
            tier = "Tier-2 Fast";
        }else{
            tier = "Tier-3 Standard";
        }

        return  tier;
    }

    //main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Fragile: ");
        String fragile = sc.next();
        System.out.print("Perishable: ");
        String perishable = sc.next();
        System.out.print("Express: ");
        String express = sc.next();
        System.out.print("Distance: ");
        int distance = sc.nextInt();

        boolean isFragile = convertBoolean(fragile);
        boolean isPerishable = convertBoolean(perishable);
        boolean isExpress = convertBoolean(express);

        int priorityScore = calculateScore(isFragile, isPerishable, isExpress, distance);

        String urgency = calculateUrgency(priorityScore);

        System.out.printf("Priority Score: %d | Tier: %s", priorityScore, urgency);


    }
}
