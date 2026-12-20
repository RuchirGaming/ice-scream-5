package com.yandex.mobile.ads.instream;

import android.content.Context;
import com.yandex.mobile.ads.impl.afl;
import com.yandex.mobile.ads.impl.afm;
import com.yandex.mobile.ads.instream.player.ad.InstreamAdView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class e {
    private final a a;
    private final com.yandex.mobile.ads.instream.view.b b;
    private final h c;
    private final c d;
    private final afm e;

    e(Context context, b bVar, a aVar, h hVar) {
        this.a = aVar;
        this.c = hVar;
        this.e = hVar.f();
        com.yandex.mobile.ads.instream.view.b bVar2 = new com.yandex.mobile.ads.instream.view.b();
        this.b = bVar2;
        this.d = new c(context, bVar, aVar, bVar2, hVar);
    }

    public final void a(d dVar) {
        this.d.a(dVar);
    }

    public final void a(InstreamAdView instreamAdView) {
        this.b.a(instreamAdView);
        this.a.f();
        this.c.g();
        int i = AnonymousClass1.a[this.e.a().ordinal()];
        if (i == 1) {
            this.d.a();
            return;
        }
        if (i == 4) {
            this.d.g();
        } else if (i == 5) {
            this.d.i();
        } else {
            if (i != 6) {
                return;
            }
            this.d.c();
        }
    }

    final void a() {
        this.d.e();
    }

    final void b() {
        this.d.f();
    }

    final void c() {
        this.b.a();
        this.a.g();
        this.c.h();
        this.d.d();
    }

    final void d() {
        this.a.f();
        this.d.b();
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.instream.e$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[afl.values().length];
            a = iArr;
            try {
                iArr[afl.INITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[afl.PLAYING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[afl.PREPARED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[afl.STOPPED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[afl.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[afl.FINISHED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[afl.PAUSED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[afl.PREPARING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }
}
