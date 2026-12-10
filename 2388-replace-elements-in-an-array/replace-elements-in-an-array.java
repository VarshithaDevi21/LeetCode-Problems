class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int [] pos=new int[1000001];
        for(int i=0;i<nums.length;i++)
        {
            pos[nums[i]]=i;
        }
        for(int i=0;i<operations.length;i++)
        {
            int old=operations[i][0];
            int newValue=operations[i][1];
            int index=pos[old];
            nums[index]=newValue;
            pos[newValue]=index;
            pos[old]=-1;
                
        }
    
    return nums;
    }
}