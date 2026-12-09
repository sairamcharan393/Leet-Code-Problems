class Solution {
    public int findMirrorException(int[] nums)
    {
          for(int num : nums)
            {
                int rev=0;
                int temp=num;
                while(temp>0)
                {
                    rev=rev*10+temp%10;
                    temp/=10;
                }
                boolean found=false;
                for(int x:nums)
                    {
                        if(x==rev)
                        {
                            found=true;
                            break;
                        }
                    }
                if(!found)
                {
                    return num;
                }
            }
         return -1;
    }
