class Solution {
    public int secondHighest(String s) {
        int large=-1;
        int seclarge=-1;
        for(char c:s.toCharArray()){
            if(Character.isDigit(c)){
                int num=c-'0';
               if(num>large) {
                seclarge=large;
                large=num;
                 }
                 else if(num< large && num>seclarge){
                    seclarge=num;
                 }

            }
            else{
                continue;
            }

        }return seclarge;
    }
}