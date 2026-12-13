class Solution {
    public int[] runningSum(int[] nums) {
        int n=nums.length;
        int [] runsum=new int[n];
        int sum =0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            runsum[i]=sum;
        }
        return runsum;
    }
}