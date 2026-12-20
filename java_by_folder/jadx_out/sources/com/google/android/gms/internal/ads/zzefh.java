package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
@ParametersAreNonnullByDefault
public final class zzefh implements zzcyp {
    private final AtomicReference<zzbdd> zza = new AtomicReference<>();

    public final void zza(zzbdd zzbddVar) {
        this.zza.set(zzbddVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcyp
    public final void zzk(final zzazz zzazzVar) {
        zzepy.zza(this.zza, new zzepx(zzazzVar) { // from class: com.google.android.gms.internal.ads.zzefg
            private final zzazz zza;

            {
                this.zza = zzazzVar;
            }

            @Override // com.google.android.gms.internal.ads.zzepx
            public final void zza(Object obj) throws RemoteException {
                ((zzbdd) obj).zze(this.zza);
            }
        });
    }
}
