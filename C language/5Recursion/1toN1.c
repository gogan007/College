#include<stdio.h>
void print(int x,int y)
{
    if (x>y)   return; // base case
    printf ("%d\n",x);  // work
    print(x+1,y); // call
    return;
}
int main()
{
int n;
printf ("Enter n :");
scanf ("%d",&n);
print(1,n);
    return 0;
}