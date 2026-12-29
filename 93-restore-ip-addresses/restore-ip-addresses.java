class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> ans = new ArrayList<>();
        formValidIP(s,0,ans);
        return ans;
    }
    public void formValidIP(String s, int i, List<String> ans)
    {
        if(i>=s.length())
        {
            s = s.substring(0,s.length()-1);
            String[] arr = s.split("\\.");
            if(arr.length==4)
            {
              ans.add(s);
            }
            return;
        }
        for(int j=i+1;j<=s.length();j++)
        {
            if(validNum(s.substring(i,j)))
            {
              s = s.substring(0,j)+"."+s.substring(j);
              formValidIP(s,j+1,ans);
              s = s.substring(0,j)+s.substring(j+1);
            }
        }
    }
    public boolean validNum(String s)
    {
        if(s.length()!=1 && s.charAt(0) == '0' || s.length()>=4)
        {
            return false;
        }
        long val = Long.parseLong(s);
        if(val>=0 && val<=255)
        {
            return true;
        }
        return false;
    }
}