
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int clock_getres(clockid_t __clock_id,timespec *__res)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_clock_getres_018b6a7c)(__clock_id);
  return iVar1;
}

