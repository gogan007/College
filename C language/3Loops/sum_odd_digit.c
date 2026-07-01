#include <stdio.h>
int main()
{
int n;
printf ("Enter number :");
scanf ("%d",&n);
int sum = 0,last = 0;
while (n!=0)
{
    last = n % 10;
    if (last % 2 == 0)
    sum = sum + last;
    n = n / 10;
    
}
    printf ("You entered all digits sum = %d\n",sum);
    return 0;
}