class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n==1){
            return nums[0];
        }
        if(n==2){
            return Math.max(nums[0],nums[1]);
        }
        int first = dfs(nums,0,1,n-2);
        int last = dfs(nums,1,2,n-1);

        return Math.max(first,last);
    }

    public int dfs(int[] nums, int one, int two,int last){
        int[] dp = new int[nums.length];
        dp[one] = nums[one];
        dp[two] = Math.max(nums[one],nums[two]);
        int index = two+1;
        while(index<=last){
            dp[index] = Math.max(nums[index]+dp[index-2],dp[index-1]);
            index++;
        }

        return dp[last];
    }
}
