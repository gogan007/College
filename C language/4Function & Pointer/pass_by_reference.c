#include<stdio.h>

void change (int* x, int* y)
{
int temp;
temp = *x;
*x = *y;
*y = temp;
return;
}
int main()
{
int a,b;
printf ("Enter a : ");
scanf ("%d",&a);
printf ("Enter b : ");
scanf ("%d",&b);
printf ("Before swapping a = %d and b = %d\n",a,b);
change(&a,&b);
printf ("After swapping a = %d and b = %d",a,b);
    return 0;
}