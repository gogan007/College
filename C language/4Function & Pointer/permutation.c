#include <stdio.h>
// int fact(int x)
// {
//     int fact = 1;
//     for(int i=1;i<=x;i++)
//     fact = fact * i;
//     return fact;
// }
 int npr(int n, int r)
{
    int ans = 1;
    for (int i=n;i>n-r;i--)
    ans = ans * i;
    return ans;
}
int main()
{
int n,r;
printf ("Enter value of n : ");
scanf ("%d",&n);
printf ("Enter value of r : ");
scanf ("%d",&r);
int ans = npr(n,r);
printf ("permutation of %dP%d is %d",n,r,ans);
    return 0;
}