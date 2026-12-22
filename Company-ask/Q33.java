public class Q33{
    public static void main(String[] args) {
        int [] arr = {2,1,5,1,3,2};

        int k = 3;
        int total = 0;
        for (int i = 0 ; i < k ; i++) {
            total += arr[i];
        }

        
        int l = 1;
        int r = k;

        int tmax = total;
        while (r < arr.length) {
            total += arr[r];
            total -= arr[l- 1];
            r++;
            l++;
            tmax = Math.max(tmax, total);
        }
        System.out.println(tmax);
    }
}