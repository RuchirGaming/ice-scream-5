
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

double modf(double __x,double *__iptr)

{
  undefined4 uVar1;
  undefined4 extraout_s1;
  
  uVar1 = (*(code *)PTR_modf_018b68ac)(SUB84(__x,0),__iptr);
  return (double)CONCAT44(extraout_s1,uVar1);
}

