import java.util.Arrays;

public class Q50 {
    public static void main(String[] args) {
        String s = "geeks for geeks";

        Solution obj = new Solution();
        System.out.println(Arrays.toString(obj.find(s)));

    }
}


class Solution {
    public static int[] find(String s) {
        int vc = 0;
        int cc = 0;

        for(int i = 0 ; i < s.length() ; i++) {
            if(s.charAt(i) == ' ') {
                continue;
            }
            if (s.charAt(i) == 'A' || s.charAt(i) == 'E' || s.charAt(i) == 'I' || s.charAt(i) == 'O' || s.charAt(i) == 'U' || s.charAt(i) == 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'o' || s.charAt(i) == 'u'){
                vc++;
            }
            else {
                cc++;
            }
        }
        return new int[]{vc , cc};
    }
}
