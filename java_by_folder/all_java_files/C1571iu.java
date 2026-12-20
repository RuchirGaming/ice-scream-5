package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.iu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1571iu implements InterfaceC1598ju {
    private final C1437du a;

    public C1571iu(C1437du c1437du) {
        this.a = c1437du;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1598ju
    public void a() {
        C1581jd c1581jdB;
        Wb wbI = Ba.g().i();
        if (wbI == null || (c1581jdB = this.a.b()) == null) {
            return;
        }
        wbI.c(c1581jdB);
    }
}
