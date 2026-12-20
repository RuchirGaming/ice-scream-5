package com.yandex.metrica.impl.ob;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ub, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1868ub extends Yx {
    final /* synthetic */ String a;
    final /* synthetic */ int b;
    final /* synthetic */ String c;
    final /* synthetic */ Bundle d;
    final /* synthetic */ C1920wb e;

    C1868ub(C1920wb c1920wb, String str, int i, String str2, Bundle bundle) {
        this.e = c1920wb;
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = bundle;
    }

    @Override // com.yandex.metrica.impl.ob.Yx
    public void a() throws RemoteException {
        this.e.b.a(this.a, this.b, this.c, this.d);
    }
}
