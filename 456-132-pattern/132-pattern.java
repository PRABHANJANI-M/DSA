class Solution {
    public boolean find132pattern(int[] nums) {
        Stack<Integer> stack= new Stack<>();
        int sec=Integer.MIN_VALUE;
        int n=nums.length;
        for(int i=n-1;i>=0;i--)
        {
            if(sec>nums[i])
            {
                return true;
            }
            while(!stack.isEmpty() && stack.peek()<nums[i])
            {
                sec=stack.pop();
            }
            stack.push(nums[i]);
        }
        return false;
    }
}