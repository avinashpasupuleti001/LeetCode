class Solution {
    public int countDominantElements(int[] nums) {
        int n=nums.length-1;
        if(nums.length==1)return 1;
        if(nums.length==0)return 0;
        int count=0;
        if(nums[0]>=nums[1]){
            count++;
        }
        if(nums[n]>=nums[n-1]){
            count++;
        }
        for(int i=1;i<n;i++){
            long e1=nums[i-1];
            long e2=nums[i+1];
            double avg=(e1+e2)/2.0;
            if(avg<=nums[i]){
                count++;
            }
        }
        return count;
        // long rs=0;
        // for(int i:nums){
        //     rs+=i;
        // }
        // for(int i=0;i<n;i++){
        //     rs-=nums[i];
        //     double avg=(double)rs/(n-i);
        //     if(avg<nums[i])count++;
        //     rs+=nums[i];
        // }
        // return count;
    }
}