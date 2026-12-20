package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final /* synthetic */ class zzegj implements zzfjz {
    static final zzfjz zza = new zzegj();

    private zzegj() {
    }

    @Override // com.google.android.gms.internal.ads.zzfjz
    public final zzfla zza(Object obj) {
        final String str = (String) obj;
        return zzfks.zza(new zzelc(str) { // from class: com.google.android.gms.internal.ads.zzegk
            private final String zza;

            {
                this.zza = str;
            }

            @Override // com.google.android.gms.internal.ads.zzelc
            public final void zzd(Object obj2) {
                ((Bundle) obj2).putString("ms", this.zza);
            }
        });
    }
}
