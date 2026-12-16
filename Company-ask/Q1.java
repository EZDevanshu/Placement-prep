import java.util.*;

public class Q1{

    public static int[] valid(int[] arr) {
        Map<Integer , Integer> mp = new HashMap<>();

        for(int i = 0 ; i < arr.length ; i++) {
            mp.put(arr[i], mp.getOrDefault(arr[i], 0) + 1);
        }

        int unique = mp.size();
        List<Integer> res = new ArrayList<>();
        for(int i : mp.keySet()){
            if (mp.get(i) > unique){
                res.add(i);
            }
        }
        return res.stream().mapToInt(i -> i).toArray();
    }
    public static void main(String[] args) {
        int[] arr = {1,1,1,2,2,2,3};

        System.out.println(Arrays.toString(valid(arr)));
    }
}