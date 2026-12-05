class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        List<Integer> temp1 = new ArrayList<>();
        List<Integer> temp2 = new ArrayList<>();

        if(n == 1)  return nums[0];
        for(int i = 0; i < n ; i++){
            if(i != 0) temp1.add(nums[i]);
            if(i != n-1) temp2.add(nums[i]); 
        }

        int arr1[] = temp1.stream().mapToInt(i -> i).toArray();
        int arr2[] = temp2.stream().mapToInt(i -> i).toArray();

        return Math.max(robs(arr1), robs(arr2));
    }

    private int robs(int[] nums) {


        int prev = nums[0];
        int prev2 = 0;

        for(int i = 1 ; i < nums.length; i++){

            int pick = nums[i];

            if(i > 1) {
                pick += prev2;
            }

            int notPick = prev;

            int curi = Math.max(pick, notPick);
            prev2 = prev;
            prev = curi;
        }

        return prev;
    }
}