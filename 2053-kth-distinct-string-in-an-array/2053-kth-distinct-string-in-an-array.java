class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> hm=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            String curr=arr[i];
            hm.put(curr,hm.getOrDefault(curr,0)+1);
        }
        int c=1;
        for(int i=0;i<arr.length;i++){
            String curr=arr[i];
            if(hm.get(curr)==1 && c==k){
                return curr;
            }
            else if(hm.get(curr)==1){
                c++;
            }
        }
        return "";
        
    }
}