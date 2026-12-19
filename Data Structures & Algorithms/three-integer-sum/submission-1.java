class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        for(int i = 0; i < nums.length; i++) {
            int a = nums[i];
            int target = -a;
            if(i > 0 && nums[i] == nums[i-1])
                continue;
            int s = i + 1;
            int e = nums.length - 1;
            while(s < e) {
                if(nums[s]+nums[e] > target)
                    e--;
                else if(nums[s]+nums[e] < target)
                    s++;
                else{
                    res.add(List.of(a, nums[s], nums[e]));
                    while(s < e && nums[s] == nums[s+1]) s++;
                    while(s < e && nums[e] == nums[e-1]) e--;
                    s++;
                    e--;
                }
            }
        }
        return res;
    }
}
