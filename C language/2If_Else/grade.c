#include <stdio.h>
#include <conio.h>
int  main()
{
int m;
printf ("Enter your marks :");
scanf ("%d",&m);
if (m>=90)
    printf ("A grade");
else if (m>=80)
    printf ("B grade");
else if (m>=60)
    printf ("C grade");
else if (m>=33)
    printf ("D grade");
else
    printf ("Fail");
    return 0;
}