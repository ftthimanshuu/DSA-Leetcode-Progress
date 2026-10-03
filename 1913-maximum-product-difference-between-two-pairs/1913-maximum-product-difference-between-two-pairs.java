class Solution {
    public int maxProductDifference(int[] nums) {
        int max = Integer.MIN_VALUE;
        int secondMax = max;
        int min = Integer.MAX_VALUE;
        int secondMin = min;

        for (int i : nums) {
            if (i >= max) {
                secondMax = max;
                max = i;
            } else if (i > secondMax && i < max) {
                secondMax = i;
            }

            if (i <= min) {
                secondMin = min;
                min = i;
            } else if (i < secondMin && i > min) {
                secondMin = i;
            }
        }

        return (max * secondMax) - (min * secondMin);
    }
}