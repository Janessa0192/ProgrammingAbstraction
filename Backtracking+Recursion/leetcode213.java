class Solution {
    public int rob(int[] nums) {
        

        int n = nums.length;

        if(n==1) return nums[0];

        int case1 = robL(nums,0,n-2);   // exclude last house
        int case2 = robL(nums,1,n-1);   // exclude first house

        return Math.max(case1,case2);
    }

    public static int robL(int[] nums,int start,int end){

        int prev1=0; int prev2=0;       // optimize space complexity from O(n) to O(1)

        for(int i=start;i<=end;i++){
  
            int pick = nums[i]+prev2;
            int notpick = prev1;

            int curr = Math.max(pick,notpick);
            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
    }
}