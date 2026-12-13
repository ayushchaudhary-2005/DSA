class Solution {
    public String replaceDigits(String s) {
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(i%2!=0){
                int num=s.charAt(i)-'0'+s.charAt(i-1);
                char ch=(char)num;
                ans.append(ch);

            }
            else{
                ans.append(s.charAt(i));
            }
        }
        return ans.toString();
        
    }
}