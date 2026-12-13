class Solution {
    public int videoStitching(int[][] clips, int time) {
        Arrays.sort(clips,(a,b) -> Integer.compare(a[0],b[0]));
        int currentEnd = 0 ; int clipsCount = 0; int n = clips.length;int i = 0;
        while(currentEnd < time){
            int farthest = currentEnd;
            while(i < n && clips[i][0] <= currentEnd ){
                farthest = Math.max(farthest,clips[i][1]);
                i++;
            }
            if(farthest == currentEnd){
                return -1 ;
            }
            currentEnd = farthest;
            clipsCount++;
        }
        return clipsCount;
    }
}