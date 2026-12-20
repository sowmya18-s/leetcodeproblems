class Solution {
    public long subArrayRanges(int[] nums) {
        long sum=0;
        int l=0,r=0;
        while(l<nums.length-1){
            r=l;
            int largest=Integer.MIN_VALUE,smallest=Integer.MAX_VALUE;
            while(r<nums.length){
                if(nums[r]>largest){
                    largest=nums[r];
                }
                if(nums[r]<smallest){
                    smallest=nums[r];
                }
                long curr=(long)largest-smallest;
                sum+=curr;
                r++;
            }
            l++;
        }
        return sum;
    }
}