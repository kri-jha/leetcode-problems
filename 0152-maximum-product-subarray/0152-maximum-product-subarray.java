class Solution {
    public int maxProduct(int[] nums) {
       int n = nums.length;
       int maxp = nums[0];
       int minp= nums[0];
      int ans =nums[0];

      for(int i=1; i<n; i++)
      {
        int curr = nums[i];
        if(curr<0)
        {
            int temp = maxp;
            maxp = minp;
            minp = temp;
        }

        maxp = Math.max(curr, maxp*curr);
         minp = Math.min(curr, minp*curr);

         ans = Math.max(ans, maxp);
      }
      return ans;
    }
}