class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n=nums.length;;
        int[] ans=new int[n];
        Stack<Integer> s=new Stack<>();
        for(int i=n*2-1;i>=0;i--){
            int indx=i%n;
            while(!s.isEmpty() && s.peek()<=nums[indx]){
                s.pop();
            }
            ans[indx]=s.isEmpty()?-1:s.peek();
            s.push(nums[indx]);
        }
        return ans;
    }
}