package com.tapjoy.internal;

import com.tapjoy.internal.en;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class eg<E extends en> extends ek<E> {
    protected abstract E a(int i);

    @Override // com.tapjoy.internal.ek
    public final /* bridge */ /* synthetic */ int a(Object obj) {
        return em.a(((en) obj).a());
    }

    @Override // com.tapjoy.internal.ek
    public final /* synthetic */ void a(em emVar, Object obj) {
        emVar.c(((en) obj).a());
    }

    protected eg(Class<E> cls) {
        super(eh.VARINT, cls);
    }

    @Override // com.tapjoy.internal.ek
    public final /* synthetic */ Object a(el elVar) {
        int iC = elVar.c();
        en enVarA = a(iC);
        if (enVarA != null) {
            return enVarA;
        }
        throw new ek.a(iC, this.a);
    }
}
