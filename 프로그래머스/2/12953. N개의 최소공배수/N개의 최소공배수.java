class Solution {
    public int solution(int[] arr) {
        int lcm = arr[0]; // 최소공배수
        int gcd = 1;      // 최대공약수
        int min = 0;
        
        for (int i = 1; i < arr.length; i++) {
            
            min = (lcm < arr[i]) ? lcm : arr[i]; 
            gcd = 1;
            
            for (int j = 2; j <= min; j++) {
                if (lcm % j == 0 && arr[i] % j == 0) {
                    gcd = j;
                }
            }
            lcm = lcm * arr[i] / gcd;
        }
        
        return lcm;
    }
}