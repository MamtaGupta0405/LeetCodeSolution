class Solution {
    public void merge(int[] arr1, int m, int[] arr2, int n) {
       int ans[]=new int[m+n];
        int idx1=0,idx2=0,idx3=0;
        while(idx1<m  && idx2<n){
            if(arr1[idx1]<arr2[idx2]){
                ans[idx3]=arr1[idx1];
                idx1++;
                idx3++;
            }
            else{
                ans[idx3]=arr2[idx2];
                idx2++;
                idx3++;
            }
        }
        while(idx1<m){
            ans[idx3]=arr1[idx1];
            idx1++;
            idx3++;
        }
        while(idx2<n){
            ans[idx3]=arr2[idx2];
            idx2++;
            idx3++;
        }
       for(int i=0;i<ans.length;i++){
        arr1[i]=ans[i];
       }
           
    }
}