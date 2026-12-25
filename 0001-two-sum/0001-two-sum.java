class Solution {
    public int[] twoSum(int[] nums, int target) {
    HashMap<Integer,Integer> map=new HashMap<>();
    int i=0;
    while(i<nums.length){
        int need=target-nums[i];
        if(map.containsKey(need)){
            return new int[]{map.get(need),i};
        }
        map.put(nums[i],i);
        i++;
    }
    return new int[]{};
    }
}