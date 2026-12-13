class Solution {
    public int missingNumber(int[] nums) {
        int xor=nums.length;
        // int xor1=0;
        // int xor2=0;
        // for(int i=0;i>=nums.length;i++){
        //  xor1=xor1^i;
        // }
        // for(int i=0;i<nums.length;i++){
        //     xor2=xor2^nums[i];
        // }
        // int missingnum=xor1^xor2;
        // return missingnum;
        for(int i=0;i<nums.length;i++){
            xor=xor^i^nums[i];
        }
        return xor;
    }
}