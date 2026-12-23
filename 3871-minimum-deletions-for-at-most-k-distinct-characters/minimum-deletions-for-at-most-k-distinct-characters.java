class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer>map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char val=s.charAt(i);
            map.put(val,map.getOrDefault(val,0)+1);
        }
        ArrayList<Integer>list=new ArrayList(map.values());
        Collections.sort(list);

        int ans=0;
        while(list.size()>k){
            ans+=list.get(0);
            list.remove(0);
        }
        return ans;
    }
}