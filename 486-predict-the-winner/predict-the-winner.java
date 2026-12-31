class Solution {
    public boolean predictTheWinner(int[] nums) {
        return predictedWinner(nums,0,nums.length-1,0,0,0);
    }
    public boolean predictedWinner(int[] nums, int left, int right, int p1, int p2, int choice)
    {
       if(left == right)
       {
        if(choice == 0)
        {
            p1 += nums[left];
        }
        else
        {
            p2 += nums[left];
        }
        return p1>=p2?true:false;
       }

       if(choice == 0)
       {
          return predictedWinner(nums,left+1,right,p1+nums[left],p2,1)||predictedWinner(nums,left,right-1,p1+nums[right],p2,1);
       }
       else
       {
           return predictedWinner(nums,left+1,right,p1,p2+nums[left],0)&&predictedWinner(nums,left,right-1,p1,p2+nums[right],0);
       }
    }
}