import java.util.Stack;

class Solution {
    public int[] solution(int[] numbers) {
        int num = 0;
        Stack<Integer> stack = new Stack();

        for (int i = numbers.length - 1; i >= 0; i--) {
            while (!stack.isEmpty() && numbers[i] >= stack.peek()) {
                stack.pop();
            }
            
            if (stack.isEmpty()) {
                stack.push(numbers[i]);
                numbers[i] = -1;
            } else {
                num = numbers[i];
                numbers[i] = stack.peek();
                stack.push(num);
            }
        }

        return numbers;
    }
}