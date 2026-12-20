package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.MuteThisAdReason;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbcu implements MuteThisAdReason {
    private final String zza;
    private final zzbct zzb;

    public zzbcu(zzbct zzbctVar) {
        String strZze;
        this.zzb = zzbctVar;
        try {
            strZze = zzbctVar.zze();
        } catch (RemoteException e) {
            zzccn.zzg("", e);
            strZze = null;
        }
        this.zza = strZze;
    }

    @Override // com.google.android.gms.ads.MuteThisAdReason
    public final String getDescription() {
        return this.zza;
    }

    public final String toString() {
        return this.zza;
    }

    public final zzbct zza() {
        return this.zzb;
    }
}
