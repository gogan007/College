#include<stdio.h>
void print(int x)
{
    if (x==0)   return; // base case
    print(x-1); // call
    printf ("%d\n",x);  // work
    
}
int main()
{
int n;
printf ("Enter n :");
scanf ("%d",&n);
print(n);
    return 0;
}