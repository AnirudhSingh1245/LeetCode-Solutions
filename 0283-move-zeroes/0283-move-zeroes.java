class Solution {
    public void moveZeroes(int[] nums) {
        int ii=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                int temp=nums[ii];
                nums[ii]=nums[i];
                nums[i]=temp;
                ii++;
            }
        }
    }
}