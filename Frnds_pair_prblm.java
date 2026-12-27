class Frnds_pair_prblm
{
    public static int frndsPair(int n)
    {
        if(n==0 || n==1 || n==2)
        {
            return n;
        }
        
        return frndsPair(n-1)+frndsPair(n-2)*(n-1);
    }
    public static void main(String[] args)
    {
        System.out.println(frndsPair(3));
    }
}