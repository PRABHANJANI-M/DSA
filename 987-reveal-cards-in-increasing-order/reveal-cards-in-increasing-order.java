class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        Queue<Integer> q= new LinkedList<>();
        Arrays.sort(deck);
        for(int i=0;i<deck.length;i++)
        {
            q.add(i);
        }
        int n=deck.length;
        int []ans= new int[n];
        for(int i=0;i<n;i++)
        {
            ans[q.peek()]=deck[i];
            q.poll();
            if(!q.isEmpty())
            {
                q.add(q.peek());
                q.poll();
            }

        }
        return ans;
    }
}