class Solution { 
    public int thirdMax(int[] nums) { 
        long max = Long.MIN_VALUE; 
        long secondMax = Long.MIN_VALUE; 
        long thirdMax = Long.MIN_VALUE; 
        
        for (int num : nums) { 
            // Skip duplicates immediately to clean up the logic below
            if (num == max || num == secondMax || num == thirdMax) {
                continue;
            }
            
            if (num > max) { 
                thirdMax = secondMax; 
                secondMax = max; 
                max = num; 
            } else if (num > secondMax) { // No need to check num != max here anymore
                thirdMax = secondMax; 
                secondMax = num; 
            } else if (num > thirdMax) { // No need to check num != secondMax or max here anymore
                thirdMax = num; 
            } 
        } 
        
        return thirdMax != Long.MIN_VALUE ? (int) thirdMax : (int) max; 
    } 
}
