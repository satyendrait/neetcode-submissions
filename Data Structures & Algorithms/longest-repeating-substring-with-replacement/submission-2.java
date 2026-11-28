class Solution {
    public int characterReplacement(String s, int k) {
        if (s == null || s.isEmpty())
            return 0;
        if (s.length() < k)
            return s.length();
        if (s.length() == k)
            return k;
        int[] counts = new int[26];
        int l = 0, r = 0;
        int res = 0;
        while (r < s.length()) {
            char ch = s.charAt(r);
            int i = ch - 'A';
            counts[i] = counts[ch - 'A'] + 1;
            int window = (r - l) + 1;
            int mx = maxCount(counts);
            if ((window - mx) <= k) {
                res = Math.max(res, window);
            }
            r++;
        }
        while (l < r) {
            char ch = s.charAt(l);
            int i = ch - 'A';
            counts[i] = counts[ch - 'A'] - 1;
            int window = (r - l) - 1;
            int mx = maxCount(counts);
            if ((window - mx) <= k) {
                res = Math.max(res, window);
            }
            l++;
        }
        return res;
    }

    int maxCount(int[] counts) {
        int mx = 0;
        for (int i = 0; i < 26; i++) {
            mx = Math.max(counts[i], mx);
        }
        return mx;
    }
}
