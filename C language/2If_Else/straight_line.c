#include <stdio.h>
#include <conio.h>
#include <math.h>
int  main()
{
float x1,x2,y1,y2,z1,z2;
printf ("Enter point  x1 of line : ");
scanf ("%f",&x1);
printf ("Enter point of x2 line :");
scanf ("%f",&x2);
printf ("Enter point of y1 line :");
scanf ("%f",&y1);
printf ("Enter point of y2 line :");
scanf ("%f",&y2);
printf ("Enter point of z1 line :");
scanf ("%f",&z1);
printf ("Enter point of z2 line :");
scanf ("%f",&z2);
 float m1,m2,m3;
    m1 = (y2-y1)/(x2-x1);
    m2 = (z2-z1)/(y2-y1);
    m3 = (x2-x1) / (z2-z1);
    printf ("m1 = %f\n",m1);
     printf ("m2 = %f\n",m2);
      printf ("m3 = %f\n",m3);
    if (m1==m2==m3)
    printf ("It is a Straight line");
    else if (m1/m2==0 || m2/m3==0 || m3/m1==0)
    printf ("undefined ");
    else
    printf("it is not straight line"); 
    return 0;
}