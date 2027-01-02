class Solution {
    public int secondHighest(String s) {
        int arr[]=new int[10];
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>='0' && ch<='9'){
                arr[ch-'0']++;
            }
        }
        int c=0;
        for(int i=9;i>=0;i--){
            if(arr[i]>=1 && c==1){
                return i;
            }
            if(arr[i]>=1){
                c++;
            }
        }
        return -1;
        
    }
}