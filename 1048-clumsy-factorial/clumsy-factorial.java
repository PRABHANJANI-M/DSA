
class Solution {
    public int clumsy(int n) {

        Stack<Integer> stack = new Stack<>();

        stack.push(n);

        int num = n - 1;
        int op = 0;

        while(num > 0) {

            if(op % 4 == 0) {
                int first = stack.pop();
                stack.push(first * num);
            }
            else if(op % 4 == 1) {
                int first = stack.pop();
                stack.push(first / num);
            }
            else if(op % 4 == 2) {
                stack.push(num);
            }
            else {
                stack.push(-num);
            }

            num--;
            op++;
        }

        int ans = 0;

        while(!stack.isEmpty()) {
            ans += stack.pop();
        }

        return ans;
    }
}
