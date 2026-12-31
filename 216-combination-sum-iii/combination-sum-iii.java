class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();
        formCombinations(k,n,ans,arr,0,0);
        return ans;
    }
    public void formCombinations(int k, int n, List<List<Integer>> ans, List<Integer> arr, int sum, int j)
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
            if(!arr.contains(i))
            {
              arr.add(i);
              formCombinations(k,n,ans,arr,sum+i,i);
              arr.remove(arr.size()-1);
            }
        }

    }
}