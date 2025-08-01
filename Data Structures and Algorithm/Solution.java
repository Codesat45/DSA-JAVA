import java.util.*;

class Solution {
    
    public int maxMeetings(int n, int start[], int end[]) {
        
        Pair[] meeting = new Pair[n];
        
        for(int i = 0; i < n; i++) {
            meeting[i] = new Pair(start[i], end[i]);
        }
        
        Arrays.sort(meeting, Comparator.comparingInt(a -> a.end));
        
        int x = meeting[0].end;
        int count = 1;
        
        for(int i = 1; i < n; i++) {
            if(meeting[i].start >= x) {
                x = meeting[i].end;
                count++;
            }
        }
        
        return count;
    }
    
    class Pair {
        int start, end;
        
        Pair(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }
}
