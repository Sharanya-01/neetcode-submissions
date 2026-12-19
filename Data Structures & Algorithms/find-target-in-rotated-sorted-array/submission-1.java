class Solution {
    public int search(int[] nums, int target) {
        int l = 0, r = nums.length - 1;

        while(l <= r) {
            int m = l + ((r-l)/2);

            if(nums[m] == target)
                return m;
            
            // Check which half is sorted
        if(nums[l] <= nums[m]) {  // Left half is sorted
            if(target >= nums[l] && target < nums[m]) {
                r = m - 1;  // Target in left half
            } else {
                l = m + 1;  // Target in right half
            }
        } else {  // Right half is sorted
            if(target > nums[m] && target <= nums[r]) {
                l = m + 1;  // Target in right half
            } else {
                r = m - 1;  // Target in left half
            }
        }
        }
        return -1;
    }
}

// 1: [6, 1, 2, 3, 4, 5]
// 2: [5, 6, 1, 2, 3, 4]
// 3: [4, 5, 6, 1, 2, 3]
// 4: [3, 4, 5, 6, 1, 2]
// 5: [2, 3, 4, 5, 6, 1]
// 6: [1, 2, 3, 4, 5, 6]

// 5 2 x

// target < nums[m] && target > nums[r]
// r = m + 1;

// target > nums[m] || target < nums[r]
// l = m - 1;








