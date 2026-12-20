package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.nativead.NativeAd;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbup extends NativeAd.AdChoicesInfo {
    private final List<NativeAd.Image> zza = new ArrayList();
    private String zzb;

    public zzbup(zzbic zzbicVar) {
        try {
            this.zzb = zzbicVar.zzb();
        } catch (RemoteException e) {
            zzccn.zzg("", e);
            this.zzb = "";
        }
        try {
            for (zzbik zzbikVar : zzbicVar.zzc()) {
                zzbik zzbikVarZzg = zzbikVar instanceof IBinder ? zzbij.zzg((IBinder) zzbikVar) : null;
                if (zzbikVarZzg != null) {
                    this.zza.add(new zzbur(zzbikVarZzg));
                }
            }
        } catch (RemoteException e2) {
            zzccn.zzg("", e2);
        }
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.AdChoicesInfo
    public final List<NativeAd.Image> getImages() {
        return this.zza;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.AdChoicesInfo
    public final CharSequence getText() {
        return this.zzb;
    }
}
