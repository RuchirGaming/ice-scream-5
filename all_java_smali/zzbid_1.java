package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.ads.formats.NativeAd;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbid extends NativeAd.AdChoicesInfo {
    private final zzbic zza;
    private final List<NativeAd.Image> zzb = new ArrayList();
    private String zzc;

    public zzbid(zzbic zzbicVar) {
        IBinder iBinder;
        this.zza = zzbicVar;
        try {
            this.zzc = zzbicVar.zzb();
        } catch (RemoteException e) {
            zzccn.zzg("", e);
            this.zzc = "";
        }
        try {
            for (zzbik zzbikVar : zzbicVar.zzc()) {
                zzbik zzbiiVar = null;
                if ((zzbikVar instanceof IBinder) && (iBinder = (IBinder) zzbikVar) != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
                    zzbiiVar = iInterfaceQueryLocalInterface instanceof zzbik ? (zzbik) iInterfaceQueryLocalInterface : new zzbii(iBinder);
                }
                if (zzbiiVar != null) {
                    this.zzb.add(new zzbil(zzbiiVar));
                }
            }
        } catch (RemoteException e2) {
            zzccn.zzg("", e2);
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.AdChoicesInfo
    public final List<NativeAd.Image> getImages() {
        return this.zzb;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.AdChoicesInfo
    public final CharSequence getText() {
        return this.zzc;
    }
}
