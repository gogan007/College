#include<stdio.h>
void Japan()
{
    printf ("you are in Japan\n");
}
void England()
{
    printf ("you are in England\n");
    Japan();
}

void India()
{
    printf ("you are in India\n");
    England();
}

int main()
{
printf ("you are in main\n");
India();
    return 0;
}