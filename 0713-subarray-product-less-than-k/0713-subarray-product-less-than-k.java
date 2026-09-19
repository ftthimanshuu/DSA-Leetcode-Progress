class Solution {
    public int numSubarrayProductLessThanK(int[] arr, int k) {
        int left = 0;
        int product = 1;
        int count = 0;

        if (k <= 1) {
            return count;
        }

        for (int right = 0; right < arr.length; right++) {
            product = product * arr[right];

            while (product >= k) {
                product /= arr[left];
                left++;
            }

            count += right - left + 1;
        }

        return count;
    }
}