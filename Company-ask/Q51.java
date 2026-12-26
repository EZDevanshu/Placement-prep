import java.util.Arrays;

public class Q51 {
    
    public static void main(String[] args) {
        String s = "Introduction to Python";
        Solution obj = new Solution();
        System.out.println(Arrays.toString(obj.find(s)));
    }
}

class Solution {
    public static int[] find(String s) {
        int u = 0;
        int l = 0;

        for (int i = 0 ; i < s.length() ; i++ ){
            if (s.charAt(i) == ' ') {
                continue;
            }
            if (Character.isUpperCase(s.charAt(i)) == true) {
                u++;
            }
            else {
                l++;
            }
        }
        return new int[] {l , u};
    }
}
