package com.google.android.play.core.assetpacks;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class bw {
    private static final com.google.android.play.core.internal.ag a = new com.google.android.play.core.internal.ag("ExtractorLooper");
    private final cp b;
    private final bt c;
    private final dw d;
    private final df e;
    private final dk f;
    private final dp g;
    private final com.google.android.play.core.internal.ck<w> h;
    private final cs i;
    private final AtomicBoolean j = new AtomicBoolean(false);

    bw(cp cpVar, com.google.android.play.core.internal.ck<w> ckVar, bt btVar, dw dwVar, df dfVar, dk dkVar, dp dpVar, cs csVar) {
        this.b = cpVar;
        this.h = ckVar;
        this.c = btVar;
        this.d = dwVar;
        this.e = dfVar;
        this.f = dkVar;
        this.g = dpVar;
        this.i = csVar;
    }

    private final void b(int i, Exception exc) {
        try {
            this.b.p(i);
            this.b.g(i);
        } catch (bv unused) {
            a.b("Error during error handling: %s", exc.getMessage());
        }
    }

    final void a() {
        a.a("Run extractor loop", new Object[0]);
        if (!this.j.compareAndSet(false, true)) {
            a.e("runLoop already looping; return", new Object[0]);
            return;
        }
        while (true) {
            cr crVarA = null;
            try {
                crVarA = this.i.a();
            } catch (bv e) {
                a.b("Error while getting next extraction task: %s", e.getMessage());
                if (e.a >= 0) {
                    this.h.a().g(e.a);
                    b(e.a, e);
                }
            }
            if (crVarA == null) {
                this.j.set(false);
                return;
            }
            try {
                if (crVarA instanceof bs) {
                    this.c.a((bs) crVarA);
                } else if (crVarA instanceof dv) {
                    this.d.a((dv) crVarA);
                } else if (crVarA instanceof de) {
                    this.e.a((de) crVarA);
                } else if (crVarA instanceof dh) {
                    this.f.a((dh) crVarA);
                } else if (crVarA instanceof Cdo) {
                    this.g.a((Cdo) crVarA);
                } else {
                    a.b("Unknown task type: %s", crVarA.getClass().getName());
                }
            } catch (Exception e2) {
                a.b("Error during extraction task: %s", e2.getMessage());
                this.h.a().g(crVarA.j);
                b(crVarA.j, e2);
            }
        }
    }
}
