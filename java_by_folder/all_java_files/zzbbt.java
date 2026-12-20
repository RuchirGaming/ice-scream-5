package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class zzbbt extends zzhr implements zzbbu {
    public zzbbt() {
        super("com.google.android.gms.ads.internal.client.IAdManager");
    }

    public static zzbbu zzac(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
        return iInterfaceQueryLocalInterface instanceof zzbbu ? (zzbbu) iInterfaceQueryLocalInterface : new zzbbs(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzhr
    protected final boolean zzbK(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        zzbbh zzbbfVar = null;
        zzbci zzbcgVar = null;
        zzbbk zzbbiVar = null;
        zzbdd zzbdbVar = null;
        zzbby zzbbwVar = null;
        zzbcf zzbcfVar = null;
        zzbbe zzbbcVar = null;
        zzbcb zzbbzVar = null;
        switch (i) {
            case 1:
                IObjectWrapper iObjectWrapperZzb = zzb();
                parcel2.writeNoException();
                zzhs.zzf(parcel2, iObjectWrapperZzb);
                return true;
            case 2:
                zzc();
                parcel2.writeNoException();
                return true;
            case 3:
                boolean zZzbS = zzbS();
                parcel2.writeNoException();
                zzhs.zzb(parcel2, zZzbS);
                return true;
            case 4:
                boolean zZze = zze((zzazs) zzhs.zzc(parcel, zzazs.CREATOR));
                parcel2.writeNoException();
                zzhs.zzb(parcel2, zZze);
                return true;
            case 5:
                zzf();
                parcel2.writeNoException();
                return true;
            case 6:
                zzg();
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    zzbbfVar = iInterfaceQueryLocalInterface instanceof zzbbh ? (zzbbh) iInterfaceQueryLocalInterface : new zzbbf(strongBinder);
                }
                zzh(zzbbfVar);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
                    zzbbzVar = iInterfaceQueryLocalInterface2 instanceof zzbcb ? (zzbcb) iInterfaceQueryLocalInterface2 : new zzbbz(strongBinder2);
                }
                zzi(zzbbzVar);
                parcel2.writeNoException();
                return true;
            case 9:
                zzl();
                parcel2.writeNoException();
                return true;
            case 10:
                parcel2.writeNoException();
                return true;
            case 11:
                zzm();
                parcel2.writeNoException();
                return true;
            case 12:
                zzazx zzazxVarZzn = zzn();
                parcel2.writeNoException();
                zzhs.zze(parcel2, zzazxVarZzn);
                return true;
            case 13:
                zzo((zzazx) zzhs.zzc(parcel, zzazx.CREATOR));
                parcel2.writeNoException();
                return true;
            case 14:
                zzp(zzbvu.zzb(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 15:
                zzq(zzbvx.zzb(parcel.readStrongBinder()), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 16:
            case 17:
            case 27:
            case 28:
            default:
                return false;
            case 18:
                String strZzr = zzr();
                parcel2.writeNoException();
                parcel2.writeString(strZzr);
                return true;
            case 19:
                zzx(zzbgk.zzb(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 20:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdClickListener");
                    zzbbcVar = iInterfaceQueryLocalInterface3 instanceof zzbbe ? (zzbbe) iInterfaceQueryLocalInterface3 : new zzbbc(strongBinder3);
                }
                zzy(zzbbcVar);
                parcel2.writeNoException();
                return true;
            case 21:
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
                    zzbcfVar = iInterfaceQueryLocalInterface4 instanceof zzbcf ? (zzbcf) iInterfaceQueryLocalInterface4 : new zzbcf(strongBinder4);
                }
                zzab(zzbcfVar);
                parcel2.writeNoException();
                return true;
            case 22:
                zzz(zzhs.zza(parcel));
                parcel2.writeNoException();
                return true;
            case 23:
                boolean zZzA = zzA();
                parcel2.writeNoException();
                zzhs.zzb(parcel2, zZzA);
                return true;
            case 24:
                zzB(zzbya.zzb(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 25:
                zzC(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 26:
                zzbdj zzbdjVarZzE = zzE();
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbdjVarZzE);
                return true;
            case 29:
                zzF((zzbey) zzhs.zzc(parcel, zzbey.CREATOR));
                parcel2.writeNoException();
                return true;
            case 30:
                zzG((zzbdn) zzhs.zzc(parcel, zzbdn.CREATOR));
                parcel2.writeNoException();
                return true;
            case 31:
                String strZzu = zzu();
                parcel2.writeNoException();
                parcel2.writeString(strZzu);
                return true;
            case 32:
                zzbcb zzbcbVarZzv = zzv();
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbcbVarZzv);
                return true;
            case 33:
                zzbbh zzbbhVarZzw = zzw();
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbbhVarZzw);
                return true;
            case 34:
                zzJ(zzhs.zza(parcel));
                parcel2.writeNoException();
                return true;
            case 35:
                String strZzs = zzs();
                parcel2.writeNoException();
                parcel2.writeString(strZzs);
                return true;
            case 36:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdMetadataListener");
                    zzbbwVar = iInterfaceQueryLocalInterface5 instanceof zzbby ? (zzbby) iInterfaceQueryLocalInterface5 : new zzbbw(strongBinder5);
                }
                zzj(zzbbwVar);
                parcel2.writeNoException();
                return true;
            case 37:
                Bundle bundleZzk = zzk();
                parcel2.writeNoException();
                zzhs.zze(parcel2, bundleZzk);
                return true;
            case 38:
                zzD(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 39:
                zzH((zzbad) zzhs.zzc(parcel, zzbad.CREATOR));
                parcel2.writeNoException();
                return true;
            case 40:
                zzI(zzaud.zze(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 41:
                zzbdg zzbdgVarZzt = zzt();
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbdgVarZzt);
                return true;
            case 42:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
                    zzbdbVar = iInterfaceQueryLocalInterface6 instanceof zzbdd ? (zzbdd) iInterfaceQueryLocalInterface6 : new zzbdb(strongBinder6);
                }
                zzO(zzbdbVar);
                parcel2.writeNoException();
                return true;
            case 43:
                zzazs zzazsVar = (zzazs) zzhs.zzc(parcel, zzazs.CREATOR);
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoadCallback");
                    zzbbiVar = iInterfaceQueryLocalInterface7 instanceof zzbbk ? (zzbbk) iInterfaceQueryLocalInterface7 : new zzbbi(strongBinder7);
                }
                zzP(zzazsVar, zzbbiVar);
                parcel2.writeNoException();
                return true;
            case 44:
                zzQ(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 45:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
                    zzbcgVar = iInterfaceQueryLocalInterface8 instanceof zzbci ? (zzbci) iInterfaceQueryLocalInterface8 : new zzbcg(strongBinder8);
                }
                zzR(zzbcgVar);
                parcel2.writeNoException();
                return true;
        }
    }
}
