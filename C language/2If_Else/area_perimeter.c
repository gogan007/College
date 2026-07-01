#include <stdio.h>
#include <conio.h>
int  main()
{
int l,b,a,p;
printf ("Enter length of rectangle :");
scanf ("%d",&l);
printf ("Enter Breath of rectangle :");
scanf ("%d",&b);
a = l*b;
p = 2 * (l+b);
printf ("Area of recyangle is : %d\nPerimeter of rectangle is : %d\n",a,p);
if (p<a)
{
    printf ("Area is greater than Perimeter\n ");
}
if (p>a)
{
    printf ("Perimeter is greater than area\n ");
}
if (a==p)
 {
    printf ("Area is equal to Perimeter ");
}
    return 0;
}