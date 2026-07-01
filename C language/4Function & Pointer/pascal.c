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
for(int i=0;i<n;i++)
{
    for (int j=0;j<=i;j++)
    {
        int x = ncr(i,j);
        printf ("%d  ",x);
    }
    printf ("\n");
}
    return 0;
}