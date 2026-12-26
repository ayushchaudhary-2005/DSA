class Solution {
    public int pivotIndex(int[] arr) {
        int larr[]=new int[arr.length];
        int rarr[]=new int[arr.length];
        for(int i=1;i<arr.length;i++){
            larr[i]=arr[i-1]+larr[i-1];
        }
        for(int i=arr.length-2;i>=0;i--){
            rarr[i]=arr[i+1]+rarr[i+1];
        }
        for(int i=0;i<arr.length;i++){
            if(larr[i]==rarr[i]){
                return i;
            }
        }
        return -1;
        
    }
}