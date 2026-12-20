package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzbtn extends zzhr implements zzbto {
    public zzbtn() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzhr
    protected final boolean zzbK(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            zze(parcel.readString());
        } else if (i == 2) {
            zzf(parcel.readString());
        } else {
            if (i != 3) {
                return false;
            }
            zzg((zzazm) zzhs.zzc(parcel, zzazm.CREATOR));
        }
        parcel2.writeNoException();
        return true;
    }
}
