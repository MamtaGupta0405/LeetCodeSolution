class Solution {
    public int majorityElement(int[] arr) {
        if(arr.length==1)
        return arr[0];
        Arrays.sort(arr);
        int n = arr.length / 2;
        int c = 1;
        int str = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[str] == arr[i]) {
                c++;
            } else {

                c = 1;
                str = i;
            }
            if (c > n) {
                return arr[str];
            }

        }

        return -1;
    }   
    }
