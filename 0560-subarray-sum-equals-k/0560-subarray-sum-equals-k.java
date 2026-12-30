class Solution {
    public int subarraySum(int[] arr, int k){
        HashMap<Integer,Integer> hm=new HashMap<>();
        hm.put(0,1);
        int cs=0;
        int ans=0;
        for(int i=0;i<arr.length;i++){
            cs+=arr[i];
            if(hm.containsKey(cs-k)){
                ans=ans+hm.get(cs-k);
            }
            hm.put(cs,hm.getOrDefault(cs,0)+1);

        }
        return ans;
        
    }
}