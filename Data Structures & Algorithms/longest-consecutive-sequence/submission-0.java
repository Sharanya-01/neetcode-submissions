class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> numsSet = new HashSet<>();
        for(int i = 0; i < nums.length; i++) {
            numsSet.add(nums[i]);
        }
        int longest = 0;
        for(int n: numsSet) {
            if(!numsSet.contains(n-1)) {
                int length = 1;
                while(numsSet.contains(n+length)) {
                    length++;
                }
                longest = Math.max(longest, length);
            }
        }
        return longest;
    }
}
