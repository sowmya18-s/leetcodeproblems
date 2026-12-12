class Solution {
    public long maxProduct(int[] nums) {
        int largest=Integer.MIN_VALUE;
        int slargest=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            int val = Math.abs(nums[i]);
            if(val>=largest){
                slargest=largest;
                largest=val;
            }
            else if(val>slargest&&val<largest){
                slargest=val;
            }
        }
        long res=(long)largest*slargest*100000;
        return res;
    }
}