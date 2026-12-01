class Solution {
    public void generate(int ind,int target,int k,List<List<Integer>> ans,ArrayList<Integer> temp){
        if(temp.size()==k){
            if(target==0){
                ans.add(new ArrayList<>(temp));
            }
            return;
        }
        for(int i=ind;i<=9;i++){
            if(i<=target){
                temp.add(i);
                generate(i+1,target-i,k,ans,temp);
                temp.remove(temp.size()-1);
            }
        }
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans=new ArrayList<>();
        ArrayList<Integer> temp=new ArrayList<>();
        generate(1,n,k,ans,temp);
        return ans;
    }
}