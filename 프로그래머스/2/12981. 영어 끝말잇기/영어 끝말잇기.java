import java.util.Set;
import java.util.HashSet;

class Solution {
    public int[] solution(int n, String[] words) {
        int[] answer = new int[2];
        String lastStr = "";
        String firStr = "";
        
        Set<String> set = new HashSet<>();
        set.add(words[0]);
        

        for (int i = 1; i < words.length; i++) {
            lastStr = words[i - 1].substring(words[i - 1].length() - 1);
            firStr = words[i].substring(0, 1);
            
            if (set.contains(words[i]) || !lastStr.equals(firStr)) {
                if ((i + 1) % n == 0) {
                    answer[0] = n;
                    answer[1] = (i + 1) / n;
                } else {
                    answer[0] = (i + 1) % n;
                    answer[1] = (i + 1) / n + 1;
                }
                return answer;
            }
            set.add(words[i]);
        }
        answer[0] = 0;
        answer[1] = 0;
        
        return answer;
    }
}