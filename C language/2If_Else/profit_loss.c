#include <stdio.h>
#include <conio.h>
int  main()
{
int cp,sp,x;
printf ("Enter cost price :");
scanf ("%d",&cp);
printf ("Enter selling price :");
scanf ("%d",&sp);
if (cp<sp)
{
    printf ("you got Profit\n");
    x = sp - cp;
    printf ("your Profit is : %d",x);

}
if (sp<cp)
{
    printf ("you got Loss\n");
    x = cp - sp;
    printf ("your Loss is : %d",x);
}
if (cp==sp)
{
    printf ("you got no Profit and no loss but you got custmers\n");
}
    return 0;
}