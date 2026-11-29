class Solution {
    public int longestBeautifulSubstring(String word) {
        int ans=0;
        int vow=1;
        int len=1;
        for(int i=1;i<word.length();i++){
            if(word.charAt(i)==word.charAt(i-1)){
                len++;
            }else if(word.charAt(i)>word.charAt(i-1)){
                len++;
                vow++;
            }else{
                len=1;
                vow=(word.charAt(i)=='a')?1:0;
            }
            if(vow>=5){
                ans=Math.max(ans,len);
            }

        }
        return ans;
    }
}