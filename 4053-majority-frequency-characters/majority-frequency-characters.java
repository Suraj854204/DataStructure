class Solution {
    public String majorityFrequencyGroup(String s) {
        int freq[]=new int[26];
        for(char ch:s.toCharArray()){
            freq[ch-'a']++;
        }
        HashMap<Integer,StringBuilder>map=new HashMap<>();
        for(int i=0;i<26;i++){
            if(freq[i]>0){
                int count=freq[i];
                map.putIfAbsent(count,new StringBuilder());
                map.get(count).append((char)(i+'a'));

            }
        }
        String ans="";
        int maxsize=0;
        int maxfreq=0;
        for(int f:map.keySet()){
            String group=map.get(f).toString();
            if(group.length()>maxsize || group.length()==maxsize && f>maxfreq){
                maxsize=group.length();
                maxfreq=f;
                ans=group;
            }
        }
        return ans;


    }
}