import java.util.*;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        
        // 1. Array ko sort karo
        Arrays.sort(nums);
        int n = nums.length;
        
        // 2. Pehla element fix karo (n - 2 tak hi jayenge kyunki kam se kam 3 elements chahiye)
        for (int i = 0; i < n - 2; i++) {
            
            // Optimization: Agar current element > 0 hai, toh aage sum 0 nahi ban sakta
            // if (nums[i] > 0) {
            //     break;
            // }
            
            // Duplicate skip (Outer loop): Same element ko dubara fix mat karo
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            
            // 3. Two pointers initialize karo
            int left = i + 1;
            int right = n - 1;
            
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                
                if (sum == 0) {
                    // Valid triplet mil gaya
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    
                    left++;
                    right--;
                    
                    // Duplicate skip (Inner loop): Left aur Right ke duplicates hatao
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }
                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }
                    
                } else if (sum < 0) {
                    // Sum chhota hai, bada number chahiye
                    left++;
                } else {
                    // Sum bada hai, chhota number chahiye
                    right--;
                }
            }
        }
        
        return result;
    }
}