class Solution {
    public long maxScore(int[][] events, int[][] transitionCost, int[] decay) {
        int n = events.length;
        long negInf = Long.MIN_VALUE/4;

        long[][] prevdp = new long[3][n+1];
        for(int s = 0; s<3; s++){
            Arrays.fill(prevdp[s], negInf);
            prevdp[s][1]= events[0][s];
            
        }

        for(int i = 1; i<n; i++){
            long[][]currdp = new long[3][n+1];
            for(int s = 0; s<3; s++){
                Arrays.fill(currdp[s], negInf);
            }

            int maxStreak= i;
            for(int prev = 0; prev<3; prev++){
                for(int streak = 1; streak <= maxStreak; streak++){
                    long base = prevdp[prev][streak];
                    if(base<= negInf/2){
                        continue;
                    }

                    for(int cur = 0; cur<3; cur++){
                        if(cur==prev){
                            long penalty = (long) decay[cur]*streak;
                            long candidate= base+events[i][cur]-penalty;
                            if(candidate>currdp[cur][streak+1]){
                                currdp[cur][streak+1]=candidate;
                            }
                        }
                        else{
                            long penalty= transitionCost[prev][cur];
                            long candidate= base+events[i][cur]-penalty;
                            if(candidate>currdp[cur][1]){
                                currdp[cur][1]= candidate;
                            }
                        }
                    }
                }
            }
            prevdp = currdp;
        }
        long ans = negInf;
        for(int s = 0; s<3; s++){
            for(int streak = 1; streak<=n; streak++){
                if(prevdp[s][streak]>ans){
                    ans= prevdp[s][streak];
                }
            }
        }
        return ans;
    }
}
