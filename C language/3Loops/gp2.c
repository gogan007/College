 #include <stdio.h>
int main()
{
    int n;
    printf("how many tern you want :");
    scanf ("%d",&n);
    float a = 100;
for (int i=1;i<=n;i++)
{
    printf ("%f\n",a);
    a /= 2;
}
return 0;
}
