class Solution {
    public boolean containsDuplicate(int[] arr) {
         Arrays.sort(arr);
        for(int i=1;i<arr.length;i++){
            if(arr[i-1]==arr[i])//(dublicate(>sorted))
            return true;
        }
        return false;
    }
        
    }
