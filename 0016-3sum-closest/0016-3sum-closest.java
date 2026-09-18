class Solution {
    public int threeSumClosest(int[] arr, int target) {
        Arrays.sort(arr);
        int closestSum = 0;
        int closest = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            int start = i + 1;
            int end = arr.length - 1;
            while (start < end) {
                int sum = arr[i] + arr[start] + arr[end];
                int distance = Math.abs(target - sum);
                if (distance < closest) {
                    closest = distance;
                    closestSum = sum;
                }

                // Exact match
                if (sum == target) {
                    return sum;
                }

                // Move pointers based on sum
                if (sum < target) {
                    start++;
                } else {
                    end--;
                }
            }
        }

        return closestSum;
    }
}