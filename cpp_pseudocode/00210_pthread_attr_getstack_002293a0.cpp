
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_attr_getstack(pthread_attr_t *__attr,void **__stackaddr,size_t *__stacksize)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_pthread_attr_getstack_018b6b70)(__attr);
  return iVar1;
}

