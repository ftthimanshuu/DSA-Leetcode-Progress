class Solution {
    public int thirdMax(int[] arr) {
        // Use Long objects initialized to null to safely handle Integer.MIN_VALUE
        Long largest = null;
        Long second = null;
        Long third = null;

        for (int i = 0; i < arr.length; i++) {
            long current = arr[i];

            // Skip duplicates to find strictly distinct maximums
            if ((largest != null && current == largest) || 
                (second != null && current == second) || 
                (third != null && current == third)) {
                continue;
            }

            // Your core shift logic, updated for Long object handling
            if (largest == null || current > largest) {
                third = second;
                second = largest;
                largest = current;
            } else if (second == null || current > second) {
                third = second;
                second = current;
            } else if (third == null || current > third) {
                third = current;
            }
        }

        // LeetCode rule: If third max doesn't exist, return the absolute maximum
        if (third == null) {
            return largest.intValue();
        }

        return third.intValue();
    }
}
