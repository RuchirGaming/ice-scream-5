package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.ResultReceiver;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C2002zf implements F, InterfaceC1898vf {
    private final Context a;
    private Ie b;
    private final ResultReceiver c;

    public C2002zf(Context context, Ie ie, Ge ge) {
        this.a = context;
        this.b = ie;
        this.c = ge.c;
        this.b.a(this);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1898vf
    public void a(W w, Ge ge) {
        this.b.a(ge.b);
        this.b.a(w, this);
    }

    public Ie b() {
        return this.b;
    }

    @Override // com.yandex.metrica.impl.ob.F
    public void a(G g) {
        Y.a(this.c, g);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1898vf
    public void a() {
        this.b.b(this);
    }
}
