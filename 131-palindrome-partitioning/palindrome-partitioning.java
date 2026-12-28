class Solution {
    public List<List<String>> partition(String s) {
      List<List<String>> arr = new ArrayList<>();
      List<String> curr = new ArrayList<>();
         formPartition(s, 0, curr,arr);
      
      return arr;
    }
    public void formPartition(String s,int i,List<String> curr,List<List<String>> arr)
    {
        if(i==s.length())
        {
            arr.add(new ArrayList<>(curr));
            return;
        }
        for(int j=i+1;j<=s.length();j++)
        {
            if(checkPali(s.substring(i,j)))
            {
                curr.add(s.substring(i,j));
                formPartition(s,j,curr,arr);
                curr.remove(curr.size()-1);
            }
        }
         
    }
    public boolean checkPali(String s)
    {
        int i=0;
        int j=s.length()-1;
        while(i<j)
        {
            if(s.charAt(i)!=s.charAt(j))
            {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}