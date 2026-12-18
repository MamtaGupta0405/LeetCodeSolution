class Solution {
    public int[] twoSum(int[] num, int tar) {
        int ans[]=new int[2];
        int str=0;
        int end=num.length-1;
        while(str<end){
            int temp=num[str]+num[end];
            if(temp==tar){
                ans[0]=str+1;
                ans[1]=end+1;
                return ans;
            }else if (temp>tar) {
                end--;
                
            }
            else{
                str++;
            }

        }
        return ans;
    }
}