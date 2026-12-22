import java.util.Map;
import java.util.HashMap;

class Solution {
    public int subarraySum(int[] arr, int k) {
        int[] prefix = new int[arr.length];

        prefix[0] = arr[0];

        for (int i = 1 ; i < arr.length ; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        Map<Integer , Integer> mp = new HashMap<>();

        mp.put(0 , 1);
        int res = 0;
        for ( int i = 0 ; i < prefix.length ; i++) {
            int curSum = prefix[i] - k;
            if (mp.containsKey(curSum)) {
                res += mp.get(curSum);
            }
            mp.put(prefix[i] , mp.getOrDefault(prefix[i] , 0) + 1);
        }
        return res;
    }
}