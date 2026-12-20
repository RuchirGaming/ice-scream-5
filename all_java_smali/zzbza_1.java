package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbza {
    public static final zzbyo zza(Context context, String str, zzbre zzbreVar) {
        try {
            IBinder iBinderZze = ((zzbys) zzccr.zza(context, "com.google.android.gms.ads.rewarded.ChimeraRewardedAdCreatorImpl", zzbyz.zza)).zze(ObjectWrapper.wrap(context), str, zzbreVar, ModuleDescriptor.MODULE_VERSION);
            if (iBinderZze == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderZze.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
            return iInterfaceQueryLocalInterface instanceof zzbyo ? (zzbyo) iInterfaceQueryLocalInterface : new zzbym(iBinderZze);
        } catch (RemoteException | zzccq e) {
            zzccn.zzl("#007 Could not call remote method.", e);
            return null;
        }
    }
}
