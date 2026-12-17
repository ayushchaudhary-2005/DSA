class Solution {
    public int[] twoSum(int[] arr, int target) {
        int ans[]=new int[2];
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int rem=target-arr[i];
            if(hm.containsKey(arr[i])){
                ans[0]=hm.get(arr[i]);
                ans[1]=i;
                return ans;
            }
            else{
                hm.put(rem,i);
            }
        }
        return ans;
        
    }
}