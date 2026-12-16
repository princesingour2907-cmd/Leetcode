class Solution {
    public int longestSubarray(int[] nums) {
        int max=1;
        int n=nums.length;
        int left[]=new int[n];
        int right[]=new int[n];
        Arrays.fill(left,1);
        Arrays.fill(right,1);
        for(int i=1;i<n;i++){
           if(nums[i]>=nums[i-1]){
             left[i]=1+left[i-1];
           }
        max=Math.max(left[i],max);
         
        }
        for(int i=n-2;i>=0;i--){
           if(nums[i]<=nums[i+1]){
             right[i]=1+right[i+1];
           }
        }
        for(int i=0;i<n;i++){
            int l=(i>0 ) ? left[i-1] : 0;
            int r=(i<n-1) ? right[i+1] : 0;
            if(i>0 && i<n-1 && nums[i-1]>nums[i+1]){
                max=Math.max(max,Math.max(r+1,l+1));
            }
            else{
                max=Math.max(max,r+1+l);
            }
        }
        return max;
    }
}