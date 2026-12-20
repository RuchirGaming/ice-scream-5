package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzdzk extends zzbsy {
    final /* synthetic */ zzdzl zza;
    private final zzdyd<zzbtl, zzdzw> zzb;

    /* synthetic */ zzdzk(zzdzl zzdzlVar, zzdyd zzdydVar, zzdzj zzdzjVar) {
        this.zza = zzdzlVar;
        this.zzb = zzdydVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbsz
    public final void zze(IObjectWrapper iObjectWrapper) throws RemoteException {
        this.zza.zzc = (View) ObjectWrapper.unwrap(iObjectWrapper);
        ((zzdzw) this.zzb.zzc).zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzbsz
    public final void zzf(String str) throws RemoteException {
        ((zzdzw) this.zzb.zzc).zzw(0, str);
    }

    @Override // com.google.android.gms.internal.ads.zzbsz
    public final void zzg(zzazm zzazmVar) throws RemoteException {
        ((zzdzw) this.zzb.zzc).zzx(zzazmVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbsz
    public final void zzh(zzbrn zzbrnVar) throws RemoteException {
        this.zza.zzd = zzbrnVar;
        ((zzdzw) this.zzb.zzc).zzj();
    }
}
