import java.util.Arrays;
import java.util.Set;
import java.util.HashSet;
class Solution {
    public Set<Integer> findUnique(int[] arr1 , int[] arr2) {
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();

        for(int n : arr1) {
            set1.add(n);
        }

        for(int n : arr2) {
            set2.add(n);
        }

        set1.retainAll(set2);

        return set1;
    }
}

public class Q53 {
    public static void main(String[] args) {
        int[] arr1 = {1,2,1,3,1};
        int[] arr2 = {3,1,3,4,1};

        Solution obj = new Solution();
        System.out.println(obj.findUnique(arr1, arr2));
    }
}
