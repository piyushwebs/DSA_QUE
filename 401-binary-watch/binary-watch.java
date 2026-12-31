class Solution {
    public List<String> readBinaryWatch(int turnedOn) {
        List<String> ans = new ArrayList<>();
        if(turnedOn>=9)
        {
            return ans;
        }
        String[] hrs = new String[12];
        String[] min = new String[60];
        int[] arr = {1,2,4,8,1,2,4,8,16,32};

        for(int i=0;i<12;i++)
        {
            hrs[i] = String.valueOf(i);
        }

        for(int i=0;i<60;i++)
        {
            if(i<10)
            {
                min[i] = "0"+String.valueOf(i);
            }
            else
            {
                min[i] = String.valueOf(i);
            }
        }

       
            formTime(turnedOn,hrs,min,arr, 0, 0, -1 , ans);

        return ans;
    }

    public void formTime(int turnedOn, String[] hrs, String[] min, int[] arr, int sumHrs, int sumMin, int i, List<String> ans )
    {
        if(sumHrs>11 || sumMin>59)
            {
                return;
            }
        if(turnedOn == 0)
        {
            
            String hrsC = hrs[sumHrs];
            String minC = min[sumMin];
            String time = hrsC+":"+minC;
            ans.add(time);
            return;
        }
        if(i==arr.length)
        {
            return;
        }
       
        for(int j=i+1;j<arr.length;j++)
        {
             if(j<4)
        {
            sumHrs += arr[j];
        }
        else
        {
            sumMin += arr[j];
        }
           formTime(turnedOn-1,hrs,min,arr,sumHrs,sumMin,j,ans);
            if(j<4)
        {
            sumHrs -= arr[j];
        }
        else
        {
            sumMin -= arr[j];
        }
        }
       

    }



}