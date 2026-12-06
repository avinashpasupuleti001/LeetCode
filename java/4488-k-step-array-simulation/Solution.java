class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int ans[]=new int[nums.length];
        for(int i=0;i<ans.length;i++){
            ans[i]=nums[i];
        }
        while(k>0){
            int temp[]=new int[ans.length];
            for(int i=0;i<ans.length;i++){
                temp[i]=ans[i];
                if(i==0){
                    if(ans[i]<=ans[i+1]){
                        temp[i]=ans[i]-1;
                    }else temp[i]=ans[i];
                }
                else if(i==ans.length-1){
                    if(ans[i]>ans[i-1]){
                        temp[i]=ans[i]+1;
                    }else temp[i]=ans[i];
                }
                else{
                    if(ans[i]>ans[i-1] && ans[i]<=ans[i+1])temp[i]=ans[i];
                    else{
                    if(ans[i]>ans[i-1])temp[i]=ans[i]+1;
                    if(ans[i]<=ans[i+1])temp[i]=ans[i]-1;
                    }   
                }
            }
           ans=temp;
           k--;
        }
        return ans;
    }
}