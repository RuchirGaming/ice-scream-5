package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.je, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1582je implements InterfaceC1656ly<Thread, C1720oi> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1656ly
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1720oi apply(Thread thread) {
        return new C1720oi(thread.getName(), thread.getPriority(), thread.getId(), C1609ke.a(thread), null, null);
    }
}
