#include<stdio.h>
#include<math.h>
int main()
{
    float x,y;
    printf ("Enter x : ");
    scanf ("%f",&x);
    printf ("Enter y : ");
    scanf ("%f",&y);

    float root = sqrt(x);
    printf ("root is : %f\n",root);

    float c = cbrt(y);
    printf ("cbroot is : %f\n",c);

    float p = pow(x,y);
    printf ("%f raised to the power %f is %f ",x,y,p);
    return 0;
}