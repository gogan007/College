#include <stdio.h>

void greet()
{
    printf ("Good Morning\n");
    printf ("Good Afternoon\n");
    printf ("Good Evening\n");
    printf ("Good Night\n");
    return;
}
int main ()
{
    printf ("Hello\n\n");
    greet();
    printf ("How are you ?\n\n");
    greet();

    return 0;
}