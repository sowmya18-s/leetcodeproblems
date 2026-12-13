class Solution {
    public void generate(int index,String a,String s,int target, List<String> ans,long result,long prev){
        if(index==s.length()){
            if(result==target){
                ans.add(a);
            }
            return;
        }
        String currstr="";
        long val=0;
        for(int i=index;i<s.length();i++){
            currstr+=s.charAt(i);
            val=val*10+s.charAt(i)-'0';
            if(i>index&&s.charAt(index)=='0') break;
            if(index==0){
                generate(i+1,a+currstr,s,target,ans,val,val);
            }
            else{
                generate(i+1,a+"+"+currstr,s,target,ans,result+val,val);
                generate(i+1,a+"-"+currstr,s,target,ans,result-val,-val);
                generate(i+1,a+"*"+currstr,s,target,ans,result-prev+(prev*val),prev*val);
            }
        }
    }
    public List<String> addOperators(String num, int target) {
        List<String> ans=new ArrayList<>();
        generate(0,"",num,target,ans,0,0);
        return ans;
    }
}