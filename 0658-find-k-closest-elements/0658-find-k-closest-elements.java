class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int n=arr.length;
        int l=0;int r=n-1;
        for(int i=0;i<n-k;i++){
            if(x-arr[l]>arr[r]-x){
                l++;
            }
            else{
                r--;
            }
        }
        List<Integer> ans=new ArrayList<>(k);
        for(int i=l;i<=r;i++){
            ans.add(arr[i]);
        }
        return ans;
    }
}