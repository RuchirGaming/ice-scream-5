package com.yandex.mobile.ads.instream;

import com.yandex.mobile.ads.impl.afl;
import com.yandex.mobile.ads.impl.afm;
import com.yandex.mobile.ads.instream.player.content.VideoPlayerListener;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class f implements VideoPlayerListener {
    private final h a;
    private final afm b;
    private final c c;
    private g d;

    f(h hVar, c cVar) {
        this.a = hVar;
        this.b = hVar.f();
        this.c = cVar;
    }

    public final void a(g gVar) {
        this.d = gVar;
    }

    public final void a() {
        this.b.a(afl.PREPARING);
        this.a.c();
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.instream.f$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[afl.values().length];
            a = iArr;
            try {
                iArr[afl.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[afl.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[afl.INITIAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[afl.PREPARED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[afl.PAUSED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[afl.STOPPED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[afl.PLAYING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[afl.PREPARING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public final void b() {
        int i = AnonymousClass1.a[this.b.a().ordinal()];
        if (i == 7) {
            this.b.a(afl.PAUSED);
        } else {
            if (i != 8) {
                return;
            }
            this.b.a(afl.INITIAL);
        }
    }

    final void c() {
        int i = AnonymousClass1.a[this.b.a().ordinal()];
        if (i != 1) {
            switch (i) {
            }
        }
        this.b.a(afl.INITIAL);
        g gVar = this.d;
        if (gVar != null) {
            gVar.d();
        }
    }

    public final void d() {
        this.b.a(afl.STOPPED);
        this.a.d();
    }

    public final void e() {
        this.a.e();
    }

    @Override // com.yandex.mobile.ads.instream.player.content.VideoPlayerListener
    public final void onVideoPrepared() {
        if (afl.PREPARING.equals(this.b.a())) {
            this.b.a(afl.PREPARED);
            this.c.h();
        }
    }

    @Override // com.yandex.mobile.ads.instream.player.content.VideoPlayerListener
    public final void onVideoResumed() {
        this.b.a(afl.PLAYING);
        g gVar = this.d;
        if (gVar != null) {
            gVar.b();
        }
    }

    @Override // com.yandex.mobile.ads.instream.player.content.VideoPlayerListener
    public final void onVideoPaused() {
        if (!afl.STOPPED.equals(this.b.a())) {
            this.b.a(afl.PAUSED);
        }
        g gVar = this.d;
        if (gVar != null) {
            gVar.c();
        }
    }

    @Override // com.yandex.mobile.ads.instream.player.content.VideoPlayerListener
    public final void onVideoCompleted() {
        this.b.a(afl.FINISHED);
        g gVar = this.d;
        if (gVar != null) {
            gVar.a();
        }
    }

    @Override // com.yandex.mobile.ads.instream.player.content.VideoPlayerListener
    public final void onVideoError() {
        this.b.a(afl.ERROR);
        g gVar = this.d;
        if (gVar != null) {
            gVar.e();
        }
    }
}
