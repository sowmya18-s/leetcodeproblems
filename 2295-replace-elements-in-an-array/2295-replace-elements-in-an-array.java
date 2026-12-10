class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            hm.put(nums[i],i);
        }
        for(int[] arr:operations){
            int ele=arr[0];
            int index=hm.get(ele);
            nums[index]=arr[1];
            hm.remove(arr[0]);
            hm.put(arr[1],index);
        }
        return nums;
    }
}