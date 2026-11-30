class Solution {
    public boolean canAliceWin(int n) {
        int c=1;
        int remS=n;
        int prev=10;
        while(prev<=remS){
            remS=remS-prev;
            prev=prev-1;
            c++;
        }
        if(c%2==0){
            return true;
        }
        return false;
        
    }
}