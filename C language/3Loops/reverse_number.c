#include <stdio.h>
int main()
{
int n;
printf ("Enter number :");
scanf ("%d",&n);
int last = 0,r = 0;
while (n!=0)
{
    last = n % 10;
    r = r * 10;
    r = r + last;
    n = n / 10;
    
}
    printf ("Your Reverse number is = %d\n",r);
    return 0;
}