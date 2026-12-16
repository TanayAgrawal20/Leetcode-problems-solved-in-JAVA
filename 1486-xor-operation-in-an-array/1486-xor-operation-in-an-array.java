class Solution {
    public int xorOperation(int n, int start) {
        int num[] = new int[n];

        for(int i = 0; i < n; i++){
            num[i] = start + 2 * i;
        }

        int result = 0;

        for(int i = 0; i < n; i++){
            result ^= num[i];
        }

        return result;
    }
}