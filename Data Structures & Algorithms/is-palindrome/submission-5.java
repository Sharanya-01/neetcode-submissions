class Solution {
    public boolean isPalindrome(String str) {
        int s = 0, e = str.length()-1;
        int n = str.length();
        while(s < e) {
            while(s < n && !isAlphaNum(str.charAt(s)))
                s++;
            while(e > 0 && !isAlphaNum(str.charAt(e)))
                e--;
            if(s < e && Character.toLowerCase(str.charAt(s)) != Character.toLowerCase(str.charAt(e)))
                return false;
            s++;
            e--;
        }
        return true;
    }

    public boolean isAlphaNum(char c) {
        if((c >= 'a' && c <= 'z') ||
        (c >= 'A' && c <= 'Z') ||
        (c >= '0' && c <= '9')) {
            return true;
        }
        return false;
    }
}
