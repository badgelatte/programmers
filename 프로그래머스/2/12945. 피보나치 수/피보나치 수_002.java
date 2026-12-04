class Solution {
    public int solution(int n) {
        int current = 0;
        int pre = 0;
        int num = 0;
        
        for (int i = 0; i <= n; i++) {
            if (i <= 1) { 
                current += i; 
                pre = 0;
            } else {
                num = current;
                current = (current + pre) % 1234567;
                pre = num;
            }
        }
        
        return current;
    }
}