class Solution {
    public void moveZeroes(int[] arr) {
        
        int x = 0;

        for (int i = 0 ; i < arr.length ; i++) {
            if (arr[i] != 0) {
                arr[x++] = arr[i];
            }
        }

        while (x < arr.length) {
            arr[x++] = 0;
        }
    }
}