class Solution {
    public char repeatedCharacter(String str) {
        HashSet<Character> set = new HashSet<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (set.contains(ch)) {
                return ch;
            } else {
                set.add(ch);
            }
        }
        return ' ';
    }
}