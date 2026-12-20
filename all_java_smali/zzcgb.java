package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcgb extends zzcel implements zzaqt, zzaor, zzasd, zzakq, zzajg {
    public static final /* synthetic */ int zzc = 0;
    private final Context zzd;
    private final zzajy zzf;
    private final zzcet zzi;
    private zzajj zzj;
    private ByteBuffer zzk;
    private boolean zzl;
    private final WeakReference<zzceu> zzm;
    private zzcek zzn;
    private int zzo;
    private int zzp;
    private long zzq;
    private final String zzr;
    private final int zzs;
    private final ArrayList<zzaqn> zzt;
    private volatile zzcfq zzu;
    private final Set<WeakReference<zzcfn>> zzv = new HashSet();
    private final zzcfr zze = new zzcfr();
    private final zzajy zzg = new zzald(zzanp.zza, null, true, com.google.android.gms.ads.internal.util.zzr.zza, this);
    private final zzapv zzh = new zzapr(null);

    public zzcgb(Context context, zzcet zzcetVar, zzceu zzceuVar) {
        this.zzd = context;
        this.zzi = zzcetVar;
        this.zzm = new WeakReference<>(zzceuVar);
        this.zzf = new zzars(this.zzd, zzanp.zza, 0L, com.google.android.gms.ads.internal.util.zzr.zza, this, -1);
        if (com.google.android.gms.ads.internal.util.zze.zzc()) {
            String strValueOf = String.valueOf(this);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 34);
            sb.append("ForkedExoPlayerAdapter initialize ");
            sb.append(strValueOf);
            com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
        }
        zza.incrementAndGet();
        zzajj zzajjVarZza = zzajk.zza(new zzajy[]{this.zzg, this.zzf}, this.zzh, this.zze);
        this.zzj = zzajjVarZza;
        zzajjVarZza.zza(this);
        this.zzo = 0;
        this.zzq = 0L;
        this.zzp = 0;
        this.zzt = new ArrayList<>();
        this.zzu = null;
        this.zzr = (zzceuVar == null || zzceuVar.zzn() == null) ? "" : zzceuVar.zzn();
        this.zzs = zzceuVar != null ? zzceuVar.zzp() : 0;
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzn)).booleanValue()) {
            this.zzj.zzo();
        }
        if (zzceuVar != null && zzceuVar.zzD() > 0) {
            this.zzj.zzp(zzceuVar.zzD());
        }
        if (zzceuVar == null || zzceuVar.zzE() <= 0) {
            return;
        }
        this.zzj.zzq(zzceuVar.zzE());
    }

    private final boolean zzY() {
        return this.zzu != null && this.zzu.zzf();
    }

    public final void finalize() throws Throwable {
        zza.decrementAndGet();
        if (com.google.android.gms.ads.internal.util.zze.zzc()) {
            String strValueOf = String.valueOf(this);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 32);
            sb.append("ForkedExoPlayerAdapter finalize ");
            sb.append(strValueOf);
            com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final boolean zzA() {
        return this.zzj != null;
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final int zzB() {
        return this.zzj.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final long zzC() {
        return this.zzj.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final boolean zzD() {
        return this.zzj.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final void zzE(boolean z) {
        this.zzj.zze(z);
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final void zzF(int i) {
        this.zze.zzg(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final void zzG(int i) {
        this.zze.zzh(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final long zzH() {
        return this.zzj.zzl();
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final long zzI() {
        if (zzY()) {
            return 0L;
        }
        return this.zzo;
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final long zzJ() {
        if (zzY() && this.zzu.zzg()) {
            return Math.min(this.zzo, this.zzu.zzi());
        }
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final long zzK() {
        if (zzY()) {
            return this.zzu.zzj();
        }
        while (!this.zzt.isEmpty()) {
            long j = this.zzq;
            Map<String, List<String>> mapZze = this.zzt.remove(0).zze();
            long j2 = 0;
            if (mapZze != null) {
                for (Map.Entry<String, List<String>> entry : mapZze.entrySet()) {
                    if (entry != null) {
                        try {
                            if (entry.getKey() != null && zzfea.zza("content-length", entry.getKey()) && entry.getValue() != null && entry.getValue().get(0) != null) {
                                j2 = Long.parseLong(entry.getValue().get(0));
                                break;
                            }
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
            }
            this.zzq = j + j2;
        }
        return this.zzq;
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final int zzL() {
        return this.zzp;
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final void zzM(boolean z) {
        if (this.zzj != null) {
            for (int i = 0; i < 2; i++) {
                this.zzh.zzc(i, !z);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final long zzN() {
        return this.zzj.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final long zzO() {
        return this.zzo;
    }

    @Override // com.google.android.gms.internal.ads.zzaqt
    /* JADX INFO: renamed from: zzR, reason: merged with bridge method [inline-methods] */
    public final void zzj(zzaqe zzaqeVar, zzaqg zzaqgVar) {
        if (zzaqeVar instanceof zzaqn) {
            this.zzt.add((zzaqn) zzaqeVar);
            return;
        }
        if (zzaqeVar instanceof zzcfq) {
            this.zzu = (zzcfq) zzaqeVar;
            final zzceu zzceuVar = this.zzm.get();
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzbj)).booleanValue() && zzceuVar != null && this.zzu.zze()) {
                final HashMap map = new HashMap();
                map.put("gcacheHit", String.valueOf(this.zzu.zzg()));
                map.put("gcacheDownloaded", String.valueOf(this.zzu.zzh()));
                com.google.android.gms.ads.internal.util.zzr.zza.post(new Runnable(zzceuVar, map) { // from class: com.google.android.gms.internal.ads.zzcfs
                    private final zzceu zza;
                    private final Map zzb;

                    {
                        this.zza = zzceuVar;
                        this.zzb = map;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        zzceu zzceuVar2 = this.zza;
                        Map<String, ?> map2 = this.zzb;
                        int i = zzcgb.zzc;
                        zzceuVar2.zze("onGcacheInfoEvent", map2);
                    }
                });
            }
        }
    }

    public final void zzS(zzaqe zzaqeVar, int i) {
        this.zzo += i;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0047  */
    /* JADX WARN: Code duplicated, block: B:15:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x009b  */
    /* JADX WARN: Code duplicated, block: B:31:0x009e  */
    final zzaow zzT(Uri uri, final String str) {
        final zzaqd zzaqdVar;
        zzaqd zzaqdVar2;
        zzalw zzalwVar;
        if (!this.zzl || this.zzk.limit() <= 0) {
            final boolean z = true;
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzbm)).booleanValue()) {
                if (!((Boolean) zzbba.zzc().zzb(zzbfq.zzbj)).booleanValue()) {
                    if (this.zzi.zzj) {
                        z = false;
                    }
                }
            } else if (this.zzi.zzj) {
                z = false;
            }
            zzaqdVar = this.zzi.zzi > 0 ? new zzaqd(this, str, z) { // from class: com.google.android.gms.internal.ads.zzcfu
                private final zzcgb zza;
                private final String zzb;
                private final boolean zzc;

                {
                    this.zza = this;
                    this.zzb = str;
                    this.zzc = z;
                }

                @Override // com.google.android.gms.internal.ads.zzaqd
                public final zzaqe zza() {
                    return this.zza.zzX(this.zzb, this.zzc);
                }
            } : new zzaqd(this, str, z) { // from class: com.google.android.gms.internal.ads.zzcfv
                private final zzcgb zza;
                private final String zzb;
                private final boolean zzc;

                {
                    this.zza = this;
                    this.zzb = str;
                    this.zzc = z;
                }

                @Override // com.google.android.gms.internal.ads.zzaqd
                public final zzaqe zza() {
                    return this.zza.zzW(this.zzb, this.zzc);
                }
            };
            if (this.zzi.zzj) {
                zzaqdVar = new zzaqd(this, zzaqdVar) { // from class: com.google.android.gms.internal.ads.zzcfw
                    private final zzcgb zza;
                    private final zzaqd zzb;

                    {
                        this.zza = this;
                        this.zzb = zzaqdVar;
                    }

                    @Override // com.google.android.gms.internal.ads.zzaqd
                    public final zzaqe zza() {
                        return this.zza.zzU(this.zzb);
                    }
                };
            }
            ByteBuffer byteBuffer = this.zzk;
            if (byteBuffer != null && byteBuffer.limit() > 0) {
                final byte[] bArr = new byte[this.zzk.limit()];
                this.zzk.get(bArr);
                zzaqdVar2 = new zzaqd(zzaqdVar, bArr) { // from class: com.google.android.gms.internal.ads.zzcfx
                    private final zzaqd zza;
                    private final byte[] zzb;

                    {
                        this.zza = zzaqdVar;
                        this.zzb = bArr;
                    }

                    @Override // com.google.android.gms.internal.ads.zzaqd
                    public final zzaqe zza() {
                        zzaqd zzaqdVar3 = this.zza;
                        byte[] bArr2 = this.zzb;
                        int i = zzcgb.zzc;
                        return new zzcgc(new zzaqc(bArr2), bArr2.length, zzaqdVar3.zza());
                    }
                };
            }
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzm)).booleanValue()) {
                zzalwVar = zzcfy.zza;
            } else {
                zzalwVar = zzcfz.zza;
            }
            return new zzaos(uri, zzaqdVar2, zzalwVar, this.zzi.zzk, com.google.android.gms.ads.internal.util.zzr.zza, this, null, this.zzi.zzg);
        }
        final byte[] bArr2 = new byte[this.zzk.limit()];
        this.zzk.get(bArr2);
        zzaqdVar = new zzaqd(bArr2) { // from class: com.google.android.gms.internal.ads.zzcft
            private final byte[] zza;

            {
                this.zza = bArr2;
            }

            @Override // com.google.android.gms.internal.ads.zzaqd
            public final zzaqe zza() {
                return new zzaqc(this.zza);
            }
        };
        zzaqdVar2 = zzaqdVar;
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzm)).booleanValue()) {
            zzalwVar = zzcfy.zza;
        } else {
            zzalwVar = zzcfz.zza;
        }
        return new zzaos(uri, zzaqdVar2, zzalwVar, this.zzi.zzk, com.google.android.gms.ads.internal.util.zzr.zza, this, null, this.zzi.zzg);
    }

    final /* synthetic */ zzaqe zzU(zzaqd zzaqdVar) {
        return new zzcfq(this.zzd, zzaqdVar.zza(), this.zzr, this.zzs, this, new zzcfp(this) { // from class: com.google.android.gms.internal.ads.zzcga
            private final zzcgb zza;

            {
                this.zza = this;
            }

            @Override // com.google.android.gms.internal.ads.zzcfp
            public final void zza(boolean z, long j) {
                this.zza.zzV(z, j);
            }
        });
    }

    final /* synthetic */ void zzV(boolean z, long j) {
        zzcek zzcekVar = this.zzn;
        if (zzcekVar != null) {
            zzcekVar.zzr(z, j);
        }
    }

    final /* synthetic */ zzaqe zzW(String str, boolean z) {
        zzcgb zzcgbVar = true != z ? null : this;
        zzcet zzcetVar = this.zzi;
        return new zzaqi(str, null, zzcgbVar, zzcetVar.zzd, zzcetVar.zzf, true, null);
    }

    final /* synthetic */ zzaqe zzX(String str, boolean z) {
        zzcgb zzcgbVar = true != z ? null : this;
        zzcet zzcetVar = this.zzi;
        zzcfn zzcfnVar = new zzcfn(str, zzcgbVar, zzcetVar.zzd, zzcetVar.zzf, zzcetVar.zzi);
        this.zzv.add(new WeakReference<>(zzcfnVar));
        return zzcfnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzajg
    public final void zza(zzake zzakeVar, Object obj) {
    }

    @Override // com.google.android.gms.internal.ads.zzajg
    public final void zzb(zzapl zzaplVar, zzapx zzapxVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzajg
    public final void zzc(boolean z) {
    }

    @Override // com.google.android.gms.internal.ads.zzajg
    public final void zzd(boolean z, int i) {
        zzcek zzcekVar = this.zzn;
        if (zzcekVar != null) {
            zzcekVar.zzs(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajg
    public final void zze(zzajf zzajfVar) {
        zzcek zzcekVar = this.zzn;
        if (zzcekVar != null) {
            zzcekVar.zzu("onPlayerError", zzajfVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajg
    public final void zzf() {
    }

    @Override // com.google.android.gms.internal.ads.zzajg
    public final void zzg(zzajx zzajxVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzakq
    public final void zzh(zzajt zzajtVar) {
        zzceu zzceuVar = this.zzm.get();
        if (!((Boolean) zzbba.zzc().zzb(zzbfq.zzbj)).booleanValue() || zzceuVar == null || zzajtVar == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("audioMime", zzajtVar.zze);
        map.put("audioSampleMime", zzajtVar.zzf);
        map.put("audioCodec", zzajtVar.zzc);
        zzceuVar.zze("onMetadataEvent", map);
    }

    @Override // com.google.android.gms.internal.ads.zzaor
    public final void zzi(IOException iOException) {
        zzcek zzcekVar = this.zzn;
        if (zzcekVar != null) {
            if (this.zzi.zzl) {
                zzcekVar.zzv("onLoadException", iOException);
            } else {
                zzcekVar.zzu("onLoadError", iOException);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqt
    public final /* bridge */ /* synthetic */ void zzk(Object obj, int i) {
        this.zzo += i;
    }

    @Override // com.google.android.gms.internal.ads.zzasd
    public final void zzl(zzajt zzajtVar) {
        zzceu zzceuVar = this.zzm.get();
        if (!((Boolean) zzbba.zzc().zzb(zzbfq.zzbj)).booleanValue() || zzceuVar == null || zzajtVar == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("frameRate", String.valueOf(zzajtVar.zzl));
        map.put("bitRate", String.valueOf(zzajtVar.zzb));
        int i = zzajtVar.zzj;
        int i2 = zzajtVar.zzk;
        StringBuilder sb = new StringBuilder(23);
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        map.put("resolution", sb.toString());
        map.put("videoMime", zzajtVar.zze);
        map.put("videoSampleMime", zzajtVar.zzf);
        map.put("videoCodec", zzajtVar.zzc);
        zzceuVar.zze("onMetadataEvent", map);
    }

    @Override // com.google.android.gms.internal.ads.zzasd
    public final void zzm(int i, long j) {
        this.zzp += i;
    }

    @Override // com.google.android.gms.internal.ads.zzasd
    public final void zzn(int i, int i2, int i3, float f) {
        zzcek zzcekVar = this.zzn;
        if (zzcekVar != null) {
            zzcekVar.zzt(i, i2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzasd
    public final void zzo(Surface surface) {
        zzcek zzcekVar = this.zzn;
        if (zzcekVar != null) {
            zzcekVar.zzC();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final void zzp(Uri[] uriArr, String str) {
        zzq(uriArr, str, ByteBuffer.allocate(0), false);
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final void zzr(zzcek zzcekVar) {
        this.zzn = zzcekVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final void zzs() {
        zzajj zzajjVar = this.zzj;
        if (zzajjVar != null) {
            zzajjVar.zzb(this);
            this.zzj.zzi();
            this.zzj = null;
            zzb.decrementAndGet();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final void zzt(Surface surface, boolean z) {
        if (this.zzj == null) {
            return;
        }
        zzaji zzajiVar = new zzaji(this.zzf, 1, surface);
        if (z) {
            this.zzj.zzk(zzajiVar);
        } else {
            this.zzj.zzj(zzajiVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final void zzu(float f, boolean z) {
        if (this.zzj == null) {
            return;
        }
        zzaji zzajiVar = new zzaji(this.zzg, 2, Float.valueOf(f));
        if (z) {
            this.zzj.zzk(zzajiVar);
        } else {
            this.zzj.zzj(zzajiVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final void zzv() {
        this.zzj.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final void zzw(long j) {
        this.zzj.zzg(j);
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final void zzx(int i) {
        this.zze.zzi(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final void zzy(int i) {
        this.zze.zzj(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final void zzz(int i) {
        Iterator<WeakReference<zzcfn>> it = this.zzv.iterator();
        while (it.hasNext()) {
            zzcfn zzcfnVar = it.next().get();
            if (zzcfnVar != null) {
                zzcfnVar.zzf(i);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcel
    public final void zzq(Uri[] uriArr, String str, ByteBuffer byteBuffer, boolean z) {
        zzaow zzapaVar;
        if (this.zzj == null) {
            return;
        }
        this.zzk = byteBuffer;
        this.zzl = z;
        int length = uriArr.length;
        if (length == 1) {
            zzapaVar = zzT(uriArr[0], str);
        } else {
            zzaow[] zzaowVarArr = new zzaow[length];
            for (int i = 0; i < uriArr.length; i++) {
                zzaowVarArr[i] = zzT(uriArr[i], str);
            }
            zzapaVar = new zzapa(zzaowVarArr);
        }
        this.zzj.zzd(zzapaVar);
        zzb.incrementAndGet();
    }
}
