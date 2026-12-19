class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> numsSet = new HashSet<>();
        for(int i : nums) {
            numsSet.add(i);
        }
        int longest = 0;
        for(int num: numsSet) {
            if(!numsSet.contains(num - 1)){
                int length = 1;

                while(numsSet.contains(num+length))
                    length++;  
                    
                longest = Math.max(longest, length);  
            }
        }
        return longest;
    }
}
