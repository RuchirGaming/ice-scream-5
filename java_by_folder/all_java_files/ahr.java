package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.ImageView;
import com.yandex.mobile.ads.nativeads.MediaView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ahr implements ahm<ald>, ahp<ald> {
    private final aig a;
    private final aih b;

    @Override // com.yandex.mobile.ads.impl.ahm
    public final /* synthetic */ void a(ald aldVar) {
        ald aldVar2 = aldVar;
        a(aldVar2.c());
        MediaView mediaView = (MediaView) a((ain) this.b);
        if (mediaView != null) {
            this.b.b(mediaView, aldVar2);
            mediaView.setVisibility(0);
        }
    }

    @Override // com.yandex.mobile.ads.impl.ahm
    public final /* synthetic */ boolean b(ald aldVar) {
        ald aldVar2 = aldVar;
        return a(this.a, aldVar2.c()) || a(this.b, aldVar2);
    }

    @Override // com.yandex.mobile.ads.impl.ahp
    public final /* synthetic */ void c(ald aldVar) {
        ald aldVar2 = aldVar;
        a(aldVar2.c());
        MediaView mediaView = (MediaView) a((ain) this.b);
        if (mediaView != null) {
            this.b.a(aldVar2);
            mediaView.setVisibility(0);
        }
    }

    public ahr(aig aigVar, aih aihVar) {
        this.a = aigVar;
        this.b = aihVar;
    }

    @Override // com.yandex.mobile.ads.impl.ahm
    public final void a() {
        ImageView imageView = (ImageView) a((ain) this.a);
        if (imageView != null) {
            this.a.a(imageView);
        }
        MediaView mediaView = (MediaView) a((ain) this.b);
        if (mediaView != null) {
            this.b.a(mediaView);
        }
    }

    private void a(ala alaVar) {
        ImageView imageView = (ImageView) a((ain) this.a);
        if (imageView == null || alaVar == null) {
            return;
        }
        this.a.b(imageView, alaVar);
        imageView.setVisibility(0);
    }

    @Override // com.yandex.mobile.ads.impl.ahm
    public final void a(akx<ald> akxVar, aiu aiuVar) {
        ald aldVarC = akxVar.c();
        aig aigVar = this.a;
        if (aigVar != null) {
            aigVar.a(akxVar, aiuVar, aldVarC.c());
        }
        aih aihVar = this.b;
        if (aihVar != null) {
            aihVar.a(akxVar, aiuVar, aldVarC);
        }
    }

    private static <V extends View, T> boolean a(ain<V, T> ainVar, T t) {
        View viewA = a((ain<View, T>) ainVar);
        return (viewA == null || t == null || !ainVar.a(viewA, t)) ? false : true;
    }

    private static <V extends View, T> V a(ain<V, T> ainVar) {
        if (ainVar != null) {
            return (V) ainVar.a();
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.ahm
    public final boolean b() {
        aih aihVar = this.b;
        boolean z = aihVar != null && aihVar.b();
        aig aigVar = this.a;
        return z || (aigVar != null && aigVar.b());
    }

    @Override // com.yandex.mobile.ads.impl.ahm
    public final boolean c() {
        aih aihVar = this.b;
        boolean z = aihVar != null && aihVar.c();
        aig aigVar = this.a;
        return z || (aigVar != null && aigVar.c());
    }

    @Override // com.yandex.mobile.ads.impl.ahm
    public final boolean d() {
        aih aihVar = this.b;
        boolean z = aihVar != null && aihVar.d();
        aig aigVar = this.a;
        return z || (aigVar != null && aigVar.d());
    }
}
