import java.util.*;

/**
 * Q35
 */
public class Q35 {

    public static void main(String[] args) {
        Map<Integer , Integer> mp = new HashMap<>();

        int[] arr = {1,2,3,2,4,1,5,1};

        for(int i = 0 ; i < arr.length ; i++) {
            mp.put(arr[i] , mp.getOrDefault(arr[i], 0) + 1);
        }

        ArrayList<Integer> f = new ArrayList<>();

        for(int i : mp.keySet()) {
            if (mp.get(i) > 1) {
                f.add(i);
            }
        }

        // have khali array list ne print kara vanu che 
        
    }
}