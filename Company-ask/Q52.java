import java.util.*;
public class Q52 {
    public static void main(String[] args) {
        String s = "1+1+3+1+3";

        Solution obj = new Solution();
        System.out.println(obj.move(s));
    }
}

class Solution {
    public static String move(String s) {
        ArrayList<Integer> arr = new ArrayList<>();

        for (int i = 0 ; i < s.length() ; i++) {
            if (s.charAt(i) != '+') {
                arr.add((int)s.charAt(i));
            }
        }
        
        Collections.sort(arr);
        String str = "";
        int i = 0;
        for (i = 0 ; i < arr.size() - 1; i++) {
            char x = (char) arr.get(i).intValue();
            str += x;
            str += '+';
        }
        str += (char) arr.get(i).intValue();

        return str;
    }
}

