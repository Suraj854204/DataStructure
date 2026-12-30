class Solution {
    public int numSpecialEquivGroups(String[] words) {
        HashSet<String>set=new HashSet<>();
        for(String word:words){
            StringBuilder even=new StringBuilder();
            StringBuilder odd=new StringBuilder();
            for(int i=0;i<word.length();i++){
                if(i%2==0){
                    even.append(word.charAt(i));
                }else{
                    odd.append(word.charAt(i));
                }
            }
            char[]ev=even.toString().toCharArray();
            char[]od=odd.toString().toCharArray();
            Arrays.sort(ev);
            Arrays.sort(od);

            String key=new String(ev)+"#"+new String(od);
            set.add(key);

        }
        return set.size();
    }
}