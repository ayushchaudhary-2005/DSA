class Solution {
    class Pair{
        int val;
        char ch;
        public Pair(int val,char ch){
            this.val=val;
            this.ch=ch;

        }
    }
    public int minDeletion(String s, int k) {
        PriorityQueue<Pair> pq=new PriorityQueue<>((a,b)->a.val-b.val);
        int arr[]=new int[26];
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            arr[ch-'a']++;
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                pq.add(new Pair(arr[i],(char)('a'+i)));
            }
        }
        if(pq.size()<=k){
            return 0;
        }
        int dist=pq.size();
        int ans=0;
        while(dist>k && !pq.isEmpty()){
            Pair curr=pq.poll();
            int val=curr.val;
            ans=ans+val;
            dist--;

        }
        return ans;
    }
}