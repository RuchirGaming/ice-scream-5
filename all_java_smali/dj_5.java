package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final /* synthetic */ class dj implements Runnable {
    private final bb a;

    private dj(bb bbVar) {
        this.a = bbVar;
    }

    static Runnable a(bb bbVar) {
        return new dj(bbVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.s();
    }
}
