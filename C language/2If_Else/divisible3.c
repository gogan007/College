#include <stdio.h>
#include <conio.h>
int  main()
{
int x;
printf ("Enter number :");
scanf ("%d",&x);
if (x % 5 == 0 || x % 3 == 0)
{
    if (x % 15 != 0)
    {
        printf ("Given number is divisible by 5 or 3 but not 15");
    }
    else 
    {
      printf ("Given number is divisible by 5 or 3 or 15");  
    }
}

else 
{
    printf ("Given number is not divisible by 5 or 3");

}   
 return 0;
}