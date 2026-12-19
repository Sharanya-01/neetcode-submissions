class Solution {
    public boolean isPalindrome(String str) {
        int strLength = str.length();
        int start = 0;
        int end = strLength - 1;
        while(end >= start) {
            while(start < end && !isAlphaNumeric(str.charAt(end)))
                end--;
            while(start < end && !isAlphaNumeric(str.charAt(start)))
                start++;
            if(!(Character.toLowerCase(str.charAt(start)) == 
            Character.toLowerCase(str.charAt(end)))) {
                return false;
            }
            end--;
            start++;
        }
        return true;
    }
    public boolean isAlphaNumeric(char c) {
        if((c >= 'A' && c <= 'Z') || 
        (c >= 'a' && c <= 'z') ||
        (c >= '0' && c <= '9'))
        return true;
        return false;
    }
}
