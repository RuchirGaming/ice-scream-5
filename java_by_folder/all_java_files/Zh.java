package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Zh extends Yh {
    private final Uh b;

    public Zh(Context context, Uh uh) {
        super(context);
        this.b = uh;
    }

    @Override // com.yandex.metrica.impl.ob.Yh
    public void a(Bundle bundle, Vh vh) {
        this.b.a(vh);
    }
}
