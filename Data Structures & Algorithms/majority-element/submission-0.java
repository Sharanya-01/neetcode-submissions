class Solution {
    public int majorityElement(int[] nums) {
        int maj = nums[0], counter = 0;
        for(int i = 0; i < nums.length; i++) {
            if(counter == 0)
                maj = nums[i];
            if(nums[i] == maj)
                counter++;
            else
                counter--;
            
        }
        return maj;
    }
}


// [5, 5, 1, 1, 3, 5, 5]
// i = 0 counter = 1
// i = 1 counter = 2
// i = 2 counter = 1
// i = 3 counter = 0
// i = 4 

