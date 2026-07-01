#include<stdio.h>
void print(int x)
{
    if (x==0)   return; // base case
    printf ("%d\n",x);  // work
    print(x-1); // call
}
int main()
{
int n;
printf ("Enter n :");
scanf ("%d",&n);
print(n);
    return 0;
}