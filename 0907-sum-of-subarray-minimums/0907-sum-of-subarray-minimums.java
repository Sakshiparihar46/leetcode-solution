class Solution {
    public int sumSubarrayMins(int[] arr) {
        int n=arr.length;
        long mod=1000000007L;
        int[] ps=new int[n];
        int[] ns=new int[n];
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]){
                st.pop();
            }
            ps[i]=st.isEmpty()?-1:st.peek();
            st.push(i);
        }
        st.clear();

        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()]>arr[i]){
                st.pop();
            }
            ns[i]=st.isEmpty()?n:st.peek();
            st.push(i);
        }

        long sum=0;
        for(int i=0;i<n;i++){
            long left=i-ps[i];
            long right=ns[i]-i;

            long contri=(arr[i] * left % mod) * right % mod;
            sum=(sum + contri) % mod;
        }

        return (int)sum;
    }
}