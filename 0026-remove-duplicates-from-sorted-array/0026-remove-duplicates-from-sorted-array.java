import java.util.*;

class Solution {
    public int removeDuplicates(int[] arr) {
        int i = 0;
        int j = 1;

        while (j < arr.length) {
            if (arr[i] == arr[j]) j++;
            else {
                arr[++i] = arr[j];
            }
        }

        return i + 1;
    }
}