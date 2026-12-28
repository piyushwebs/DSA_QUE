class Solution {
    public int minDistance(String word1, String word2) {
        int[][] dp = new int[word1.length()][word2.length()];
        for(int[] arr : dp)
        {
            Arrays.fill(arr,-1);
        }
        return performOperation(word1,word2,0,0,dp);
    }
    public int performOperation(String s1, String s2, int i, int j,int[][] dp)
    {
        

        if(i==s1.length() && j==s2.length())
        {
            return 0;
        }
        if(i==s1.length())
        {
            return s2.length()-j;
        }
        if(j == s2.length())
        {
            return s1.length()-i;
        }

        if(dp[i][j]!=-1)
        {
            return dp[i][j];
        }
        
        int insert = 0;
        int replace = 0;
        int delete = 0;

      if(s1.charAt(i) == s2.charAt(j))
      {
        dp[i][j] = performOperation(s1,s2,i+1,j+1,dp);
        return dp[i][j];
      }
      else
      {
        // 1. Insert
         insert = performOperation(s1,s2,i,j+1,dp)+1;
        // 2. Replace
         replace = performOperation(s1,s2,i+1,j+1,dp)+1;
        // 3. Delete
         delete = performOperation(s1,s2,i+1,j,dp)+1; 
         dp[i][j]= Math.min(Math.min(insert,replace),delete);
         return dp[i][j];
      }
     
    }
}