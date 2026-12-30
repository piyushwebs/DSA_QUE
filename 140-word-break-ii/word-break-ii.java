class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        HashMap<String,Integer> hm = new HashMap<>();
        for(int i=0 ;i<wordDict.size(); i++)
        {
            hm.put(wordDict.get(i),1);
        }
        List<String> arr = new ArrayList<>();
        StringBuilder sb = new StringBuilder(s);
        formWordBreak(sb, 0, hm,arr);
        return arr;
    }
    public void formWordBreak(StringBuilder s, int i, HashMap<String,Integer> hm, List<String> arr)
    {
        if(i >= s.length())
        {
            arr.add(s.substring(0,s.length()-1).toString());
            return;
        }
        for(int j=i+1;j<=s.length();j++)
        {
            if(hm.containsKey(s.substring(i,j)))
            {
               s.insert(j," ");
               formWordBreak(s,j+1,hm,arr);
               s.delete(j,j+1);
            }
        }
    }
}