class Solution {
    public boolean equalFrequency(String word) {
        int n=word.length();
        HashMap<Character,Integer>map=new HashMap<>();
        for(char ch:word.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(char num:map.keySet()){
            map.put(num,map.get(num)-1);

            HashSet<Integer>set=new HashSet<>();
            for(int freq:map.values()){
                if(freq>0){
                    set.add(freq);
                }
            }
            if(set.size()==1){
                return true;
            }
            map.put(num,map.get(num)+1);
        }
       return false;
    }
}