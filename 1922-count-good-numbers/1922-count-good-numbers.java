class Solution {
    long mod=1000000007;
    public long bow(long x,long n){
        long nn=n;
        long ans=1;
        while(nn>0){
            if(nn%2==0){
                x=(x*x)%mod;
                nn=nn/2;
            }
            else{
                ans=(ans*x)%mod;
                nn=nn-1;
            }
        }
        return ans;
    }
    public int countGoodNumbers(long n) {
        long even=(n+1)/2;
        long odd=n/2;
        long ans=(bow(5,even)*bow(4,odd))%mod;
        return (int)ans;
    }
}