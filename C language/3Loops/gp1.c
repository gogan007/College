 #include <stdio.h>
int main()
{
    int n;
    printf("how many tern you want :");
    scanf ("%d",&n);
    int a = 3;
for (int i=1;i<=n;i++)
{
    printf ("%d\n",a);
    a *= 4;
}
return 0;
}
