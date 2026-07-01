 #include <stdio.h>
int main()
{
int n;
printf ("Enter number :");
scanf ("%d",&n);
int last = 0,r = 0;
int sum,N = n;
while (n!=0)
{
    last = n % 10;
    r = r * 10;
    r = r + last;
    n = n / 10;
    
}
sum = N + r;
    printf ("sum of Entered and reverse number is\n%d + %d = %d",N,r,sum);
    return 0;
}