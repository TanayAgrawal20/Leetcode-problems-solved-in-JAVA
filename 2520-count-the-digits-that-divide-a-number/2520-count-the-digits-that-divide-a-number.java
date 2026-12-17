class Solution {
    public int countDigits(int num) {
        int count = 0;
        int last = 0;
        int temp = num;

        while(num > 0){
            last = num % 10;
            int remain = num / 10;
            num = remain;

            if(temp % last == 0 && last != 0){
                count++;
            }
        }


        return count;
    }
}