#include <stdio.h>
#include <conio.h>
#include <math.h>
int  main()
{
int a,b,q,r;
printf ("Enter a value of a :");
scanf ("%d",&a);
printf ("Enter a value of b :");
scanf ("%d",&b);
 q = a/b;
 r = a - (b * q);
//  r = a % b;
printf (" your remainder when %d is divided by %d is : %d",a,b,r);
    return 0;
    // divisor * quotient + Remainder = dividend
}