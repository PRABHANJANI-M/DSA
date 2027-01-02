class Solution {
    public List<Integer> survivedRobotsHealths(int[] positions, int[] healths, String directions) {
        int n = positions.length;
        Integer[] arr = new Integer[n];

        for (int i = 0; i < n; i++) {
            arr[i] = i;
        }
        Arrays.sort(arr, (a, b) -> positions[a] - positions[b]);
        Stack<Integer> st = new Stack<>();
        for (int i : arr) {

            if (directions.charAt(i) == 'R') {
                st.push(i);
            }
            else {

                while (!st.isEmpty() && healths[i] > 0) {

                    int top = st.pop();

                    if (healths[top] > healths[i]) {
                        healths[top]--;
                        healths[i] = 0;
                        st.push(top);
                    }

                    else if (healths[top] < healths[i]) {
                        healths[i]--;
                        healths[top] = 0;
                    }

                    else {
                        healths[i] = 0;
                        healths[top] = 0;
                    }
                }
            }
        }
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (healths[i] > 0) {
                ans.add(healths[i]);
            }
        }

        return ans;
    }
}
