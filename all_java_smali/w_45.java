package com.yandex.mobile.ads.nativeads;

import android.content.Context;
import com.yandex.mobile.ads.AdRequest;
import com.yandex.mobile.ads.impl.ahg;
import com.yandex.mobile.ads.impl.ajo;
import com.yandex.mobile.ads.impl.ajp;
import com.yandex.mobile.ads.impl.alf;
import com.yandex.mobile.ads.impl.aly;
import com.yandex.mobile.ads.impl.ani;
import com.yandex.mobile.ads.impl.aoa;
import com.yandex.mobile.ads.impl.cf;
import com.yandex.mobile.ads.impl.eb;
import com.yandex.mobile.ads.impl.eh;
import com.yandex.mobile.ads.impl.ei;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class w extends com.yandex.mobile.ads.impl.ae<alf> {
    private final ajo j;
    private final ajp k;
    private final ahg l;
    private final aoa m;
    private final ad n;
    private final ei o;
    private eb<alf> p;

    @Override // com.yandex.mobile.ads.impl.ae
    protected final boolean d(AdRequest adRequest) {
        return true;
    }

    public w(Context context, NativeAdLoaderConfiguration nativeAdLoaderConfiguration, ad adVar, ei eiVar) {
        super(context, com.yandex.mobile.ads.b.NATIVE, eiVar);
        this.n = adVar;
        this.o = eiVar;
        boolean zShouldLoadImagesAutomatically = nativeAdLoaderConfiguration.shouldLoadImagesAutomatically();
        a_(nativeAdLoaderConfiguration.getBlockId());
        this.e.a(nativeAdLoaderConfiguration.getImageSizes());
        this.e.b(zShouldLoadImagesAutomatically);
        this.e.b(ani.a(context).a());
        this.j = new a();
        this.k = new ajp(context, s(), this.o, zShouldLoadImagesAutomatically);
        this.l = new ahg();
        aoa aoaVar = new aoa();
        this.m = aoaVar;
        this.n.a(aoaVar);
    }

    @Override // com.yandex.mobile.ads.impl.ae, com.yandex.mobile.ads.impl.aro.b
    public final void a(com.yandex.mobile.ads.impl.aa<alf> aaVar) {
        super.a((com.yandex.mobile.ads.impl.aa) aaVar);
        this.m.a(aaVar);
        if (o()) {
            return;
        }
        ahg.a(aaVar).a(this).a(this.b, aaVar);
    }

    public final void a(com.yandex.mobile.ads.impl.aa<alf> aaVar, u uVar, String str) {
        b(str);
        if (o()) {
            return;
        }
        this.k.a(this.b, aaVar, aaVar.s(), uVar, this.j);
    }

    @Override // com.yandex.mobile.ads.impl.ae
    protected final cf<alf> a(String str, String str2) {
        return new aly(this.b, this.p, this.e, str, str2, this);
    }

    public final void a(AdRequest adRequest, eb<alf> ebVar, com.yandex.mobile.ads.impl.ak akVar, com.yandex.mobile.ads.impl.al alVar) {
        this.p = ebVar;
        if (ebVar.a()) {
            this.o.a(eh.AD_LOADING);
            this.e.a(akVar);
            this.e.a(alVar);
            a(adRequest);
            return;
        }
        a(com.yandex.mobile.ads.impl.y.j);
    }

    @Override // com.yandex.mobile.ads.impl.ae
    public final synchronized void a(AdRequest adRequest) {
        b(adRequest);
    }

    @Override // com.yandex.mobile.ads.impl.ae
    protected final void b(com.yandex.mobile.ads.impl.u uVar) {
        this.n.a(uVar);
    }

    @Override // com.yandex.mobile.ads.impl.ae
    protected final com.yandex.mobile.ads.impl.u q() {
        return this.g.b();
    }

    public final void a(NativeAdLoader.OnLoadListener onLoadListener) {
        this.n.a(onLoadListener);
    }

    final void a(NativeAdUnitLoadListener nativeAdUnitLoadListener) {
        this.n.a(nativeAdUnitLoadListener);
    }

    final void a() {
        super.A();
        this.h.a();
        this.c.a();
        this.n.a();
        c(com.yandex.mobile.ads.impl.x.a);
    }

    class a implements ajo {
        a() {
        }

        @Override // com.yandex.mobile.ads.impl.ajo
        public final void a(com.yandex.mobile.ads.impl.u uVar) {
            w.this.o.b(eh.AD_LOADING);
            w.this.a(uVar);
        }

        @Override // com.yandex.mobile.ads.impl.ajo
        public final void a(NativeGenericAd nativeGenericAd) {
            w.this.t();
            w.this.n.a(nativeGenericAd);
        }

        @Override // com.yandex.mobile.ads.impl.ajo
        public final void a(NativeAdUnit nativeAdUnit) {
            w.this.t();
            w.this.n.a(nativeAdUnit);
        }
    }
}
