class Solution {
    public int numJewelsInStones(String jewels, String stones) {
          HashMap<Character,Integer> hm=new HashMap<>();
   for(int i=0;i<jewels.length();i++){
     hm.put(jewels.charAt(i),hm.getOrDefault(jewels.charAt(i),0)+1);
   }
   int ans=0;
   for(int j=0;j<stones.length();j++){
     if(hm.containsKey(stones.charAt(j))){
       ans++;
     }
   }
   return ans;
    }
}