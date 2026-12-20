
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int sigsuspend(sigset_t *__set)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_sigsuspend_018b6b88)(__set);
  return iVar1;
}

