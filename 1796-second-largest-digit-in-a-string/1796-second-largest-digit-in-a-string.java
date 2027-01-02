class Solution {
    public int secondHighest(String s) {
        int l=-1;
        int ans=-1;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>='a'&&s.charAt(i)<='z'){
                continue;
            }
            int n=s.charAt(i)-'0';
            if(n>l){
                ans=l;
                l=n;
            }
            else if(n!=l&&n>ans){
                ans=n;
            }
        }
        return ans;
    }
}