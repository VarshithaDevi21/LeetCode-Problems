
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();

        int zero = 0;
        int one = 0;

        for (int j = 0; j < t.length(); j++) {

            char ch = t.charAt(j);

            int nextZero = zero;
            int nextOne = one;

            // Match without replacement
            if (zero < n && s.charAt(zero) == ch) {
                nextZero = zero + 1;
            }

            // Match after using replacement
            if (one < n && s.charAt(one) == ch) {
                nextOne = one + 1;
            }

            // Use replacement at the current character
            if (zero < n) {
                nextOne = Math.max(nextOne, zero + 1);
            }

            zero = nextZero;
            one = nextOne;
        }

        return zero == n || one == n;
    }
}
