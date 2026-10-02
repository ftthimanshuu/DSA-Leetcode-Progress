class Solution {
    public int findLucky(int[] arr) {
        int[] freq = new int[501];
        for (int i = 0; i < arr.length; i++) {
            int index = arr[i];
            freq[index]++;
        }

        int largest = Integer.MIN_VALUE;

        for (int i = 1; i < freq.length; i++) {
            if (freq[i] == i) {
                if (freq[i] > largest) {
                    largest = freq[i];
                }
            }
        }

        if (largest != Integer.MIN_VALUE) {
            return largest;
        } else {
            return -1;
        }
    }
}