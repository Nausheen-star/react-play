class Solution {
    public int activitySelection(int[] start, int[] finish) {
    
        
        int n = start.length;
        int ans =0;
        
        PriorityQueue<int[]> p = new PriorityQueue<>((a,b) -> Integer.compare(a[0], b[0]));
        
        for(int i=0; i<n; i++){
            
            p.add(new int[] {finish[i], start[i]});
        }
        int time =-1;
        while(!p.isEmpty()){
            int[] act = p.poll();
            if(act[1] > time){
                time = act[0];
                ans++;
            }
        }
        return ans;
    }
}
