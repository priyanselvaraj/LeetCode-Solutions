class Solution {
    public int findTheWinner(int n, int k) {
        Queue<Integer> q=new ArrayDeque<>();
        for(int i=1;i<=n;i++){
            q.offer(i);
        }
        int c=0;
        while(q.size()!=1){
            while(c!=k-1){
                q.offer(q.poll());
                c++;
            }
            q.poll();
            c=0;
        }
        return q.peek();
    }
}