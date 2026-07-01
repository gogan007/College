#include<stdio.h>
int sum(int x)
{
    if (x==1) return 1;
    int s = x + sum(x-1);
    return s;
}
int main()
{
int n;
printf ("Enter n :");
scanf ("%d",&n);
printf ("sum of 1 to %d is = %d",n,sum(n));
return 0;
}