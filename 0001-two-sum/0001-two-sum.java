class Solution {
    public int[] twoSum(int[] num, int tar) {
        
        int ans[] = new int[2];
        for(int i = 0; i < num.length; i++) {
            for(int j = i + 1; j < num.length; j++) {
                 if(num[i] + num[j] == tar) {

                    ans[0] = i;
                    ans[1] = j;

                    return ans;
                }
            }
        }

        
        return new int[]{-1, -1};
    }
    }