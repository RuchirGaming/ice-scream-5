package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzcif implements View.OnAttachStateChangeListener {
    final /* synthetic */ zzbzu zza;
    final /* synthetic */ zzcii zzb;

    zzcif(zzcii zzciiVar, zzbzu zzbzuVar) {
        this.zzb = zzciiVar;
        this.zza = zzbzuVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.zzb.zzN(view, this.zza, 10);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
