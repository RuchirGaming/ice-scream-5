
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

double scalbn(double __x,int __n)

{
  undefined4 uVar1;
  undefined4 extraout_s1;
  
  uVar1 = (*(code *)PTR_scalbn_018b6bb0)(SUB84(__x,0),__n);
  return (double)CONCAT44(extraout_s1,uVar1);
}

