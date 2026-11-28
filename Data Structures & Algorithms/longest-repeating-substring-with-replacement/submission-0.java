class Solution {
    public int characterReplacement(String s, int k) {
        if (s == null || s.isEmpty())
            return 0;
        if (s.length() < k)
            return s.length();
        if (s.length() == k)
            return k;
        int mx = 0;
        char cc;
        int l = 0, r = 0;
        int nm = 0;
        while (r < s.length()) {
            if (s.charAt(l) == s.charAt(r)) {
                r++;
                mx = Math.max(mx, r - l);
            } else {
                nm++;
                if (nm <= k) {
                    r++;
                    mx = Math.max(mx, r - l);
                } else {
                    cc = s.charAt(l);
                    while (cc == s.charAt(l)) {
                        l++;
                    }
                }
            }
        }
        return mx;
    }
}
