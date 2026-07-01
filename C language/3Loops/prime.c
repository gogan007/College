 #include <stdio.h>
int main()
{
    int n;
    printf("Enter number :");
    scanf ("%d",&n);
    int a = 0;
for (int i=2;i<=n-1;i++)
{
    if (n%i==0)
    {
        a = 1;
        break;
    }
}
if (n == 1)
    printf ("Given number is neither prime nor composite");
else if (a == 0)
    printf ("Given number is prime number");
else
    printf ("Given number is Composite number");
return 0;
}
