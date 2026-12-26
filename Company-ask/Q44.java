public class Q44 {
    public static void main(String[] args) {
        String s = "geeksforgeeks";
        char target = 'e';
        Solution obj = new Solution();
        System.out.println(obj.find(s ,  target));
    }
}


class Solution {
    public static int find(String s , char target) {
        int count = 0;
        for(int i = 0 ; i < s.length() ; i++) {
            if (s.charAt(i) == target) {
                count++;
            }
        }
        return count;
    }
}