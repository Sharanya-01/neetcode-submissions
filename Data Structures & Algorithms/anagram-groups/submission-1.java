class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, ArrayList<String>> hm = new HashMap<>();
        for(String s: strs){
            int[] countArr = new int[26];
            for(char c: s.toCharArray()){
                countArr[c - 'a']++;
            }
            String key = Arrays.toString(countArr);
            hm.putIfAbsent(key, new ArrayList<>());
            hm.get(key).add(s);
        }
        return new ArrayList<>(hm.values());
    }
}
