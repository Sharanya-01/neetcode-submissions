class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int s = 1;
        int e = numbers.length;

        while(s <= e) {
            if(numbers[s-1]+numbers[e-1] > target)
            e--;
            else if(numbers[s-1]+numbers[e-1] < target)
            s++;
            else
            return new int[] {s, e};
         }
         return new int[] {};
    }
}
