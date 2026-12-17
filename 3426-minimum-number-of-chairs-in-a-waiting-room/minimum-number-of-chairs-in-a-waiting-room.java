class Solution {
    public int minimumChairs(String s) {
        int max=0;
        int empty=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='E'){
                empty++;
            }else{
                empty--;
            }
            max=Math.max(max,empty);
        }
        return max;
    }
}