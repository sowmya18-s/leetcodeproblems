class Solution {
    public void generate(int index,int target,int[] arr,List<List<Integer>> ans,ArrayList<Integer> temp){
        if(index==arr.length){
            if(target==0){
                ans.add(new ArrayList<>(temp));
            }
            return;
        }
        if(target>=arr[index]){
            temp.add(arr[index]);
            generate(index,target-arr[index],arr,ans,temp);
            temp.remove(temp.size()-1);
        }
        generate(index+1,target,arr,ans,temp);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        generate(0,target,candidates,ans,new ArrayList<>());
        return ans;
    }
}