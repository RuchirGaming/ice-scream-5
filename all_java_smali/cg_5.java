package com.google.android.play.core.internal;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class cg extends cd {
    private final cf a = new cf();

    cg() {
    }

    @Override // com.google.android.play.core.internal.cd
    public final void a(Throwable th, Throwable th2) {
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        }
        if (th2 == null) {
            throw new NullPointerException("The suppressed exception cannot be null.");
        }
        this.a.a(th).add(th2);
    }
}
