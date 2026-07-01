#include <stdio.h>
int main()
{
int x = 7;
int* z = &x;
printf ("%d\n",x);
*z = 777777;        // update without using x
printf ("%d\n",x); // dereference oprater
    return 0;
}