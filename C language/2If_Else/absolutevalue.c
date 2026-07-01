#include <stdio.h>
#include <conio.h>
int  main()
{
int x;
printf ("Enter number :");
scanf ("%d",&x);
if (x<0)
{
    x = x * (-1);
}
 printf ("your absolute value of given number is : %d",x);

    return 0;
}