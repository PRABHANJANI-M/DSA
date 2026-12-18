
class Solution {
    public int calculate(String s) {

        if(s == null || s.length() == 0) {
            return 0;
        }

        char[] s1 = s.toCharArray();

        int curr = 0;
        char op = '+';

        Stack<Integer> stack = new Stack<>();

        for(int i = 0; i < s.length(); i++) {

            if(Character.isDigit(s1[i])) {
                curr = curr * 10 + s1[i] - '0';
            }

            if((!Character.isDigit(s1[i]) && s1[i] != ' ') || i == s.length()-1) {

                if(op == '+') {
                    stack.push(curr);
                }
                else if(op == '-') {
                    stack.push(-curr);
                }
                else if(op == '*') {
                    stack.push(stack.pop() * curr);
                }
                else if(op == '/') {
                    stack.push(stack.pop() / curr);
                }

                op = s1[i];
                curr = 0;
            }
        }

        int sum = 0;

        while(!stack.isEmpty()) {
            sum += stack.pop();
        }

        return sum;
    }
}
