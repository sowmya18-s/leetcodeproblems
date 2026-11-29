class Solution {
    public void generate(int index,int target,int[] arr,List<List<Integer>> ans,ArrayList<Integer> temp){
        if(target==0){
            ans.add(new ArrayList<Integer>(temp));
            return;
        }
        for(int i=index;i<arr.length;i++){
            if(i>index&&arr[i]==arr[i-1]){
                continue;
            }
            if(arr[i]>target){
                break;
            }
            temp.add(arr[i]);
            generate(i+1,target-arr[i],arr,ans,temp);
            temp.remove(temp.size()-1);
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans=new ArrayList<>();
        generate(0,target,candidates,ans,new ArrayList<>());
        return ans;
    }
}