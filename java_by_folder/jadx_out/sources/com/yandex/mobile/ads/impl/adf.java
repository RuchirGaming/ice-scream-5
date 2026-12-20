package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.instream.player.ad.InstreamAdView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class adf {
    private final adi a = adi.a();
    private final com.yandex.mobile.ads.instream.view.b b;
    private final com.yandex.mobile.ads.instream.a c;
    private final aef d;
    private final adh e;

    public adf(Context context, com.yandex.mobile.ads.instream.model.b bVar, com.yandex.mobile.ads.instream.a aVar, afk afkVar, adh adhVar) {
        this.c = aVar;
        this.e = adhVar;
        com.yandex.mobile.ads.instream.view.b bVar2 = new com.yandex.mobile.ads.instream.view.b();
        this.b = bVar2;
        this.d = new aef(context, bVar, aVar, new acf(context, bVar2, aVar), this.b, afkVar);
    }

    public final void a() {
        this.c.f();
        this.d.a(new a(this, (byte) 0));
        this.d.a();
    }

    public final void b() {
        if (f()) {
            this.d.c();
        }
    }

    public final void c() {
        if (f()) {
            this.d.f();
        }
    }

    public final void d() {
        this.b.a();
        this.c.g();
        this.d.e();
    }

    private void e() {
        this.b.a();
        this.c.g();
        this.d.d();
    }

    private boolean f() {
        com.yandex.mobile.ads.instream.view.a aVarB = this.b.b();
        return (aVarB == null || aVarB.a() == null) ? false : true;
    }

    private class a implements aeg {
        @Override // com.yandex.mobile.ads.impl.aeg
        public final void b() {
        }

        private a() {
        }

        /* synthetic */ a(adf adfVar, byte b) {
            this();
        }

        @Override // com.yandex.mobile.ads.impl.aeg
        public final void a() {
            adf.this.e.onInstreamAdBreakPrepared();
        }

        @Override // com.yandex.mobile.ads.impl.aeg
        public final void c() {
            adf.this.e.onInstreamAdBreakStarted();
        }

        @Override // com.yandex.mobile.ads.impl.aeg
        public final void d() {
            adf.this.e.onInstreamAdBreakCompleted();
        }

        @Override // com.yandex.mobile.ads.impl.aeg
        public final void e() {
            adf.this.e.onInstreamAdBreakError("Ad player returned error");
        }
    }

    public final void a(InstreamAdView instreamAdView) {
        adf adfVarA = this.a.a(instreamAdView);
        if (!equals(adfVarA)) {
            if (adfVarA != null) {
                adfVarA.e();
            }
            if (this.a.a(this)) {
                e();
            }
            this.a.a(instreamAdView, this);
        }
        this.b.a(instreamAdView);
        this.c.f();
        this.d.b();
    }
}
