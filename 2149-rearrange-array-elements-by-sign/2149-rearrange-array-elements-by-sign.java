class Solution {
    public int[] rearrangeArray(int[] arr) {
        int[] positiveArray = new int[arr.length / 2];
        int[] negativeArray = new int[arr.length / 2];
        int p = 0;
        int n = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                positiveArray[p++] = arr[i];
            } else {
                negativeArray[n++] = arr[i];
            }
        }

        p = 0;
        n = 0;
        
        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0) {
                arr[i] = positiveArray[p++];
            } else {
                arr[i] = negativeArray[n++];
            }
        }

        return arr;
    }
}