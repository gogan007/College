#include<stdio.h>
int fact(int x)
{
    if (x<0)
    {
        printf("Invalid\n");
        return -1;
    }
    if (x==0 || x==1) return 1;
    return x * fact(x-1);
    
}
int main()
{
int n;
printf ("Enter n :");
scanf ("%d",&n);
printf ("Factorial of %d is = %d",n,fact(n));
return 0;
}