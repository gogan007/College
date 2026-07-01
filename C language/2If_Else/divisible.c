#include <stdio.h>
#include <conio.h>
int  main()
{
int x;
printf ("Enter number :");
scanf ("%d",&x);
if (x % 3 == 0 && x % 5 ==0)
// if (x % 15 == 0)
{
    printf ("Given number is divisible by 3 and 5");
}
else 
{
    printf ("Given number is not divisible by 3 and 5");
}
    return 0;
}