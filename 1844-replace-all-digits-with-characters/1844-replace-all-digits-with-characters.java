class Solution {
    public String replaceDigits(String s) {
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(i%2==0){
                 char c=s.charAt(i);
                ans.append(c);
            }
            else{
               char c=s.charAt(i-1);
               int digit=s.charAt(i)-'0';
               char newC=(char)(c+digit);
               ans.append(newC);
            }
        }return ans.toString();
    }
}