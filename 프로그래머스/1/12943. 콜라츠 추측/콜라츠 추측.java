class Solution {
    public int solution(int num) {
        if (num == 1) {
            return 0;
        }
        
        int cnt = 0;
        Long number = (long)num;
        
        while (number != 1 && cnt < 501) {
            if (number % 2 == 0) {
                number /= 2;
            } else {
                number = number * 3 + 1;
            }
            
            cnt++;
        }
        
        if (cnt > 500) {
            return -1;
        }
        
        return cnt;
    }
}