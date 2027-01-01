class Solution {
    public int findL(int arr[],int s,int e,int target){
        int ans=-1;
        while(s<=e){
            int mid=s+(e-s)/2;
            if(arr[mid]==target){
                ans=mid;
                e=mid-1;
            }
            else if(arr[mid]>target){
                e=mid-1;
            }
            else{
                s=mid+1;
            }
        }
        return ans;

    }
    public int findR(int arr[],int s,int e,int target){
         int ans=-1;
        while(s<=e){
            int mid=s+(e-s)/2;
            if(arr[mid]==target){
                ans=mid;
                s=mid+1;
            }
            else if(arr[mid]>target){
                e=mid-1;
            }
            else{
                s=mid+1;
            }
        }
        return ans;
        
    }
    public int[] searchRange(int[] arr, int target) {
        int ans[]=new int[2];
        int s=0;
        int e=arr.length-1;
        while(s<=e){
            int mid=s+(e-s)/2;
            if(arr[mid]==target){
                int left=findL(arr,0,mid,target);
                int right=findR(arr,mid,arr.length-1,target);
                ans[0]=left;
                ans[1]=right;
                return ans;
            }
            else if(arr[mid]>target){
                e=mid-1;

            }
            else{
                s=mid+1;
            }
        }
        ans[0]=-1;ans[1]=-1;
        return ans;
    }
}