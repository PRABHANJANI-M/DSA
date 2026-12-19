
class Solution {
    public int minLength(String s) {
        Stack<Character> stack = new Stack<>();
        char[] s1 = s.toCharArray();
        int n = s.length();

        for (int i = 0; i < n; i++) {

            if (!stack.isEmpty() &&((s1[i] == 'B' && stack.peek() == 'A') ||(s1[i] == 'D' && stack.peek() == 'C'))) {

                stack.pop();
            }
            else {
                stack.push(s1[i]);
            }
        }

        return stack.size();
    }
}
