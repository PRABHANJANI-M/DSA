class Solution {
    public String removeDuplicateLetters(String s) {
        Stack<Character> st = new Stack<>();
        int[] freq = new int[26];
        boolean[] visited = new boolean[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int index = ch - 'a';

            freq[index]--;
            if (visited[index]) {
                continue;
            }
            while (!st.isEmpty() &&
                   st.peek() > ch &&
                   freq[st.peek() - 'a'] > 0) {
                char removed = st.pop();
                visited[removed - 'a'] = false;
            }
            st.push(ch);
            visited[index] = true;
        }
        StringBuilder ans = new StringBuilder();
        for (char c : st) {
            ans.append(c);
        }
        return ans.toString();
    }
}