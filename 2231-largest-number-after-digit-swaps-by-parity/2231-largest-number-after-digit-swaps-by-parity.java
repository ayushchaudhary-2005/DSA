class Solution {
    public int largestInteger(int num) {
        String s=String.valueOf(num);
        char carr[]=s.toCharArray();
        int arr[]=new int[carr.length];
        for(int i=0;i<arr.length;i++){
            arr[i]=carr[i]-'0';
        }
        for(int i=0;i<arr.length;i++){
            int val=arr[i];
            int maxIdx=-1;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]>val && (arr[j]%2==val%2)){
                    maxIdx=j;
                    val=arr[j];
                }
            }
            if(maxIdx!=-1){
                arr[maxIdx]=arr[i];
                arr[i]=val;
            }
        }
        int ans=0;
        for(int i=0;i<arr.length;i++){
            ans=ans*10+arr[i];
        
        }
        return ans;
        
    }
}