package com.yandex.metrica.impl.ob;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1979yi implements InterfaceC1799rk<StackTraceElement, Up> {
    private C2005zi a = new C2005zi();

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ Object b(Object obj) {
        a((Up[]) obj);
        throw null;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public Up[] a(List<StackTraceElement> list) {
        Up[] upArr = new Up[list.size()];
        Iterator<StackTraceElement> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            upArr[i] = this.a.a(it.next());
            i++;
        }
        return upArr;
    }

    public List<StackTraceElement> a(Up[] upArr) {
        throw new UnsupportedOperationException();
    }
}
