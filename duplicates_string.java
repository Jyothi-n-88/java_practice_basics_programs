class duplicates_string
{
    public static void removeDuplicates(String str,int inx,StringBuilder newStr, boolean map[])
    {
          if(inx==str.length())
          {
            System.out.println(newStr);
            return;
          }
          char currChar=str.charAt(inx);
          if(map[currChar-'a']==true)
          {
            removeDuplicates(str,inx+1,newStr,map);
          }
          else
          {
            map[currChar-'a']=true;
            newStr.append(currChar);
            removeDuplicates(str,inx+1,newStr,map);
          }
    }
    public static void main(String[] args)
    {
        String str="appnnacollege";
        boolean map[]=new boolean[26];
        removeDuplicates(str,0,new StringBuilder(""),map);
    }
}