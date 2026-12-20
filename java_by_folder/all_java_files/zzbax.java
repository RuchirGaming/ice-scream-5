package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.ironsource.sdk.constants.Constants;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
abstract class zzbax<T> {
    private static final zzbce zza;

    static {
        zzbce zzbccVar = null;
        try {
            Object objNewInstance = zzbaw.class.getClassLoader().loadClass("com.google.android.gms.ads.internal.ClientApi").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            if (objNewInstance instanceof IBinder) {
                IBinder iBinder = (IBinder) objNewInstance;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IClientApi");
                    zzbccVar = iInterfaceQueryLocalInterface instanceof zzbce ? (zzbce) iInterfaceQueryLocalInterface : new zzbcc(iBinder);
                }
            } else {
                zzccn.zzi("ClientApi class is not an instance of IBinder.");
            }
        } catch (Exception unused) {
            zzccn.zzi("Failed to instantiate ClientApi class.");
        }
        zza = zzbccVar;
    }

    zzbax() {
    }

    private final T zze() {
        zzbce zzbceVar = zza;
        if (zzbceVar == null) {
            zzccn.zzi("ClientApi class cannot be loaded.");
            return null;
        }
        try {
            return zzc(zzbceVar);
        } catch (RemoteException e) {
            zzccn.zzj("Cannot invoke local loader using ClientApi class.", e);
            return null;
        }
    }

    private final T zzf() {
        try {
            return zzb();
        } catch (RemoteException e) {
            zzccn.zzj("Cannot invoke remote loader.", e);
            return null;
        }
    }

    protected abstract T zza();

    protected abstract T zzb() throws RemoteException;

    protected abstract T zzc(zzbce zzbceVar) throws RemoteException;

    public final T zzd(Context context, boolean z) {
        boolean z2;
        T tZze;
        if (!z) {
            zzbay.zza();
            if (!zzccg.zzn(context, 12451000)) {
                zzccn.zzd("Google Play Services is not available.");
                z = true;
            }
        }
        boolean z3 = false;
        boolean z4 = z | (!(DynamiteModule.getLocalVersion(context, ModuleDescriptor.MODULE_ID) <= DynamiteModule.getRemoteVersion(context, ModuleDescriptor.MODULE_ID)));
        zzbfq.zza(context);
        if (zzbgz.zza.zze().booleanValue()) {
            z2 = false;
        } else if (zzbgz.zzb.zze().booleanValue()) {
            z2 = true;
            z3 = true;
        } else {
            z3 = z4;
            z2 = false;
        }
        if (z3) {
            tZze = zze();
            if (tZze == null && !z2) {
                tZze = zzf();
            }
        } else {
            T tZzf = zzf();
            if (tZzf == null) {
                if (zzbay.zze().nextInt(zzbhj.zza.zze().intValue()) == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putString(Constants.ParametersKeys.ACTION, "dynamite_load");
                    bundle.putInt("is_missing", 1);
                    zzbay.zza().zze(context, zzbay.zzd().zza, "gmob-apps", bundle, true);
                }
            }
            tZze = tZzf == null ? zze() : tZzf;
        }
        return tZze == null ? zza() : tZze;
    }
}
