package Basic;
// Decimal to binary
public class Q16 {
    public static void main(String[] args) {
        int n = 5;
        String s = "";

        while (n != 0) 
        {
            int x = n % 2;
            s = x + s;
            n = n / 2;
        }
        System.out.println(s);
    }
}
