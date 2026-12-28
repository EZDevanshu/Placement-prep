import java.util.*;

public class Q59{
    public static void main(String[] args) {
        String s = "Pass@123";

        Solution obj = new Solution();
        boolean ans = obj.isValid(s);
        if (ans) {
            System.out.println("valid");
        }
        else {
            System.out.println("Invalid");
        }
    }
}

class Solution {
    public static boolean isValid(String s) {
        if(s == null || s.length() < 8){
            return false;
        }
        boolean haveUper = false;
        boolean haveDigi = false;
        boolean haveSpecial = false;
        int i = 0;
        while (i < s.length()) {
            if (Character.isDigit(s.charAt(i))) {
                haveDigi = true;
            }
            else if ("@#$%!&*".indexOf( (s.charAt(i)) )  != -1){
                haveSpecial = true;
            }
            else if(Character.isUpperCase(s.charAt(i))) {
                haveUper = true;
            }
            i++;
        }

        return haveDigi && haveSpecial && haveUper;
    }
}