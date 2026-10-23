class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int left = 0;
        int right = 0;
        int windowSum = 0;
        int count = 0;

        while (right < arr.length) {
            windowSum += arr[right];

            if (right - left + 1 == k) {
                if (windowSum >= k * threshold) {
                    count++;
                }

                windowSum -= arr[left];
                left++;
            }

            right++;
        }

        return count;
    }
}