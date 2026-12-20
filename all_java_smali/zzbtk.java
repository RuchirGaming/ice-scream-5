package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzbtk extends zzhr implements zzbtl {
    public zzbtk() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
    }

    public static zzbtl zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
        return iInterfaceQueryLocalInterface instanceof zzbtl ? (zzbtl) iInterfaceQueryLocalInterface : new zzbtj(iBinder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v5, types: [com.google.android.gms.internal.ads.zzbti] */
    /* JADX WARN: Type inference failed for: r11v6, types: [com.google.android.gms.internal.ads.zzbtf] */
    /* JADX WARN: Type inference failed for: r11v7, types: [com.google.android.gms.internal.ads.zzbti] */
    /* JADX WARN: Type inference failed for: r11v9, types: [com.google.android.gms.internal.ads.zzbtf] */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.google.android.gms.internal.ads.zzbtk] */
    /* JADX WARN: Type inference failed for: r5v16, types: [com.google.android.gms.internal.ads.zzbsz] */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.google.android.gms.internal.ads.zzbsz] */
    /* JADX WARN: Type inference failed for: r7v5, types: [com.google.android.gms.internal.ads.zzbtc] */
    @Override // com.google.android.gms.internal.ads.zzhr
    protected final boolean zzbK(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        zzbto zzbtmVar;
        IInterface zzbsxVar = null;
        if (i == 1) {
            IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
            String string = parcel.readString();
            Bundle bundle = (Bundle) zzhs.zzc(parcel, Bundle.CREATOR);
            Bundle bundle2 = (Bundle) zzhs.zzc(parcel, Bundle.CREATOR);
            zzazx zzazxVar = (zzazx) zzhs.zzc(parcel, zzazx.CREATOR);
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                zzbtmVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
                zzbtmVar = iInterfaceQueryLocalInterface instanceof zzbto ? (zzbto) iInterfaceQueryLocalInterface : new zzbtm(strongBinder);
            }
            zze(iObjectWrapperAsInterface, string, bundle, bundle2, zzazxVar, zzbtmVar);
            parcel2.writeNoException();
        } else if (i == 2) {
            zzbty zzbtyVarZzf = zzf();
            parcel2.writeNoException();
            zzhs.zze(parcel2, zzbtyVarZzf);
        } else if (i == 3) {
            zzbty zzbtyVarZzg = zzg();
            parcel2.writeNoException();
            zzhs.zze(parcel2, zzbtyVarZzg);
        } else if (i == 5) {
            zzbdj zzbdjVarZzh = zzh();
            parcel2.writeNoException();
            zzhs.zzf(parcel2, zzbdjVarZzh);
        } else if (i == 10) {
            IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
            parcel2.writeNoException();
        } else if (i != 11) {
            switch (i) {
                case 13:
                    String string2 = parcel.readString();
                    String string3 = parcel.readString();
                    zzazs zzazsVar = (zzazs) zzhs.zzc(parcel, zzazs.CREATOR);
                    IObjectWrapper iObjectWrapperAsInterface2 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    IBinder strongBinder2 = parcel.readStrongBinder();
                    if (strongBinder2 != null) {
                        IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                        zzbsxVar = iInterfaceQueryLocalInterface2 instanceof zzbsz ? (zzbsz) iInterfaceQueryLocalInterface2 : new zzbsx(strongBinder2);
                    }
                    zzi(string2, string3, zzazsVar, iObjectWrapperAsInterface2, zzbsxVar, zzbrj.zzb(parcel.readStrongBinder()), (zzazx) zzhs.zzc(parcel, zzazx.CREATOR));
                    parcel2.writeNoException();
                    break;
                case 14:
                    String string4 = parcel.readString();
                    String string5 = parcel.readString();
                    zzazs zzazsVar2 = (zzazs) zzhs.zzc(parcel, zzazs.CREATOR);
                    IObjectWrapper iObjectWrapperAsInterface3 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    IBinder strongBinder3 = parcel.readStrongBinder();
                    if (strongBinder3 != null) {
                        IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback");
                        zzbsxVar = iInterfaceQueryLocalInterface3 instanceof zzbtc ? (zzbtc) iInterfaceQueryLocalInterface3 : new zzbta(strongBinder3);
                    }
                    zzj(string4, string5, zzazsVar2, iObjectWrapperAsInterface3, zzbsxVar, zzbrj.zzb(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    break;
                case 15:
                    boolean zZzk = zzk(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    zzhs.zzb(parcel2, zZzk);
                    break;
                case 16:
                    String string6 = parcel.readString();
                    String string7 = parcel.readString();
                    zzazs zzazsVar3 = (zzazs) zzhs.zzc(parcel, zzazs.CREATOR);
                    IObjectWrapper iObjectWrapperAsInterface4 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    IBinder strongBinder4 = parcel.readStrongBinder();
                    if (strongBinder4 != null) {
                        IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                        zzbsxVar = iInterfaceQueryLocalInterface4 instanceof zzbti ? (zzbti) iInterfaceQueryLocalInterface4 : new zzbtg(strongBinder4);
                    }
                    zzl(string6, string7, zzazsVar3, iObjectWrapperAsInterface4, zzbsxVar, zzbrj.zzb(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    break;
                case 17:
                    boolean zZzm = zzm(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    zzhs.zzb(parcel2, zZzm);
                    break;
                case 18:
                    String string8 = parcel.readString();
                    String string9 = parcel.readString();
                    zzazs zzazsVar4 = (zzazs) zzhs.zzc(parcel, zzazs.CREATOR);
                    IObjectWrapper iObjectWrapperAsInterface5 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    IBinder strongBinder5 = parcel.readStrongBinder();
                    if (strongBinder5 != null) {
                        IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                        zzbsxVar = iInterfaceQueryLocalInterface5 instanceof zzbtf ? (zzbtf) iInterfaceQueryLocalInterface5 : new zzbtd(strongBinder5);
                    }
                    zzn(string8, string9, zzazsVar4, iObjectWrapperAsInterface5, zzbsxVar, zzbrj.zzb(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    break;
                case 19:
                    zzo(parcel.readString());
                    parcel2.writeNoException();
                    break;
                case 20:
                    String string10 = parcel.readString();
                    String string11 = parcel.readString();
                    zzazs zzazsVar5 = (zzazs) zzhs.zzc(parcel, zzazs.CREATOR);
                    IObjectWrapper iObjectWrapperAsInterface6 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    IBinder strongBinder6 = parcel.readStrongBinder();
                    if (strongBinder6 != null) {
                        IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                        zzbsxVar = iInterfaceQueryLocalInterface6 instanceof zzbti ? (zzbti) iInterfaceQueryLocalInterface6 : new zzbtg(strongBinder6);
                    }
                    zzp(string10, string11, zzazsVar5, iObjectWrapperAsInterface6, zzbsxVar, zzbrj.zzb(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    break;
                case 21:
                    String string12 = parcel.readString();
                    String string13 = parcel.readString();
                    zzazs zzazsVar6 = (zzazs) zzhs.zzc(parcel, zzazs.CREATOR);
                    IObjectWrapper iObjectWrapperAsInterface7 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    IBinder strongBinder7 = parcel.readStrongBinder();
                    if (strongBinder7 != null) {
                        IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                        zzbsxVar = iInterfaceQueryLocalInterface7 instanceof zzbsz ? (zzbsz) iInterfaceQueryLocalInterface7 : new zzbsx(strongBinder7);
                    }
                    zzq(string12, string13, zzazsVar6, iObjectWrapperAsInterface7, zzbsxVar, zzbrj.zzb(parcel.readStrongBinder()), (zzazx) zzhs.zzc(parcel, zzazx.CREATOR));
                    parcel2.writeNoException();
                    break;
                case 22:
                    String string14 = parcel.readString();
                    String string15 = parcel.readString();
                    zzazs zzazsVar7 = (zzazs) zzhs.zzc(parcel, zzazs.CREATOR);
                    IObjectWrapper iObjectWrapperAsInterface8 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    IBinder strongBinder8 = parcel.readStrongBinder();
                    if (strongBinder8 != null) {
                        IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                        zzbsxVar = iInterfaceQueryLocalInterface8 instanceof zzbtf ? (zzbtf) iInterfaceQueryLocalInterface8 : new zzbtd(strongBinder8);
                    }
                    zzr(string14, string15, zzazsVar7, iObjectWrapperAsInterface8, zzbsxVar, zzbrj.zzb(parcel.readStrongBinder()), (zzbhy) zzhs.zzc(parcel, zzbhy.CREATOR));
                    parcel2.writeNoException();
                    break;
                default:
                    return false;
            }
        } else {
            parcel.createStringArray();
            parcel2.writeNoException();
        }
        return true;
    }
}
