class Solution {
    public int calculate(String s) {
        s = "("+s+")";

        Stack<String> st = new Stack<>();
        int i = 0;
        int ans = 0;
        while(i<s.length())
        {
            String ch = String.valueOf(s.charAt(i));
            String str = new String(ch);
            if(ch.equals(")"))
            {
               List<String> arr = new ArrayList<>();
               while(!st.isEmpty() && !st.peek().equals("("))
               {
                boolean flag = true;
                StringBuilder sb = new StringBuilder("");
                while(!st.peek().equals("(") && !st.peek().equals("-") && !st.peek().equals("+"))
                {
                 
                  sb.insert(0,st.peek());
                  
                  if(!st.peek().equals("("))
                  {
                    st.pop();
                  }
                  flag = false;
                }
                if(flag)
                {
                    arr.add(String.valueOf(st.peek()));
                    st.pop();
                }
                else
                {
                   arr.add(sb.toString());
                }
               }
               st.pop();
               long val = 0;
               int j = arr.size()-1;
               while(j>=0)
               {
                    String val1 = arr.get(j);
                    j = j - 1;
                    if(!val1.equals("-") && !val1.equals("+"))
                    {
                        val = (val*10) +  Long.parseLong(val1);
                    }
                    else if(val1.equals("+"))
                    {
                        String val2 = arr.get(j);
                        val = val + Long.parseLong(val2);
                        j=j-1;
                    }
                    else
                    {
                      String val2 = arr.get(j);
                      val = val - Long.parseLong(val2);
                      j=j-1;
                    } 
               }
               ans = (int)val;
               st.push(String.valueOf(val));
            }
            else
            {
                if(!ch.equals(" "))
                {
                     st.push(ch);
                }
            }
            i++;
        }
        return ans;
    }
}