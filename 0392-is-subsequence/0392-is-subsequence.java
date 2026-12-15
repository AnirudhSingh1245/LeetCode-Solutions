class Solution {
    public boolean isSubsequence(String s, String t) {
        int count=0;
        int jj=0;
        for(int i=0;i<s.length();i++){
            for(int j=jj;j<t.length();j++){
                if(s.charAt(i)==t.charAt(j)){
                    count++;
                    jj=j+1;
                    break;
                }
            }
        }
        if(count==s.length()){return true;}
        return false;
    }
}