#include <stdio.h>
#include <conio.h>
int  main()
{
int x;
printf ("Enter number :");
scanf ("%d",&x);
if ((x%5==0 || x%3==0) && x%15!=0)
{
    printf ("Given number is divisible by 5 or 3 but not 15");
} 
    else 
    {
      printf ("The number is not valid");  
    }

return 0;
}