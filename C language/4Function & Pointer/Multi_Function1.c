#include<stdio.h>
void England()
{
    printf ("you are in England\n");
    void Japan();
    Japan();
}
void Japan()
{
    printf ("you are in Japan\n");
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