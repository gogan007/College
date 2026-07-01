#include <stdio.h>
#include <conio.h>
int  main()
{
int x;
printf ("Enter number :");
scanf ("%d",&x);
if (x % 5 == 0)
{
    if (x % 3 == 0)
    {
        printf ("Given number is divisible by 5 and 3");
    }
    else 
    {
      printf ("Given number is not divisible by 5 and 3");  
    }
}

else 
{
    printf ("Given number is not divisible by 5 and 3");

}   
 return 0;
}