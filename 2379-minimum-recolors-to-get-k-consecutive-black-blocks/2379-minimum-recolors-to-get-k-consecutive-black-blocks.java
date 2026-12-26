class Solution {
    public int minimumRecolors(String blocks, int k) {
        int ans=Integer.MAX_VALUE;
        for(int i=0;i<blocks.length();i++){
            char ch=blocks.charAt(i);
            int currAns=0;
            if(ch!='B'){
                currAns++;
            }
            int size=1;
            int j=i+1;
            while(size<k && j<blocks.length()){
                if(blocks.charAt(j)!='B'){
                    currAns++;
                }
                size++;
                j++;
            }
            if(size==k){
            ans=Math.min(ans,currAns);
            }
        }
        return ans;
        
    }
}