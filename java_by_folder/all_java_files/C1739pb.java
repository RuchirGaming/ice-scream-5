package com.yandex.metrica.impl.ob;

import android.content.Intent;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1739pb extends Yx {
    final /* synthetic */ Intent a;
    final /* synthetic */ int b;
    final /* synthetic */ int c;
    final /* synthetic */ C1920wb d;

    C1739pb(C1920wb c1920wb, Intent intent, int i, int i2) {
        this.d = c1920wb;
        this.a = intent;
        this.b = i;
        this.c = i2;
    }

    @Override // com.yandex.metrica.impl.ob.Yx
    public void a() {
        this.d.b.a(this.a, this.b, this.c);
    }
}
