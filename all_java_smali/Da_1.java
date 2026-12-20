package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Da implements Runnable {
    final /* synthetic */ Fa a;

    Da(Fa fa) {
        this.a = fa;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.b.a();
    }
}
