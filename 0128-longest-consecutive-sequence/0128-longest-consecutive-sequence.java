class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        HashSet<Integer> s = new HashSet<>();

        if(n==0)
        {
            return 0;
        }

        for(int num : nums)
        {
            s.add(num); // removing duplicates 
        }

        int l =0;
       for(int num :s)
       {
        if(!s.contains(num-1))
        {
            int curr = num;
            int st =1;

        

        while(s.contains(curr+1))
        {
            curr++;
            st++;
        }
        

        l = Math.max(l, st);
       }
       }
       return l;
    }
}