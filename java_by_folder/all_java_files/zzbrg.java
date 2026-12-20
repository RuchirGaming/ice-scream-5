package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzbrg extends zzhr implements zzbrh {
    public zzbrg() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
    }

    @Override // com.google.android.gms.internal.ads.zzhr
    protected final boolean zzbK(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        zzbrk zzbriVar = null;
        switch (i) {
            case 1:
                IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzazx zzazxVar = (zzazx) zzhs.zzc(parcel, zzazx.CREATOR);
                zzazs zzazsVar = (zzazs) zzhs.zzc(parcel, zzazs.CREATOR);
                String string = parcel.readString();
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbriVar = iInterfaceQueryLocalInterface instanceof zzbrk ? (zzbrk) iInterfaceQueryLocalInterface : new zzbri(strongBinder);
                }
                zze(iObjectWrapperAsInterface, zzazxVar, zzazsVar, string, zzbriVar);
                parcel2.writeNoException();
                return true;
            case 2:
                IObjectWrapper iObjectWrapperZzf = zzf();
                parcel2.writeNoException();
                zzhs.zzf(parcel2, iObjectWrapperZzf);
                return true;
            case 3:
                IObjectWrapper iObjectWrapperAsInterface2 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzazs zzazsVar2 = (zzazs) zzhs.zzc(parcel, zzazs.CREATOR);
                String string2 = parcel.readString();
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbriVar = iInterfaceQueryLocalInterface2 instanceof zzbrk ? (zzbrk) iInterfaceQueryLocalInterface2 : new zzbri(strongBinder2);
                }
                zzg(iObjectWrapperAsInterface2, zzazsVar2, string2, zzbriVar);
                parcel2.writeNoException();
                return true;
            case 4:
                zzh();
                parcel2.writeNoException();
                return true;
            case 5:
                zzi();
                parcel2.writeNoException();
                return true;
            case 6:
                IObjectWrapper iObjectWrapperAsInterface3 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzazx zzazxVar2 = (zzazx) zzhs.zzc(parcel, zzazx.CREATOR);
                zzazs zzazsVar3 = (zzazs) zzhs.zzc(parcel, zzazs.CREATOR);
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbriVar = iInterfaceQueryLocalInterface3 instanceof zzbrk ? (zzbrk) iInterfaceQueryLocalInterface3 : new zzbri(strongBinder3);
                }
                zzj(iObjectWrapperAsInterface3, zzazxVar2, zzazsVar3, string3, string4, zzbriVar);
                parcel2.writeNoException();
                return true;
            case 7:
                IObjectWrapper iObjectWrapperAsInterface4 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzazs zzazsVar4 = (zzazs) zzhs.zzc(parcel, zzazs.CREATOR);
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbriVar = iInterfaceQueryLocalInterface4 instanceof zzbrk ? (zzbrk) iInterfaceQueryLocalInterface4 : new zzbri(strongBinder4);
                }
                zzk(iObjectWrapperAsInterface4, zzazsVar4, string5, string6, zzbriVar);
                parcel2.writeNoException();
                return true;
            case 8:
                zzl();
                parcel2.writeNoException();
                return true;
            case 9:
                zzm();
                parcel2.writeNoException();
                return true;
            case 10:
                zzn(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), (zzazs) zzhs.zzc(parcel, zzazs.CREATOR), parcel.readString(), zzbyf.zzb(parcel.readStrongBinder()), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 11:
                zzo((zzazs) zzhs.zzc(parcel, zzazs.CREATOR), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 12:
                zzp();
                parcel2.writeNoException();
                return true;
            case 13:
                boolean zZzq = zzq();
                parcel2.writeNoException();
                zzhs.zzb(parcel2, zZzq);
                return true;
            case 14:
                IObjectWrapper iObjectWrapperAsInterface5 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzazs zzazsVar5 = (zzazs) zzhs.zzc(parcel, zzazs.CREATOR);
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbriVar = iInterfaceQueryLocalInterface5 instanceof zzbrk ? (zzbrk) iInterfaceQueryLocalInterface5 : new zzbri(strongBinder5);
                }
                zzr(iObjectWrapperAsInterface5, zzazsVar5, string7, string8, zzbriVar, (zzbhy) zzhs.zzc(parcel, zzbhy.CREATOR), parcel.createStringArrayList());
                parcel2.writeNoException();
                return true;
            case 15:
                parcel2.writeNoException();
                zzhs.zzf(parcel2, null);
                return true;
            case 16:
                parcel2.writeNoException();
                zzhs.zzf(parcel2, null);
                return true;
            case 17:
                Bundle bundleZzs = zzs();
                parcel2.writeNoException();
                zzhs.zze(parcel2, bundleZzs);
                return true;
            case 18:
                Bundle bundleZzt = zzt();
                parcel2.writeNoException();
                zzhs.zze(parcel2, bundleZzt);
                return true;
            case 19:
                Bundle bundleZzu = zzu();
                parcel2.writeNoException();
                zzhs.zze(parcel2, bundleZzu);
                return true;
            case 20:
                zzv((zzazs) zzhs.zzc(parcel, zzazs.CREATOR), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 21:
                zzw(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 22:
                parcel2.writeNoException();
                zzhs.zzb(parcel2, false);
                return true;
            case 23:
                zzy(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), zzbyf.zzb(parcel.readStrongBinder()), parcel.createStringArrayList());
                parcel2.writeNoException();
                return true;
            case 24:
                zzbja zzbjaVarZzz = zzz();
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbjaVarZzz);
                return true;
            case 25:
                zzA(zzhs.zza(parcel));
                parcel2.writeNoException();
                return true;
            case 26:
                zzbdj zzbdjVarZzB = zzB();
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbdjVarZzB);
                return true;
            case 27:
                zzbrt zzbrtVarZzC = zzC();
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbrtVarZzC);
                return true;
            case 28:
                IObjectWrapper iObjectWrapperAsInterface6 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzazs zzazsVar6 = (zzazs) zzhs.zzc(parcel, zzazs.CREATOR);
                String string9 = parcel.readString();
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbriVar = iInterfaceQueryLocalInterface6 instanceof zzbrk ? (zzbrk) iInterfaceQueryLocalInterface6 : new zzbri(strongBinder6);
                }
                zzD(iObjectWrapperAsInterface6, zzazsVar6, string9, zzbriVar);
                parcel2.writeNoException();
                return true;
            case 29:
            default:
                return false;
            case 30:
                zzE(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 31:
                zzF(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), zzbnm.zzb(parcel.readStrongBinder()), parcel.createTypedArrayList(zzbnt.CREATOR));
                parcel2.writeNoException();
                return true;
            case 32:
                IObjectWrapper iObjectWrapperAsInterface7 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzazs zzazsVar7 = (zzazs) zzhs.zzc(parcel, zzazs.CREATOR);
                String string10 = parcel.readString();
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbriVar = iInterfaceQueryLocalInterface7 instanceof zzbrk ? (zzbrk) iInterfaceQueryLocalInterface7 : new zzbri(strongBinder7);
                }
                zzG(iObjectWrapperAsInterface7, zzazsVar7, string10, zzbriVar);
                parcel2.writeNoException();
                return true;
            case 33:
                zzbty zzbtyVarZzH = zzH();
                parcel2.writeNoException();
                zzhs.zze(parcel2, zzbtyVarZzH);
                return true;
            case 34:
                zzbty zzbtyVarZzI = zzI();
                parcel2.writeNoException();
                zzhs.zze(parcel2, zzbtyVarZzI);
                return true;
            case 35:
                IObjectWrapper iObjectWrapperAsInterface8 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzazx zzazxVar3 = (zzazx) zzhs.zzc(parcel, zzazx.CREATOR);
                zzazs zzazsVar8 = (zzazs) zzhs.zzc(parcel, zzazs.CREATOR);
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbriVar = iInterfaceQueryLocalInterface8 instanceof zzbrk ? (zzbrk) iInterfaceQueryLocalInterface8 : new zzbri(strongBinder8);
                }
                zzJ(iObjectWrapperAsInterface8, zzazxVar3, zzazsVar8, string11, string12, zzbriVar);
                parcel2.writeNoException();
                return true;
            case 36:
                zzbrn zzbrnVarZzK = zzK();
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbrnVarZzK);
                return true;
            case 37:
                zzL(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
        }
    }
}
