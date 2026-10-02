class Solution {
    public boolean checkIfPangram(String str) {
        int[] freq = new int[26];
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            freq[ch - 97]++;
        }

        for (int i : freq) {
            if (i == 0) {
                return false;
            }
        }

        return true;
    }
}