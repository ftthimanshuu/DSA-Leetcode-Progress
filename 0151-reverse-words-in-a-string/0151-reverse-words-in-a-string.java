class Solution {
    public String reverseWords(String str) {
        String[] arr = str.trim().split("\\s+");
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            String temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }

        return new String (String.join(" ", arr));
    }
}