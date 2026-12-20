package com.yandex.mobile.ads.impl;

import android.net.Uri;
import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class to extends tf implements tn.c {
    private final Uri a;
    private final wi.a b;
    private final of c;
    private final nm<?> d;
    private final wu e;
    private final String f;
    private final int g;
    private final Object h;
    private long i = C.TIME_UNSET;
    private boolean j;
    private boolean k;
    private wz l;

    public static final class a implements tm {
        private final wi.a a;
        private of b;
        private String c;
        private Object d;
        private nm<?> e;
        private wu f;
        private int g;
        private boolean h;

        public a(wi.a aVar) {
            this(aVar, new nz());
        }

        private a(wi.a aVar, of ofVar) {
            this.a = aVar;
            this.b = ofVar;
            this.e = nm.CC.c();
            this.f = new wr();
            this.g = 1048576;
        }

        @Override // com.yandex.mobile.ads.impl.tm
        public final /* synthetic */ tk a(Uri uri) {
            this.h = true;
            return new to(uri, this.a, this.b, this.e, this.f, this.c, this.g, this.d);
        }
    }

    to(Uri uri, wi.a aVar, of ofVar, nm<?> nmVar, wu wuVar, String str, int i, Object obj) {
        this.a = uri;
        this.b = aVar;
        this.c = ofVar;
        this.d = nmVar;
        this.e = wuVar;
        this.f = str;
        this.g = i;
        this.h = obj;
    }

    @Override // com.yandex.mobile.ads.impl.tf
    protected final void a(wz wzVar) {
        this.l = wzVar;
        this.d.a();
        b(this.i, this.j, this.k);
    }

    @Override // com.yandex.mobile.ads.impl.tk
    public final tj a(tk.a aVar, wb wbVar) {
        wi wiVarA = this.b.a();
        wz wzVar = this.l;
        if (wzVar != null) {
            wiVarA.a(wzVar);
        }
        return new tn(this.a, wiVarA, this.c.createExtractors(), this.d, this.e, a(aVar), this, wbVar, this.f, this.g);
    }

    @Override // com.yandex.mobile.ads.impl.tk
    public final void a(tj tjVar) {
        ((tn) tjVar).g();
    }

    @Override // com.yandex.mobile.ads.impl.tf
    protected final void a() {
        this.d.b();
    }

    @Override // com.yandex.mobile.ads.impl.tn.c
    public final void a(long j, boolean z, boolean z2) {
        if (j == C.TIME_UNSET) {
            j = this.i;
        }
        if (this.i == j && this.j == z && this.k == z2) {
            return;
        }
        b(j, z, z2);
    }

    private void b(long j, boolean z, boolean z2) {
        this.i = j;
        this.j = z;
        this.k = z2;
        a(new tt(j, z, z2, this.h));
    }
}
