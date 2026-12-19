class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxLength = 0;
        int l = 0, r = 0;
        int n = s.length();

        HashMap<Character, Integer> hm = new HashMap<>();

        while(r < n) {
            char c = s.charAt(r);
            hm.put(c, hm.getOrDefault(c,0)+1);

            while(hm.getOrDefault(c,0) > 1) {
                char leftChar = s.charAt(l);
                hm.put(leftChar, hm.get(leftChar) - 1);
                if (hm.get(leftChar) == 0) {
                    hm.remove(leftChar);
                }
                l++;
            }

            maxLength = Math.max(maxLength, r - l + 1);
            r++;
        }
        return maxLength;
    }
}
