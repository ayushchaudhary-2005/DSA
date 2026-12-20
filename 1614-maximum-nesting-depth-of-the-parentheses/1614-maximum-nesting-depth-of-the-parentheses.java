class Solution {
    public int maxDepth(String s) {
        int ans=0;
        int mans=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='('){
                ans++;
                mans=Math.max(mans,ans);
            }
            if(ch==')'){
                ans--;
            }
        }
        return mans;
        
    }
}