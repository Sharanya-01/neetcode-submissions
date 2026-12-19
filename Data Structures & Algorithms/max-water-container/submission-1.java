class Solution {
    public int maxArea(int[] heights) {
        int s = 0, e = heights.length-1;
        int maxArea = 0;
        while(s<e) {
            int h = Math.min(heights[s], heights[e]);
            int width = e - s;
            int area = h*width;
            maxArea = Math.max(area, maxArea);
            if(heights[s] < heights[e])
                s++;
            else
                e--;
        }
        return maxArea;
    }
}
