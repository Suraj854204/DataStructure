class Solution {
    public int numOfPairs(String[] nums, String target) {
        HashMap<String,Integer>map=new HashMap<>();
        for(String c:nums){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        int count=0;
        for(int i=0;i<target.length();i++){
            String prefix=target.substring(0,i);
            String suffix=target.substring(i);
            if(map.containsKey(prefix) && map.containsKey(suffix)){
                if(prefix.equals(suffix)){
                    int f=map.get(prefix);
                    count+=f*(f-1);
                }else{
                    count+=map.get(prefix)*map.get(suffix);
                }
            }

        }
        return count;
    }
}