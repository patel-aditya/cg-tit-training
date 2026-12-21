import java.util.Scanner;

public class CombinedAccessChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int permissionCode = sc.nextInt();
        boolean isView = false;
        boolean isEdit = false;
        boolean isDelete = false;
        if(permissionCode >= 4){
            isDelete = true;
            permissionCode -= 4;
        }
        if(permissionCode >=2){
            isEdit = true;
            permissionCode -= 2;
        }
        if(permissionCode >= 1){
            isView = true;
            permissionCode -= 1;
        }

        System.out.println(isView + " " + isEdit + " " + isDelete);
    }
}
