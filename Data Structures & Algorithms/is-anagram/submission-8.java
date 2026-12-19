class Solution {
    public boolean isAnagram(String s, String t) {
        // if(s.length() != t.length())
        //     return false;
        // Map<Character, Integer> smap = new HashMap<>();
        // Map<Character, Integer> tmap = new HashMap<>(); 

        // for(int i = 0; i < s.length(); i++){
        //     smap.put(s.charAt(i),smap.getOrDefault(s.charAt(i),0)+1);
        //     tmap.put(t.charAt(i),tmap.getOrDefault(t.charAt(i),0)+1);
        // }
        // return smap.equals(tmap);

        if(s.length() != t.length())
            return false;
        
        int[] count = new int[26];
        for(char c : s.toCharArray())
            count[c - 'a']++;
        for(char c : t.toCharArray())
            count[c - 'a']--;

        for(int x: count)
            if(x!=0)
                return false;

        return true;
    }
}
