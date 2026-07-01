#include <stdio.h>
int main()
{
int x = 7;
printf ("%p\n",&x);
x = 777777;
printf ("%p\n",&x); // dereference oprater
    return 0;
}