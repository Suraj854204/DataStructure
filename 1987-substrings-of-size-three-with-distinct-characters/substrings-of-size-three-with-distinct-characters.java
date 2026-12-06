class Solution {
    public int countGoodSubstrings(String s) {
        int count=0;
        for(int i=0;i+2<s.length();i++){
            HashSet<Character>set=new HashSet<>();
            for(int j=i;j<i+3;j++){
                set.add(s.charAt(j));
            }
            if(set.size()==3){
                count++;
            }
        }
        return count;
    }
}