class Solution {
    public boolean validPalindrome(String s) {
        int f = 0, l = s.length() - 1;
        while( f < l ) {
            if(s.charAt(f) != s.charAt(l))
                return (isPlaindrome(s, f, l-1) || isPlaindrome(s, f+1, l));
            f++;
            l--;
        }
        return true;
    }

    public boolean isPlaindrome(String s, int f, int l) {
        while( f < l) {
            if(s.charAt(f) != s.charAt(l))
            return false;
            f++;
            l--;
        }
        return true;
    }

    public boolean isAlphaNum(char c) {
        return ((c >= 'A' && c <= 'Z') ||
                (c >= 'a' && c <= 'z') ||
                (c >= '0' && c <= '9'));
    }
}