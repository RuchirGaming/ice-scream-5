package com.yandex.mobile.ads.mediation.interstitial;

import android.content.Context;
import com.yandex.mobile.ads.impl.aa;
import com.yandex.mobile.ads.impl.agh;
import com.yandex.mobile.ads.impl.agq;
import com.yandex.mobile.ads.impl.agr;
import com.yandex.mobile.ads.impl.ahk;
import com.yandex.mobile.ads.impl.ahl;
import com.yandex.mobile.ads.impl.alf;
import com.yandex.mobile.ads.impl.bs;
import com.yandex.mobile.ads.impl.ei;
import com.yandex.mobile.ads.impl.hg;
import com.yandex.mobile.ads.impl.kc;
import com.yandex.mobile.ads.impl.u;
import com.yandex.mobile.ads.impl.zl;
import com.yandex.mobile.ads.impl.zu;
import com.yandex.mobile.ads.nativeads.NativeGenericAd;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class f implements agh {
    private final WeakReference<zu> a;
    private final bs b;
    private final agq c;
    private final ahk d;
    private aa<String> e;
    private NativeGenericAd f;
    private boolean g;

    public f(zu zuVar) {
        this.a = new WeakReference<>(zuVar);
        Context contextP = zuVar.p();
        hg hgVarS = zuVar.s();
        this.d = new ahk(hgVarS);
        ei eiVarD = zuVar.D();
        this.b = new bs(hgVarS);
        this.c = new agq(contextP, hgVarS, eiVarD);
    }

    @Override // com.yandex.mobile.ads.impl.agh
    public final void a(Context context) {
        this.g = true;
        c();
    }

    @Override // com.yandex.mobile.ads.impl.agh
    public final boolean a() {
        zu zuVar = this.a.get();
        return zuVar != null && zuVar.n();
    }

    @Override // com.yandex.mobile.ads.impl.agh
    public final void a(Context context, aa<String> aaVar) {
        if (this.g) {
            return;
        }
        this.e = aaVar;
        this.c.a(aaVar, new b(this, (byte) 0), new a(context, aaVar));
    }

    @Override // com.yandex.mobile.ads.impl.agh
    public final void b() {
        aa<String> aaVar;
        zu zuVar = this.a.get();
        if (zuVar == null || (aaVar = this.e) == null || this.f == null) {
            return;
        }
        zl zlVarA = new zl.a(aaVar).a(this.f).a();
        c();
        zuVar.a(zlVarA);
    }

    private void c() {
        this.e = null;
        this.f = null;
    }

    private final class a implements agr {
        private final Context b;
        private final aa c;

        public a(Context context, aa aaVar) {
            this.b = context.getApplicationContext();
            this.c = aaVar;
        }

        @Override // com.yandex.mobile.ads.impl.agr
        public final void a(alf alfVar) {
            a(new ahl(alfVar));
        }

        @Override // com.yandex.mobile.ads.impl.agr
        public final void a(u uVar) {
            a((kc.a) null);
        }

        private void a(kc.a aVar) {
            f.this.b.a(this.b, this.c, f.this.d);
            f.this.b.b(this.b, this.c, aVar);
        }
    }

    private final class b implements agq.b {
        private b() {
        }

        /* synthetic */ b(f fVar, byte b) {
            this();
        }

        @Override // com.yandex.mobile.ads.impl.agq.b
        public final void a(NativeGenericAd nativeGenericAd) {
            zu zuVar = (zu) f.this.a.get();
            if (f.this.g || zuVar == null) {
                return;
            }
            f.this.f = nativeGenericAd;
            zuVar.f();
        }

        @Override // com.yandex.mobile.ads.impl.agq.b
        public final void a(u uVar) {
            zu zuVar = (zu) f.this.a.get();
            if (f.this.g || zuVar == null) {
                return;
            }
            f.this.f = null;
            zuVar.a(uVar);
        }
    }
}
