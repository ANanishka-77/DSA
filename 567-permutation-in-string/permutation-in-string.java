class Solution {

    static boolean compareFreq(int freq1[],int freq2[])
   {
    for(int i=0;i<26;i++)
    {
        if(freq1[i]!=freq2[i])
        {
            return false;
        }
    }
    return true;
   }

    public boolean checkInclusion(String s1, String s2) {

   
        if(s1.length()>s2.length())
        {
            return false;
        }

        int freq1[]=new int[26];
        for(int i=0;i<s1.length();i++)
        {
            char ch=s1.charAt(i);
            int index=ch-'a';
            freq1[index]++;
        }

        int i=0;
        int windowLength=s1.length();
        int freq2[]=new int[26];
        for(i=0;i<windowLength;i++)
        {
            char ch=s2.charAt(i);
            int index=ch-'a';
            freq2[index]++;
        }
    
     if(compareFreq(freq1,freq2)==true)
     {
        return true;
     }
     else{
        while(i<s2.length())
        {
            char newIndexChar=s2.charAt(i);
            int newIndex=newIndexChar-'a';
            freq2[newIndex]++;


            int oldIndex=i-windowLength;
            char oldIndexchar=s2.charAt(oldIndex);
            int indexOfOldChar=oldIndexchar-'a';
            freq2[indexOfOldChar]--;


            if(compareFreq(freq1,freq2)==true)
            {
                return true;
            }
            i++;
        }
     }

return false;

    }
}