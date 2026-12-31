class Solution {
    public int findCenter(int[][] edges) {
        int a=edges[0][0];
        int b=edges[0][1];
        int a1=edges[1][0];
        int b1=edges[1][1];
        int ans=-1;
        if(a==b1 || a==a1){
            return a;
        }
        return b;
        
    }
}