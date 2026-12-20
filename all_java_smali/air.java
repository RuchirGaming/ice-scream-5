package com.yandex.mobile.ads.impl;

import android.view.View;
import com.yandex.mobile.ads.nativeads.MediaView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class air extends aih {
    private final aio<aqo, alh> a;

    @Override // com.yandex.mobile.ads.impl.aih
    public final void a(ald aldVar) {
    }

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* bridge */ /* synthetic */ void a(View view) {
        this.a.a();
        super.a((MediaView) view);
    }

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* synthetic */ void a(akx akxVar, aiu aiuVar, ald aldVar) {
        ald aldVar2 = aldVar;
        this.a.a(akxVar, aiuVar, aldVar2 != null ? aldVar2.b() : null);
    }

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* synthetic */ boolean a(View view, ald aldVar) {
        ald aldVar2 = aldVar;
        if (aldVar2.b() != null) {
            return this.a.b(aldVar2.b());
        }
        return false;
    }

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* synthetic */ void b(View view, ald aldVar) {
        alh alhVarB = aldVar.b();
        if (alhVarB != null) {
            this.a.a(alhVarB);
        }
    }

    public air(MediaView mediaView, aim aimVar) {
        super(mediaView);
        this.a = new aio<>(aimVar);
    }
}
