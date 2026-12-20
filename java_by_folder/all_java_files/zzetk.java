package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.NativeAdOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzetk {
    public final zzbey zza;
    public final zzbnv zzb;
    public final zzefe zzc;
    public final zzazs zzd;
    public final zzazx zze;
    public final String zzf;
    public final ArrayList<String> zzg;
    public final ArrayList<String> zzh;
    public final zzbhy zzi;
    public final zzbad zzj;
    public final int zzk;
    public final AdManagerAdViewOptions zzl;
    public final PublisherAdViewOptions zzm;
    public final zzbcb zzn;
    public final zzeta zzo;
    public final boolean zzp;
    public final zzbcf zzq;

    /* synthetic */ zzetk(zzetj zzetjVar, zzeti zzetiVar) {
        this.zze = zzetjVar.zzb;
        this.zzf = zzetjVar.zzc;
        this.zzq = zzetjVar.zzr;
        int i = zzetjVar.zza.zza;
        long j = zzetjVar.zza.zzb;
        Bundle bundle = zzetjVar.zza.zzc;
        int i2 = zzetjVar.zza.zzd;
        List<String> list = zzetjVar.zza.zze;
        boolean z = zzetjVar.zza.zzf;
        int i3 = zzetjVar.zza.zzg;
        boolean z2 = true;
        if (!zzetjVar.zza.zzh && !zzetjVar.zze) {
            z2 = false;
        }
        this.zzd = new zzazs(i, j, bundle, i2, list, z, i3, z2, zzetjVar.zza.zzi, zzetjVar.zza.zzj, zzetjVar.zza.zzk, zzetjVar.zza.zzl, zzetjVar.zza.zzm, zzetjVar.zza.zzn, zzetjVar.zza.zzo, zzetjVar.zza.zzp, zzetjVar.zza.zzq, zzetjVar.zza.zzr, zzetjVar.zza.zzs, zzetjVar.zza.zzt, zzetjVar.zza.zzu, zzetjVar.zza.zzv, com.google.android.gms.ads.internal.util.zzr.zza(zzetjVar.zza.zzw), zzetjVar.zza.zzx);
        this.zza = zzetjVar.zzd != null ? zzetjVar.zzd : zzetjVar.zzh != null ? zzetjVar.zzh.zzf : null;
        this.zzg = zzetjVar.zzf;
        this.zzh = zzetjVar.zzg;
        this.zzi = zzetjVar.zzf == null ? null : zzetjVar.zzh == null ? new zzbhy(new NativeAdOptions.Builder().build()) : zzetjVar.zzh;
        this.zzj = zzetjVar.zzi;
        this.zzk = zzetjVar.zzm;
        this.zzl = zzetjVar.zzj;
        this.zzm = zzetjVar.zzk;
        this.zzn = zzetjVar.zzl;
        this.zzb = zzetjVar.zzn;
        this.zzo = new zzeta(zzetjVar.zzo, null);
        this.zzp = zzetjVar.zzp;
        this.zzc = zzetjVar.zzq;
    }

    public final zzbjx zza() {
        PublisherAdViewOptions publisherAdViewOptions = this.zzm;
        if (publisherAdViewOptions == null && this.zzl == null) {
            return null;
        }
        return publisherAdViewOptions != null ? publisherAdViewOptions.zzc() : this.zzl.zza();
    }
}
