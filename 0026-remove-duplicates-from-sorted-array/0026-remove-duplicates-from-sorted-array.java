import java.util.*;

class Solution {
    public int removeDuplicates(int[] nums) {
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        for (int i : nums) {
            set.add (i);
        }
        int index = 0;
        for (int i : set) {
            nums[index++] = i;
        }

        return index;
    }
}