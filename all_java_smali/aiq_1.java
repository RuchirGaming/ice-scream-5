package com.yandex.mobile.ads.impl;

import android.view.View;
import com.yandex.mobile.ads.nativeads.MediaView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aiq extends aih {
    private final aio<gk, alc> a;

    @Override // com.yandex.mobile.ads.impl.aih
    public final void a(ald aldVar) {
    }

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* bridge */ /* synthetic */ void a(View view) {
        this.a.a();
        super.a((MediaView) view);
    }

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* bridge */ /* synthetic */ void a(akx akxVar, aiu aiuVar, ald aldVar) {
        ald aldVar2 = aldVar;
        this.a.a(akxVar, aiuVar, aldVar2 != null ? aldVar2.a() : null);
    }

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* synthetic */ boolean a(View view, ald aldVar) {
        ald aldVar2 = aldVar;
        if (aldVar2.a() != null) {
            return this.a.b(aldVar2.a());
        }
        return false;
    }

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* synthetic */ void b(View view, ald aldVar) {
        ald aldVar2 = aldVar;
        if (aldVar2.a() != null) {
            this.a.a(aldVar2.a());
        }
    }

    public aiq(MediaView mediaView, aij aijVar) {
        super(mediaView);
        this.a = new aio<>(aijVar);
    }
}
