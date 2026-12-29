package Basic;

public class Q14 {
    public static void main(String[] args) {
        int n = 42;
        boolean x = false;

        for (int i = 1 ; i <= n + 1 ; i++) {
            if (i * (i + 1) == n) {
                x = true;
                System.out.println("true");
                break;
            }
        }
        if (!x) {
            System.out.println("false");
        }     
    }
    
}
