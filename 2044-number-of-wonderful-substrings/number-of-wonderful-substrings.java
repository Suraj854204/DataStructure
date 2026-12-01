class Solution {
    public long wonderfulSubstrings(String word) {
        long freq[]=new long[1024];
        freq[0]=1;
        int mask=0;
        long ans=0;
        for(int i=0;i<word.length();i++){
            int bit=word.charAt(i)-'a';
            mask^=(1<<bit);
            ans+=freq[mask];

        
          for(int j=0;j<10;j++){
              int newMask=mask^(1<<j);
              ans+=freq[newMask];
            }
         freq[mask]++;
        }
        return ans;
    }
}