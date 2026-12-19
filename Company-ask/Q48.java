import java.util.Arrays;
import java.util.Set;
import java.util.HashSet;

class Solution {
    public static int[] replaceDuplicateWithZeros(int [] arr1 , int[] arr2) {
        int[] f = new int[arr1.length + arr2.length];
        Set<Integer> s = new HashSet<>();
        int i;
        for(i = 0 ; i < arr1.length ; i++) {
            f[i] = arr1[i];
            s.add(arr1[i]);
        }

        for(int j = 0 ; j < arr2.length ; j++) {
            if (s.contains(arr2[j])) {
                f[i++] =  0;
            }
            else{
                f[i++] = arr2[j];
            }
        }

        return f;
    }
}

public class Q48 {
    public static void main(String[] args) {
        int [] arr1 = {7,2,5,9};
        int [] arr2 = {5,9,3,7,8};

        Solution obj = new Solution();
        System.out.println(Arrays.toString(obj.replaceDuplicateWithZeros(arr1,arr2)));

    }
}