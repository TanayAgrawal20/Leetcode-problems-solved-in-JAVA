class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int m = triangle.size();
        Integer dp[][] = new Integer[m][m];
        return f(0, 0, triangle, dp);
    }

    private int f(int i, int j, List<List<Integer>> triangle, Integer[][]dp){
        int n = triangle.size();
        if(i == n-1) return triangle.get(i).get(j);

        if(dp[i][j] != null)  return dp[i][j];

        int down = f(i+1, j, triangle, dp) + triangle.get(i).get(j);
        int diagonal = f(i+1, j+1, triangle, dp) + triangle.get(i).get(j);

        return dp[i][j] = Math.min(down, diagonal);
    }
}