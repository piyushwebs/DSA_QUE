class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();
        HashMap<Integer,Integer> hm = new HashMap<>();
        formCombinations(k,n,ans,arr,0,0,hm);
        return ans;
    }
    public void formCombinations(int k, int n, List<List<Integer>> ans, List<Integer> arr, int sum, int j, HashMap<Integer,Integer> hm)
    {
        if(sum == n && arr.size() == k)
        {
            ans.add(new ArrayList<>(arr));
            return;
        }
        if(sum>=n || arr.size()>=k)
        {
            return;
        }
        for(int i=j+1;i<10;i++)
        {
            if(!hm.containsKey(i))
            {
              arr.add(i);
              hm.put(i,i);
              formCombinations(k,n,ans,arr,sum+i,i,hm);
              arr.remove(arr.size()-1);
              hm.remove(i);
            }
        }

    }
}