package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzeje implements zzelc<Bundle> {
    public final Bundle zza;

    public zzeje(Bundle bundle) {
        this.zza = bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzelc
    public final /* bridge */ /* synthetic */ void zzd(Bundle bundle) {
        Bundle bundle2 = bundle;
        Bundle bundleZza = zzetw.zza(bundle2, "device");
        bundleZza.putBundle("android_mem_info", this.zza);
        bundle2.putBundle("device", bundleZza);
    }
}
