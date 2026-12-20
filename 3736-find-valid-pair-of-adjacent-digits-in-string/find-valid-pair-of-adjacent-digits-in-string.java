class Solution {
    public String findValidPair(String s) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(char ch:s.toCharArray()){
            int digit=ch-'0';
            map.put(digit,map.getOrDefault(digit,0)+1);
        }
        for(int i=0;i<s.length()-1;i++){
            int a=s.charAt(i)-'0';
            int b=s.charAt(i+1)-'0';

            if(a!=b && map.get(a)==a && map.get(b)==b){
                return s.substring(i,i+2);
            }
        }
        return "";
    }
}