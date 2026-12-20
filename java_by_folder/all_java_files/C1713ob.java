package com.yandex.metrica.impl.ob;

import android.content.Intent;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ob, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1713ob extends Yx {
    final /* synthetic */ Intent a;
    final /* synthetic */ int b;
    final /* synthetic */ C1920wb c;

    C1713ob(C1920wb c1920wb, Intent intent, int i) {
        this.c = c1920wb;
        this.a = intent;
        this.b = i;
    }

    @Override // com.yandex.metrica.impl.ob.Yx
    public void a() {
        this.c.b.a(this.a, this.b);
    }
}
