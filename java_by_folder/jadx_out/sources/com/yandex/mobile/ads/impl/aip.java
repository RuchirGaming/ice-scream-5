package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.ImageView;
import com.yandex.mobile.ads.nativeads.MediaView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aip extends aih {
    private final aio<ImageView, ala> a;

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* bridge */ /* synthetic */ void a(View view) {
        this.a.a();
        super.a((MediaView) view);
    }

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* synthetic */ void a(akx akxVar, aiu aiuVar, ald aldVar) {
        ald aldVar2 = aldVar;
        this.a.a(akxVar, aiuVar, aldVar2 != null ? aldVar2.c() : null);
    }

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* synthetic */ boolean a(View view, ald aldVar) {
        ald aldVar2 = aldVar;
        if (aldVar2.a() != null || aldVar2.c() == null) {
            return false;
        }
        return this.a.b(aldVar2.c());
    }

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* synthetic */ void b(View view, ald aldVar) {
        ald aldVar2 = aldVar;
        if (aldVar2.a() != null || aldVar2.c() == null) {
            return;
        }
        this.a.a(aldVar2.c());
    }

    public aip(MediaView mediaView, aig aigVar) {
        super(mediaView);
        this.a = new aio<>(aigVar);
    }

    @Override // com.yandex.mobile.ads.impl.aih
    public final void a(ald aldVar) {
        if (aldVar.a() != null || aldVar.c() == null) {
            return;
        }
        this.a.a(aldVar.c());
    }
}
