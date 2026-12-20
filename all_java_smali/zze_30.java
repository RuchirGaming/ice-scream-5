package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zze extends zzd implements zzc {
    zze(IBinder iBinder) {
        super(iBinder, "com.android.vending.billing.IInAppBillingService");
    }

    @Override // com.google.android.gms.internal.play_billing.zzc
    public final int zza(int i, String str, String str2) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        Parcel parcelZza2 = zza(1, parcelZza);
        int i2 = parcelZza2.readInt();
        parcelZza2.recycle();
        return i2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzc
    public final Bundle zza(int i, String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(3);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzf.zza(parcelZza, bundle);
        Parcel parcelZza2 = zza(2, parcelZza);
        Bundle bundle2 = (Bundle) zzf.zza(parcelZza2, Bundle.CREATOR);
        parcelZza2.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzc
    public final Bundle zza(int i, String str, String str2, String str3, String str4) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(3);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        parcelZza.writeString(str3);
        parcelZza.writeString(null);
        Parcel parcelZza2 = zza(3, parcelZza);
        Bundle bundle = (Bundle) zzf.zza(parcelZza2, Bundle.CREATOR);
        parcelZza2.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.play_billing.zzc
    public final Bundle zza(int i, String str, String str2, String str3) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(3);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        parcelZza.writeString(str3);
        Parcel parcelZza2 = zza(4, parcelZza);
        Bundle bundle = (Bundle) zzf.zza(parcelZza2, Bundle.CREATOR);
        parcelZza2.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.play_billing.zzc
    public final int zzb(int i, String str, String str2) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(3);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        Parcel parcelZza2 = zza(5, parcelZza);
        int i2 = parcelZza2.readInt();
        parcelZza2.recycle();
        return i2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzc
    public final Bundle zza(int i, String str, List<String> list, String str2, String str3, String str4) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(5);
        parcelZza.writeString(str);
        parcelZza.writeStringList(list);
        parcelZza.writeString(str2);
        parcelZza.writeString(str3);
        parcelZza.writeString(null);
        Parcel parcelZza2 = zza(7, parcelZza);
        Bundle bundle = (Bundle) zzf.zza(parcelZza2, Bundle.CREATOR);
        parcelZza2.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.play_billing.zzc
    public final Bundle zza(int i, String str, String str2, String str3, String str4, Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        parcelZza.writeString(str3);
        parcelZza.writeString(str4);
        zzf.zza(parcelZza, bundle);
        Parcel parcelZza2 = zza(8, parcelZza);
        Bundle bundle2 = (Bundle) zzf.zza(parcelZza2, Bundle.CREATOR);
        parcelZza2.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzc
    public final Bundle zza(int i, String str, String str2, String str3, Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(6);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        parcelZza.writeString(str3);
        zzf.zza(parcelZza, bundle);
        Parcel parcelZza2 = zza(9, parcelZza);
        Bundle bundle2 = (Bundle) zzf.zza(parcelZza2, Bundle.CREATOR);
        parcelZza2.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzc
    public final int zzb(int i, String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(7);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzf.zza(parcelZza, bundle);
        Parcel parcelZza2 = zza(10, parcelZza);
        int i2 = parcelZza2.readInt();
        parcelZza2.recycle();
        return i2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzc
    public final Bundle zzb(int i, String str, String str2, String str3, Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(8);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        parcelZza.writeString(str3);
        zzf.zza(parcelZza, bundle);
        Parcel parcelZza2 = zza(801, parcelZza);
        Bundle bundle2 = (Bundle) zzf.zza(parcelZza2, Bundle.CREATOR);
        parcelZza2.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzc
    public final Bundle zzc(int i, String str, String str2, String str3, Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(9);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        parcelZza.writeString(str3);
        zzf.zza(parcelZza, bundle);
        Parcel parcelZza2 = zza(11, parcelZza);
        Bundle bundle2 = (Bundle) zzf.zza(parcelZza2, Bundle.CREATOR);
        parcelZza2.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzc
    public final Bundle zzc(int i, String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(9);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzf.zza(parcelZza, bundle);
        Parcel parcelZza2 = zza(12, parcelZza);
        Bundle bundle2 = (Bundle) zzf.zza(parcelZza2, Bundle.CREATOR);
        parcelZza2.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzc
    public final Bundle zza(int i, String str, String str2, Bundle bundle, Bundle bundle2) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(10);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzf.zza(parcelZza, bundle);
        zzf.zza(parcelZza, bundle2);
        Parcel parcelZza2 = zza(901, parcelZza);
        Bundle bundle3 = (Bundle) zzf.zza(parcelZza2, Bundle.CREATOR);
        parcelZza2.recycle();
        return bundle3;
    }

    @Override // com.google.android.gms.internal.play_billing.zzc
    public final Bundle zzd(int i, String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(9);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzf.zza(parcelZza, bundle);
        Parcel parcelZza2 = zza(902, parcelZza);
        Bundle bundle2 = (Bundle) zzf.zza(parcelZza2, Bundle.CREATOR);
        parcelZza2.recycle();
        return bundle2;
    }
}
