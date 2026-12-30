import java.util.ArrayList;
import java.util.List;
public class Q6 {
    public static void main(String[] args) {
        String s = "ABA";
        int n = s.length();

        List<String> strs = new ArrayList<>();
        
        for(int i = 0 ; i < n ; i++) {
            int [] freq = new int[26];

            for(int j = i ; j < n ; j++) {
                
                freq[s.charAt(j) - 'A']++;

                int maxF = 0;
                int minF = Integer.MAX_VALUE;

                for (int k = 0 ; k < 26 ; k++) {
                    if (freq[k] > 0) {
                        minF = Math.min(freq[k] , minF);
                        maxF = Math.max(freq[k] , maxF);
                    }
                }
                if ((maxF - minF) <= 1) {
                    strs.add(s.substring(i , j + 1));
                }
            }
        }
        System.out.println(strs);
    }
}
