#include <stdio.h>
#include <conio.h>
#include <math.h>
int  main()
{
float r,h,v;
printf ("Enter Radius of cylinder : ");
scanf ("%f",&r);
printf ("Enter Height of cylinder : ");
scanf ("%f",&h);
v = 3.142857*r*r*h;
printf ("volume of cylinder for Radius %f and height %f is :%f",r,h,v);
    return 0;
}