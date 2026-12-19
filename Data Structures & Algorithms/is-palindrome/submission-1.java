class Solution {
    public boolean isPalindrome(String s) {
        int f = 0;
        int l = s.length()-1;
        while(f < l) {
            while( f < l && !isAlphaNum(s.charAt(f))) {
                f++;
            }
            while( f < l && !isAlphaNum(s.charAt(l))) {
                l--;
            }
            if(Character.toLowerCase(s.charAt(f)) != Character.toLowerCase(s.charAt(l)))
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
