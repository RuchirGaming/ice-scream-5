package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.instream.model.MediaFile;
import com.yandex.mobile.ads.instream.player.ad.InstreamAdPlayerListener;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class afu implements avj<MediaFile> {
    private final com.yandex.mobile.ads.instream.a a;
    private final MediaFile b;
    private a c;

    @Override // com.yandex.mobile.ads.impl.avj
    public final /* bridge */ /* synthetic */ void a(avq avqVar) {
        this.a.a((MediaFile) avqVar);
    }

    public afu(MediaFile mediaFile, com.yandex.mobile.ads.instream.a aVar) {
        this.b = mediaFile;
        this.a = aVar;
    }

    @Override // com.yandex.mobile.ads.impl.avj
    public final void a() {
        this.a.a();
    }

    @Override // com.yandex.mobile.ads.impl.avj
    public final void b() {
        this.a.b();
    }

    @Override // com.yandex.mobile.ads.impl.avj
    public final void c() {
        this.a.c();
    }

    @Override // com.yandex.mobile.ads.impl.avj
    public final long d() {
        return this.a.h();
    }

    @Override // com.yandex.mobile.ads.impl.avj
    public final long e() {
        return this.a.i();
    }

    @Override // com.yandex.mobile.ads.impl.avj
    public final boolean f() {
        return this.a.e();
    }

    @Override // com.yandex.mobile.ads.impl.avj
    public final void a(avk avkVar) {
        a aVar = this.c;
        if (aVar != null) {
            this.a.b(aVar, this.b);
            this.c = null;
        }
        if (avkVar != null) {
            a aVar2 = new a(avkVar);
            this.c = aVar2;
            this.a.a(aVar2, this.b);
        }
    }

    private static class a implements InstreamAdPlayerListener {
        private final avk a;

        a(avk avkVar) {
            this.a = avkVar;
        }

        @Override // com.yandex.mobile.ads.instream.player.ad.InstreamAdPlayerListener
        public final void onAdPrepared(MediaFile mediaFile) {
            this.a.a();
        }

        @Override // com.yandex.mobile.ads.instream.player.ad.InstreamAdPlayerListener
        public final void onAdStarted(MediaFile mediaFile) {
            this.a.b();
        }

        @Override // com.yandex.mobile.ads.instream.player.ad.InstreamAdPlayerListener
        public final void onAdPaused(MediaFile mediaFile) {
            this.a.c();
        }

        @Override // com.yandex.mobile.ads.instream.player.ad.InstreamAdPlayerListener
        public final void onAdResumed(MediaFile mediaFile) {
            this.a.d();
        }

        @Override // com.yandex.mobile.ads.instream.player.ad.InstreamAdPlayerListener
        public final void onAdCompleted(MediaFile mediaFile) {
            this.a.e();
        }

        @Override // com.yandex.mobile.ads.instream.player.ad.InstreamAdPlayerListener
        public final void onAdStopped(MediaFile mediaFile) {
            this.a.f();
        }

        @Override // com.yandex.mobile.ads.instream.player.ad.InstreamAdPlayerListener
        public final void onError(MediaFile mediaFile) {
            this.a.g();
        }
    }
}
