class Solution {
    public int pivotIndex(int[] arr) {

        int [] right = new int[arr.length];
        right[arr.length - 1] = arr[arr.length- 1];

        for(int i = arr.length - 2 ; i >= 0 ; i--) {
            right[i] = right[i + 1] + arr[i];
        }
        int leftSum = 0;

        for(int i = 0; i< arr.length ; i++) {
            
            leftSum += arr[i];
            if(leftSum == right[i]) {
                return i;
            }
        }
        return -1;
    }
}