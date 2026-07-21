import java.util.*;

class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int j = 0;
        for (int i = nums1.length - nums2.length; i < nums1.length; i++) {
            nums1[i] = nums2[j];
            j++;
        }
        
        Arrays.sort(nums1);

        for (int i : nums1) {
            System.out.print (i + " ");
        }
        
    }
}