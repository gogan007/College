#include <stdio.h>
int main()
{
int x = 7;
int* z = &x;
printf ("%d\n",x);
printf ("%p\n",&x);
printf ("%p\n",z);
printf ("%d\n",*z); // dereference oprater
    return 0;
}