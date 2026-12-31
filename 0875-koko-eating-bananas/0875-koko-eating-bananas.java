class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int lo =1;
        int hi =0;
        for(int i=0; i<piles.length; i++)
        {
            hi = Math.max(hi , piles[i]);

        }
int ans = hi;

        while(lo<=hi)
        {
            int mid = (lo+ hi)/2;

            if(check(piles , mid , h))
            {
                ans=mid;
                hi= mid-1;
            } else 
            {
                lo= mid+1;

            }
        }
        return ans;
    }


    static boolean check(int[] piles, int s , int h)
    {
        long rt =0;
        for(int b : piles)
        {
            rt+=((long) b+s-1)/s;
        }

        return rt<=h;
    }
}