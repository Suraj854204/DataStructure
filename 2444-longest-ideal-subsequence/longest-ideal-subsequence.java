class Solution {
    public int longestIdealString(String s, int k) {
      HashMap<Character,Integer>map=new HashMap<>();
      int ans=0;
      for(char c:s.toCharArray()){
        int best=0;
        for(char j='a';j<='z';j++){
            if(Math.abs(c-j)<=k){
                best=Math.max(best,map.getOrDefault(j,0));
            }
        }
        map.put(c,Math.max(map.getOrDefault(c,0),best+1));
        ans=Math.max(ans,map.get(c));
      }
      return ans;
    }
}