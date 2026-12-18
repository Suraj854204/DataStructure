class Solution {
    public int countKConstraintSubstrings(String s, int k) {
        int one=0;
        int zero=0;
        int count=0;
        int left=0;
        for(int right=0;right<s.length();right++){
            if(s.charAt(right)=='0'){
                zero++;
            }else{
                one++;
            }
            while(zero>k && one>k){
                if(s.charAt(left)=='0'){
                    zero--;
                }else{
                    one--;
                }
                left++;
            }
            count+=right-left+1;
        }
        return count;
    }
}