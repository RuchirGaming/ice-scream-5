package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfjw extends zzfju {
    private zzfjw() {
        super(null);
    }

    /* synthetic */ zzfjw(zzfjt zzfjtVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.ads.zzfju
    final void zza(zzfjx zzfjxVar, Set<Throwable> set, Set<Throwable> set2) {
        synchronized (zzfjxVar) {
            if (zzfjxVar.seenExceptions == null) {
                zzfjxVar.seenExceptions = set2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfju
    final int zzb(zzfjx zzfjxVar) {
        int iZzH;
        synchronized (zzfjxVar) {
            iZzH = zzfjx.zzH(zzfjxVar);
        }
        return iZzH;
    }
}
