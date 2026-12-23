import java.util.*;

public class PascalTriangleBuilder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<ArrayList<Integer>> pascalTriangle = new ArrayList<>();
        ArrayList<Integer> a = new ArrayList<>();
        a.add(1);
        pascalTriangle.add(a);
        int i = 1;
        while(i < n){
            ArrayList<Integer> row = new ArrayList<>();
            row.add(1);
            for(int j = 0; i < pascalTriangle.get(i-1).size()-1; j++){
                row.add(pascalTriangle.get(i-1).get(j) + pascalTriangle.get(i-1).get(j+1));
            }
            row.add(1);
            pascalTriangle.add(row);
            i++;
        }
        System.out.println(pascalTriangle);
    }
}
