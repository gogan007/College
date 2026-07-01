#include <stdio.h>
int main()
{
    int a;
    printf("Enter base :");
    scanf ("%d",&a);
    int b;
    printf("Enter power :");
    scanf ("%d",&b);
    int pow = 1;
for (int i=1;i<=b;i++)
{
pow = pow * a;
printf ("Power (%d,%d) = %d\n",a,i,pow);
}

return 0;
}

