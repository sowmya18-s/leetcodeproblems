class Solution {
    public boolean substring(String s,int l,int r){
        while(l<r){
            if(s.charAt(l)!=s.charAt(r)){
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
    public String longestPalindrome(String s) {
        int max=Integer.MIN_VALUE;
        int st=0,e=0;
        for(int l=0;l<s.length();l++){
            for(int r=s.length()-1;r>=l;r--){
                if(substring(s, l, r)) {
                    int length = r - l + 1;

                    if(length > max) {
                        max = length;
                        st = l;
                        e = r;
                    }
                    break;
                }
            }
        }
         return s.substring(st,e+1);
    }
   
    
}
