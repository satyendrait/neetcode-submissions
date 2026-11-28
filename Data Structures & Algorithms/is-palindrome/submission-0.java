class Solution {
    public boolean isPalindrome(String s) {
        if (s == null || s.isEmpty()) {
            return true;
        }
        int l = 0, r = s.length() - 1;
        while (l < r) {
            System.out.println(l + " , " + r);
            while (!Character.isLetterOrDigit(s.charAt(l)) && l <= r) {
                l++;
                System.out.println(l + ", ");
            }
            while (!Character.isLetterOrDigit(s.charAt(r)) && l <= r) {
                r--;
                System.out.println(" , " + r);
            }

            if (Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) {
                return false;
            } else {
                l++;
                r--;
            }
        }

        return true;
    }
}
