package com.google.android.play.core.internal;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class ah implements Runnable {
    private final com.google.android.play.core.tasks.i<?> a;

    ah() {
        this.a = null;
    }

    public ah(com.google.android.play.core.tasks.i<?> iVar) {
        this.a = iVar;
    }

    protected abstract void a();

    final com.google.android.play.core.tasks.i<?> b() {
        return this.a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e) {
            com.google.android.play.core.tasks.i<?> iVar = this.a;
            if (iVar != null) {
                iVar.d(e);
            }
        }
    }
}
