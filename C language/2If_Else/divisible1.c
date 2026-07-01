#include <stdio.h>
#include <conio.h>
int  main()
{
int x;
printf ("Enter number :");
scanf ("%d",&x);
if (x % 3 == 0 || x % 5 ==0) {
    printf ("Given number is divisible by 3 or 5");
}
else {
    printf ("Given number is not divisible by 3 or 5");
}
    return 0;
}