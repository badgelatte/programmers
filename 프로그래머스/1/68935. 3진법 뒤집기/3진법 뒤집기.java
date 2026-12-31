import java.lang.Math;

class Solution {
    public int solution(int n) {
        String base3Str = "";
        int answer = 0;
        
        while (n != 0) {
            base3Str += String.valueOf(n % 3);
            n /= 3;
        }
        
        long base3L = Long.parseLong(base3Str);
        
        for (int i = 0; base3L != 0; i++) {
            answer += base3L % 10 * Math.pow(3, i);
            base3L /= 10;
        }
        return answer;
    }
}