#include <stdio.h>
int a = 7;
void change()
{
    a = 77;
}

int main()
{
 printf ("%d\n",a);
 a = 18;
printf ("%d\n",a);
change();
 printf ("%d\n",a);

return 0;
}