class Solution {
    public int reverse(int x) {
        int rev = 0, rem;

        int maxvalue = Integer.MAX_VALUE;
        int minvalue = Integer.MIN_VALUE;

        while (x != 0) {
            rem = x % 10;

            if (rev > maxvalue / 10 ||
                (rev == maxvalue / 10 && rem > 7)) {
                return 0;
            }

            if (rev < minvalue / 10 ||
                (rev == minvalue / 10 && rem < -8)) {
                return 0;
            }

            rev = rev * 10 + rem;
            x /= 10;
        }

        return rev;
    }
}
