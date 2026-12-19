class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = 0;
        int res = 0;
        for(int p : piles) {
            if(p>max)
                max = p;
        }

        int l = 1, r = max;
        while(l<=r) {
            int m = l + ((r-l)/2);
            
            long totalTime = 0;

            for(int p: piles) {
                totalTime += Math.ceil((double)p/m);
            }

            if(totalTime  <= h){
                res = m;
                r = m - 1;
            }
            else {
                l = m + 1;
            }
        }
        return res;
    }
}