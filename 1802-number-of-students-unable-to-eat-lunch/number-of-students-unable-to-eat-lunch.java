class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> q = new LinkedList<>();
        for (int i=0;i<students.length;i++) {
            q.add(students[i]);
        }
        int index = 0;
        int rotations = 0;
        while (!q.isEmpty() && rotations < q.size()) {
            if (q.peek() == sandwiches[index]) {
                q.poll();
                index++;
                rotations = 0;

            } else {
                q.add(q.poll());
                rotations++;
            }
        }
        return q.size();
    }
}