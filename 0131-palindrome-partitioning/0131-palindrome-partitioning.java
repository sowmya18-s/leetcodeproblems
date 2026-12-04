class Solution {
    public boolean ispalindrome(int start,int end,String s){
        while(start<=end){
            if(s.charAt(start++)!=s.charAt(end--)){
                return false;
            }
        }
        return true;
    }
    public void partition(int index,String s,List<List<String>> ans,ArrayList<String> temp){
        if(index==s.length()){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i=index;i<s.length();i++){
            if(ispalindrome(index,i,s)){
                temp.add(s.substring(index,i+1));
                partition(i+1,s,ans,temp);
                temp.remove(temp.size()-1);
            }
        }
    }
    public List<List<String>> partition(String s) {
        List<List<String>> ans=new ArrayList<>();
        ArrayList<String> temp=new ArrayList<>();
        partition(0,s,ans,temp);
        return ans;
    }
}