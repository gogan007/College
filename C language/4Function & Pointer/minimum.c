#include<stdio.h>
int min (int x,int y)
{
    if (x<y)
    return x;
    else 
    return y;
}
int main()
{
int a,b;
printf ("Enter 1st number : ");
scanf ("%d",&a);
printf ("Enter 2nd number : ");
scanf ("%d",&b);
int m = min (a,b);
printf ("minimun number is %d",m);
    return 0;
}