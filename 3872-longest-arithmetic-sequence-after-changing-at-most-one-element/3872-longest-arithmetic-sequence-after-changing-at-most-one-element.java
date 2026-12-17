class Solution {
    public int longestArithmetic(int[] nums) {
        int n=nums.length;
        if(n<=2) return n;
        int left[]=new int[n];
        int right[]=new int[n];
        int ans=1;
        Arrays.fill(left,2);
        Arrays.fill(right,2);
        left[0]=1;
        right[n-1]=1;
        
        for(int i=2;i<n;i++){
            if(nums[i]-nums[i-1]==nums[i-1]-nums[i-2]){
                left[i]=1+left[i-1];
            }
        }
        for(int i=n-3;i>=0;i--){
            if(nums[i+1]-nums[i]==nums[i+2]-nums[i+1]){
                right[i]=1+right[i+1];
            }}
       ans=Math.max(left[n-2],right[1])+1;
        for(int i=1;i<n-1;i++){
            int diff=nums[i+1]-nums[i-1];
            int curr=Math.max(left[i-1],right[i+1])+1;
            if(diff%2==0){
                diff=diff/2;
                int a=1;
                int b=1;
                if(i>1 && nums[i-1]-nums[i-2]==diff){
                    a=left[i-1];
                }
                if(i<n-2 && nums[i+2]-nums[i+1]==diff){
                    b=right[i+1];
                }
                curr=Math.max(curr,a+b+1);
            } 
            ans=Math.max(curr,ans);
        }return ans;
    }
}