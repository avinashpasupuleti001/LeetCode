class Solution {
    public int missingNumber(int[] nums) {
    int n=nums.length;
    int a=0,b=0;
     for(int i=0;i<=n;i++){
        a^=i;
      }
    
      for(int i=0;i<nums.length;i++){
         b^=nums[i];
      }
     
     return a^b;
     }
}
// class Solution {
//     public int missingNumber(int[] nums) {
//         int large=nums[0];
//         int sum=0;
//         int n=nums.length;
//         for(int i=0;i<nums.length;i++){
//             sum+=nums[i];
//         }
//         int max=0;
//         for(int i=1;i<=n;i++){
//             max+=i;
//         }
//         return max-sum;
//     }
