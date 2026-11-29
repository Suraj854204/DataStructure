class Solution {
    public boolean areSentencesSimilar(String s1, String s2) {
        if(s1.length()>s2.length()){
            return areSentencesSimilar(s2,s1);
        }
        String[]a=s1.split(" ");
        String[]b=s2.split(" ");

        int i=0,j=a.length-1;
        int p=0,q=b.length-1;

        while(i<=j && p<=q && a[i].equals(b[p])){
            i++;
            p++;
        }
        while(i<=j && p<=q && a[j].equals(b[q])){
            j--;
            q--;
        }
        return i>j;


    }
}