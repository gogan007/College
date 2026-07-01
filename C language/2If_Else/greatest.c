#include<stdio.h>
int main()
{
    int a,b,c;
    printf("enter the value a:");
    scanf("%d",&a);
    printf("enter the value b:");
    scanf("%d",&b);
    printf("enter the value c:");
    scanf("%d",&c);
    if(a>b)
    {
        if(a>c)
        {
            printf("gretest number is a.");
        }
        else{
            printf("gretest number is c.");
        }
    }
    else{
        if(b>c){
            printf("gretest number is b");
        }
        else{
            printf("gretest number is c");
        }
    }
    return 0;
}