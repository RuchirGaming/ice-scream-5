package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final /* synthetic */ class zzcan implements zzcau {
    static final zzcau zza = new zzcan();

    private zzcan() {
    }

    @Override // com.google.android.gms.internal.ads.zzcau
    public final Object zza(zzcjt zzcjtVar) throws RemoteException {
        String strZzr = zzcjtVar.zzr();
        return (strZzr == null && (strZzr = zzcjtVar.zzs()) == null) ? "" : strZzr;
    }
}
