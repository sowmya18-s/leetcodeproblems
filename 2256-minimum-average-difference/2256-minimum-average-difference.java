class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }
        long min=Long.MAX_VALUE;
        int index=-1;
        long presentSum=0;
        long temp;
        for(int i=0;i<nums.length;i++){
            presentSum+=nums[i];
            sum-=nums[i];
            long rightsum=0;
            if(i!=nums.length-1){
                rightsum=(sum/(nums.length-i-1));
            }
            long leftsum=presentSum/(i+1);
            temp=Math.abs(leftsum-rightsum);
            if(temp<min){
                min=temp;
                index=i;
            }
        }
        return index;
    }
}