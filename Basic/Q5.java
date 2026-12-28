package Basic;
import java.util.*;

public class Q5 {
    public static void main(String[] args) {
        System.out.println("Enter the start number : ");

        Scanner sc = new Scanner(System.in);

        int s = sc.nextInt();
        System.out.println("Enter the end num : ");

        int e = sc.nextInt();
        
        for(int i = s ; i <= e ; i++) {
            boolean check = true;
            if (i <= 1) {
                    check = false;
            }
            else {
                for (int j = 2 ; j * j <= i ; j++) {
                    if (i % j == 0) {
                        check = false;
                        break;
                    }
                }
            }
            if (check) {
                    System.out.println(i + " ");
            }
        }
    }
}
