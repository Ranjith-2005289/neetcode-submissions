class Solution {
    public int characterReplacement(String s, int k) {
        int[] f = new int[26];
        int l = 0, ans = 0;

        for (int r = 0; r < s.length(); r++) {
            f[s.charAt(r) - 'A']++;

            int max = 0;
            for (int i = 0; i < 26; i++) {
                max = Math.max(max, f[i]);
            }

            while ((r - l + 1) - max > k) {
                f[s.charAt(l) - 'A']--;
                l++;

                max = 0;
                for (int i = 0; i < 26; i++) {
                    max = Math.max(max, f[i]);
                }
            }

            ans = Math.max(ans, r - l + 1);
        }

        return ans;
    }
}