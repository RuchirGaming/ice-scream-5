package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzbcd extends zzhr implements zzbce {
    public zzbcd() {
        super("com.google.android.gms.ads.internal.client.IClientApi");
    }

    @Override // com.google.android.gms.internal.ads.zzhr
    protected final boolean zzbK(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 1:
                zzbbu zzbbuVarZzb = zzb(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), (zzazx) zzhs.zzc(parcel, zzazx.CREATOR), parcel.readString(), zzbrd.zzg(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbbuVarZzb);
                return true;
            case 2:
                zzbbu zzbbuVarZzc = zzc(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), (zzazx) zzhs.zzc(parcel, zzazx.CREATOR), parcel.readString(), zzbrd.zzg(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbbuVarZzc);
                return true;
            case 3:
                zzbbq zzbbqVarZzd = zzd(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), parcel.readString(), zzbrd.zzg(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbbqVarZzd);
                return true;
            case 4:
                IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                parcel2.writeNoException();
                zzhs.zzf(parcel2, null);
                return true;
            case 5:
                zzbio zzbioVarZze = zze(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbioVarZze);
                return true;
            case 6:
                zzbxy zzbxyVarZzf = zzf(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), zzbrd.zzg(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbxyVarZzf);
                return true;
            case 7:
                IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                parcel2.writeNoException();
                zzhs.zzf(parcel2, null);
                return true;
            case 8:
                zzbvo zzbvoVarZzg = zzg(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbvoVarZzg);
                return true;
            case 9:
                zzbcl zzbclVarZzh = zzh(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbclVarZzh);
                return true;
            case 10:
                zzbbu zzbbuVarZzi = zzi(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), (zzazx) zzhs.zzc(parcel, zzazx.CREATOR), parcel.readString(), parcel.readInt());
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbbuVarZzi);
                return true;
            case 11:
                zzbis zzbisVarZzj = zzj(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbisVarZzj);
                return true;
            case 12:
                zzbyo zzbyoVarZzk = zzk(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), parcel.readString(), zzbrd.zzg(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbyoVarZzk);
                return true;
            case 13:
                zzbbu zzbbuVarZzl = zzl(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), (zzazx) zzhs.zzc(parcel, zzazx.CREATOR), parcel.readString(), zzbrd.zzg(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbbuVarZzl);
                return true;
            case 14:
                zzcbj zzcbjVarZzm = zzm(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), zzbrd.zzg(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzcbjVarZzm);
                return true;
            case 15:
                zzbvc zzbvcVarZzn = zzn(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), zzbrd.zzg(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbvcVarZzn);
                return true;
            case 16:
                zzbmn zzbmnVarZzo = zzo(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), zzbrd.zzg(parcel.readStrongBinder()), parcel.readInt(), zzbmj.zzc(parcel.readStrongBinder()));
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbmnVarZzo);
                return true;
            default:
                return false;
        }
    }
}
