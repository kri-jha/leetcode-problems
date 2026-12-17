import java.util.Arrays;

class Solution {
    public int numberOfPermutations(int n, int[][] requirements) {
        final int MOD = 1_000_000_007;
        int[] req = new int[n];
        Arrays.fill(req, -1);
        
        int maxCnt = 0;
        for (int[] r : requirements) {
            req[r[0]] = r[1];
            maxCnt = Math.max(maxCnt, r[1]);
        }
        
        // A prefix of length 1 (index 0) can only have 0 inversions
        if (req[0] > 0) {
            return 0;
        }
        
        // dp[j] = number of valid permutations with j inversions
        long[] dp = new long[maxCnt + 1];
        dp[0] = 1;
        
        for (int i = 1; i < n; i++) {
            long[] newDp = new long[maxCnt + 1];
            
            if (req[i] != -1) {
                int target = req[i];
                long sum = 0;
                for (int j = Math.max(0, target - i); j <= target; j++) {
                    sum = (sum + dp[j]) % MOD;
                }
                newDp[target] = sum;
            } else {
                long windowSum = 0;
                for (int j = 0; j <= maxCnt; j++) {
                    windowSum = (windowSum + dp[j]) % MOD;
                    if (j > i) {
                        windowSum = (windowSum - dp[j - i - 1] + MOD) % MOD;
                    }
                    newDp[j] = windowSum;
                }
            }
            
            dp = newDp;
        }
        
        return (int) dp[req[n - 1]];
    }
}