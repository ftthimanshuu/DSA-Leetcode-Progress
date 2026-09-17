class Solution {
    public int[] sortedSquares(int[] arr) {
        for (int i = 0; i < arr.length; i++){
            arr[i] = arr[i] * arr[i];
        }

        int[] result = new int[arr.length];
        int i = result.length - 1;
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            if (arr[left] > arr[right]) {
                result[i] = arr[left];
                i--;
                left++;
            } else {
                result[i] = arr[right];
                i--;
                right--;
            }
        }

        return result;
    }
}