class Solution {
    public int minDeletion(String s, int k) {
        int []arr=new int[26];
        for(int i=0;i<s.length();i++){
            int index=s.charAt(i)-'a';
            arr[index]++;
        }
        Arrays.sort(arr);
        int sum=0;
        for(int i=25;i>=0;i--){
            while(i>=0 && k>0){
                if(arr[i]>0){
                    k--;
                }
                i--;
            }
            if(i>=0){
            sum+=arr[i];
            }
        }
        return sum;
    }
}