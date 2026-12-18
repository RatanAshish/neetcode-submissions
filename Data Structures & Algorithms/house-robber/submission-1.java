class Solution {
    public int rob(int[] nums) {
        int n= nums.length;
        int[] dp= new int[n+1];
        // Initialization from base condition
        dp[0]=0;
        dp[1]=nums[0];

        // Choice diagram-> loop
        for(int i=2; i<=n; i++){
            int include= nums[i-1] + dp[i-2];
            int exclude= dp[i-1];
            dp[i]= Math.max(include,exclude);
        }
        return dp[n];
    }
}
