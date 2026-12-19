class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] freq = new int[26];
        for(char c: s1.toCharArray()) {
            freq[c - 'a']++;
        }

        int matchesNeeded = s1.length();

        int l = 0, r = 0;

        for(r = 0; r < s2.length(); r++) {
            char c = s2.charAt(r);
            if(freq[c - 'a'] > 0){
                matchesNeeded--;
            }
            freq[c - 'a']--;

            if(r-l+1 > s1.length()) {
                char leftChar = s2.charAt(l);
                if(freq[leftChar - 'a'] >= 0) {
                    matchesNeeded++;
                }
                freq[leftChar - 'a']++;
                l++;
            }

            if(matchesNeeded == 0)
            return true;
            
        }
        return false;
    }
}
