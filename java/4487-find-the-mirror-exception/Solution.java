class Solution {
    public int findMirrorException(int[] nums) {
        int ans=-1;
        ArrayList<Integer> al=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            al.add(nums[i]);
        }
        for(int i=0;i<nums.length;i++){
            int rev=fun(nums[i]);
            if(!al.contains(rev)){
               ans=nums[i];
            }
        }
        return ans;
    }
    public static int fun(int num){
        int rev=0;
        while(num>0){
            int digit=num%10;
            rev=rev*10+digit;
            num/=10;
        }
        return rev;
    }
}