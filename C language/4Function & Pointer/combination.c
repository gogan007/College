#include <stdio.h>
int fact(int x)
{
    int fact = 1;
    for(int i=1;i<=x;i++)
    fact = fact * i;
    return fact;
}
 int ncr(int n, int r)
{
    return fact(n)/(fact(r)*fact(n-r));
}
int main()
{
int n,r;
printf ("Enter value of n : ");
scanf ("%d",&n);
printf ("Enter value of r : ");
scanf ("%d",&r);
int ans = ncr(n,r);
printf ("combination of %dC%d is %d",n,r,ans);
    return 0;
}