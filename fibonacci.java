class Main {

    public static int fibo(int n)
    {
        if (n<=1) return 1;
       // else return fibo(n-1)+fibo(n-2);
        int fact1=1;
        int fact2=1;
        for(int i=3;i<=n;i++)
            {   
                int temp=fact1+fact2;
                fact1=fact2;
                fact2=temp;
                
            }
        return fact2;
    }
    public static void main(String[] args) {
        int n= 5;
     System.out.println(fibo(7));
    }
}
