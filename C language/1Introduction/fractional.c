#include <stdio.h>
#include <conio.h>
#include <math.h>
int  main()
{
float x,f;
printf ("Enter a value of x :");
scanf ("%f",&x);
int y = x;
f = x - y;
printf ("Fractional part of %f is : %f",x,f);
    return 0;
}