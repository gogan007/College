#include <stdio.h>
int add (int a,int b)
{
    return a + b;
}
int main()
{
int x , y,sum;
printf ("enter a value of x :");
scanf ("%d",&x);
printf ("enter a value of y :");
scanf ("%d",&y);
sum = add(x,y);
printf ("your sum is %d",sum);
    return 0;
}