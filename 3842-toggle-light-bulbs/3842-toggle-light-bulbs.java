class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean arr[]=new boolean[101];
        for(int bulb:bulbs){
            arr[bulb]=!arr[bulb];
        }
        ArrayList<Integer> ans=new ArrayList<>();
        for(int i=0;i<=100;i++){
            if(arr[i]){
                ans.add(i);
            }
        }return ans;
    }
}