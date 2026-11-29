class Solution {
    public List<Integer> majorityElement(int[] nums) {
        Arrays.sort(nums);
         int n=nums.length/3;
         List<Integer> ans=new ArrayList<>();
         int i=0;
        while(i<nums.length){
            int count=1;
            while(i<nums.length-1 && nums[i]==nums[i+1]){
                i++;
                count++;
            }
            if(count>n){
                ans.add(nums[i]);
            }
            i++;
        }
        return ans;
    }
}