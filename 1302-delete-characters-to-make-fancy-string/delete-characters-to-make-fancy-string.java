class Solution {
    public String makeFancyString(String s) {
       char []res=new char[s.length()];
       int j=0;
       for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        if(j>=2 && res[j-1]==ch && res[j-2]==ch)continue;
        res[j++]=ch;
       }
       return new String(res,0,j);
    }
}