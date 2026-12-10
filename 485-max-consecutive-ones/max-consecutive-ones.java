class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int currentcount=0;
        int maxcount=0;
        for(int num:nums){
            if(num==1){
                currentcount++;
                maxcount=Math.max(currentcount,maxcount);
            }else {
            currentcount=0;
            }
        }
        
    return maxcount ; }
}