package com.yandex.mobile.ads.impl;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class anj {
    public static Set<ala> a(ale aleVar) {
        ala alaVarC;
        HashSet hashSet = new HashSet();
        Iterator<akx> it = aleVar.c().iterator();
        while (it.hasNext()) {
            Object objC = it.next().c();
            if (objC instanceof ala) {
                hashSet.add((ala) objC);
            }
            if ((objC instanceof ald) && (alaVarC = ((ald) objC).c()) != null) {
                hashSet.add(alaVarC);
            }
        }
        return hashSet;
    }
}
