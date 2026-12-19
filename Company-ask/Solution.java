class Solution {
    public int[] shuffle(int[] arr, int n) {
        int [] f = new int[arr.length];

        int k = 0;
        for(int i = 0 ; i < n ; i++) {
            f[k++] = arr[i];
            f[k++] = arr[n + i];
        }
        return f;
    }
}