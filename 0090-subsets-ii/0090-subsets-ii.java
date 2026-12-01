class Solution {
    public void generate(int index,int[] arr,List<List<Integer>> ans,ArrayList<Integer> temp){
        ans.add(new ArrayList<>(temp));
        for(int i=index;i<arr.length;i++){
            if(i>index&&arr[i]==arr[i-1]){
                continue;
            }
            temp.add(arr[i]);
            generate(i+1,arr,ans,temp);
            temp.remove(temp.size()-1);
        }    
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans=new ArrayList<>();
        generate(0,nums,ans,new ArrayList<>());        
        return ans;
    }
}