class Solution {
    public int waysToMakeFair(int[] nums) {
        int n = nums.length;
        int pfEven[] = new int[n];
        int pfOdd[] = new int[n];
         pfEven[0] = nums[0];
         pfOdd[0] = 0;

        for(int i=1; i<n; i++) {
           if(i % 2 == 0) {
            pfEven[i] = pfEven[i-1] + nums[i];
            pfOdd[i] = pfOdd[i-1];
           } else {
            pfOdd[i] = pfOdd[i-1] + nums[i];
             pfEven[i] = pfEven[i-1];
           }
        }
        int sum_even,sum_odd;
        int count = 0;
        for(int i=0; i<n; i++) {
            if(i==0) {
                sum_even = pfOdd[n-1] - pfOdd[i];
                sum_odd = pfEven[n-1] - pfEven[i];
            } else {
                sum_even = pfEven[i-1] + pfOdd[n-1] - pfOdd[i];
                sum_odd = pfOdd[i-1] + pfEven[n-1] - pfEven[i];
            }
            if(sum_even == sum_odd) {
                count++;
            }
        }
     return count;
    }
}