class Solution {
    public int numDistinct(String s, String t) {
        int ans = 0;
        int[][] dp = new int[s.length()][t.length()];
        for(int i=0;i<dp.length;i++)
        {
            Arrays.fill(dp[i],-1);
        }
        return calculateDistinctSubSeq(s,t,0,0,dp);
    }

    public int calculateDistinctSubSeq(String s,String t,int c,int i,int[][] dp)
    { 
        
        if(c==t.length())
        {
            return 1;
        }

        if(i==s.length())
        {
            return 0;
        }

        if(dp[i][c]!=-1)
        {
            return dp[i][c];
        }

        int skip = calculateDistinctSubSeq(s,t,c,i+1,dp);

        int take = 0;

        if(s.charAt(i) == t.charAt(c))
        {
           take = calculateDistinctSubSeq(s,t,c+1,i+1,dp); 
        }

        dp[i][c] = skip+take;
        return dp[i][c];
    }
}