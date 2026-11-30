class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        
        recurr(0, ans, nums);
        return ans;
    }

        private void swap(int i , int j, int[] nums){
        int t = nums[i];
        nums[i] = nums[j];
        nums[j] = t;
    }

    private void recurr(int idx, List<List<Integer>> ans, int []nums){
        if(idx == nums.length){
            List<Integer> list = new ArrayList<>();
            for(int i = 0; i < nums.length; i++){
                list.add(nums[i]);
            }
            ans.add(new ArrayList<>(list));
            return;
        }

        for(int i = idx; i < nums.length; i++){
            swap(i, idx, nums);
            recurr(idx+1, ans, nums);
            swap(i, idx, nums);
        }
    }
}