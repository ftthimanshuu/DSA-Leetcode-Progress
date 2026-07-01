class Solution {
    public int reverse(int x) {
        int reverse_number = 0;

        while (x != 0) {
            int lastdigit = x % 10;

            // Overflow check
            if (reverse_number > Integer.MAX_VALUE / 10 || reverse_number < Integer.MIN_VALUE / 10) {
                return 0;
            }

            reverse_number = (reverse_number * 10) + lastdigit;
            x = x / 10;   // the missing line
        }

        return reverse_number;
    }
}
