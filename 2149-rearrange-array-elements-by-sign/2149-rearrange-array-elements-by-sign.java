class Solution {
    public int[] rearrangeArray(int[] arr) {
        int[] result = new int[arr.length];
        int posIdx = 0; // Tracks the next slot for a positive number (0, 2, 4...)
        int negIdx = 1; // Tracks the next slot for a negative number (1, 3, 5...)
        
        // Single pass through the input array
        for (int num : arr) {
            if (num > 0) {
                result[posIdx] = num;
                posIdx += 2; // Skip to the next even index
            } else {
                result[negIdx] = num;
                negIdx += 2; // Skip to the next odd index
            }
        }
        
        return result;
    }
}
