class Solution {
    class Pair{
        int val;
        int idx;
        public Pair(int val,int idx){
            this.val=val;
            this.idx=idx;
        }
    }
    public int[] arrayRankTransform(int[] arr) {
        Pair narr[]=new Pair[arr.length];
        for(int i=0;i<arr.length;i++){
            narr[i]=new Pair(arr[i],i);
        }
        int count=0;
        Arrays.sort(narr,(a,b)->a.val-b.val);
        for(int i=0;i<narr.length;i++){
            if(i>0 && narr[i].val==narr[i-1].val){
                arr[narr[i].idx]=count;
            }
            else{
                count++;
                arr[narr[i].idx]=count;
            }
        }
                
        return arr;
    }
}