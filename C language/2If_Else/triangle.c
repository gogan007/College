#include<stdio.h>
int main()
{
    int a,b,c;
    printf("enter 1st side of triangle :");
    scanf("%d",&a);
    printf("enter 2nd side of triangle :");
    scanf("%d",&b);
    printf("enter 3rd side of triangle :");
    scanf("%d",&c);
    if (a+b>c && a+c>b && b+c>a)
    {
        printf ("Valid Triangle");
    }
    else 
    {
        printf ("Invalid Triangle");
    }
    return 0;
}