#include<stdio.h>
int fibo(int x)
{
    if (x==1 || x==2)
    return 1;
    int y = fibo(x-1) + fibo(x-2);
    return y;
}
int main()
{
int n;
printf ("Enter n :");
scanf ("%d",&n);
printf ("%dth term of fibonacci is %d",n,fibo(n));
return 0;
}