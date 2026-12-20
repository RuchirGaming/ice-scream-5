package com.yandex.metrica.impl.ob;

import android.content.Intent;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1790rb extends Yx {
    final /* synthetic */ Intent a;
    final /* synthetic */ C1920wb b;

    C1790rb(C1920wb c1920wb, Intent intent) {
        this.b = c1920wb;
        this.a = intent;
    }

    @Override // com.yandex.metrica.impl.ob.Yx
    public void a() {
        this.b.b.a(this.a);
    }
}
