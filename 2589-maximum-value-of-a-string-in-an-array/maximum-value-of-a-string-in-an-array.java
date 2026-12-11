class Solution {
    public int maximumValue(String[] strs) {
        int max=0;
        for(String s:strs){
            try{
                max=Math.max(max,Integer.parseInt(s));
            }catch(NumberFormatException e){
                max=Math.max(max,s.length());
            }
        }
        return max;
    }
}