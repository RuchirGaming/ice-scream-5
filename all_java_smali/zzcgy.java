package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcgy extends zzcgs implements zzaqt<zzaqe> {
    private String zzd;
    private final zzcet zze;
    private boolean zzf;
    private final zzcgx zzg;
    private final zzcge zzh;
    private ByteBuffer zzi;
    private boolean zzj;
    private final Object zzk;
    private final String zzl;
    private final int zzm;
    private boolean zzn;

    public zzcgy(zzceu zzceuVar, zzcet zzcetVar) {
        super(zzceuVar);
        this.zze = zzcetVar;
        this.zzg = new zzcgx();
        this.zzh = new zzcge();
        this.zzk = new Object();
        this.zzl = zzceuVar != null ? zzceuVar.zzn() : "";
        this.zzm = zzceuVar != null ? zzceuVar.zzp() : 0;
    }

    protected static final String zzs(String str) {
        String strValueOf = String.valueOf(zzccg.zzd(str));
        return strValueOf.length() != 0 ? "cache:".concat(strValueOf) : new String("cache:");
    }

    private final void zzt() {
        int iZza = (int) this.zzg.zza();
        int iZza2 = (int) this.zzh.zza(this.zzi);
        int iPosition = this.zzi.position();
        int iRound = Math.round(iZza2 * (iPosition / iZza));
        boolean z = iRound > 0;
        int iZzP = zzcel.zzP();
        int iZzQ = zzcel.zzQ();
        String str = this.zzd;
        zzi(str, zzs(str), iPosition, iZza, iRound, iZza2, z, iZzP, iZzQ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v11, types: [com.google.android.gms.common.util.Clock] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:? -> B:45:0x013f). Please report as a decompilation issue!!! */
    @Override // com.google.android.gms.internal.ads.zzcgs
    public final boolean zza(String str) throws Throwable {
        this.zzd = str;
        String strZzs = zzs(str);
        int i = 0;
        try {
            String str2 = this.zzb;
            zzcet zzcetVar = this.zze;
            zzaqe zzaqiVar = new zzaqi(str2, null, this, zzcetVar.zzd, zzcetVar.zzf, true, null);
            if (this.zze.zzj) {
                zzaqiVar = new zzcfq(this.zza, zzaqiVar, this.zzl, this.zzm, null, null);
            }
            zzaqiVar.zza(new zzaqg(Uri.parse(str), null, 0L, 0L, -1L, null, 0));
            zzceu zzceuVar = this.zzc.get();
            if (zzceuVar != null) {
                zzceuVar.zzu(strZzs, this);
            }
            String strZzj = com.google.android.gms.ads.internal.zzs.zzj();
            long jCurrentTimeMillis = strZzj.currentTimeMillis();
            long jLongValue = ((Long) zzbba.zzc().zzb(zzbfq.zzt)).longValue();
            long jLongValue2 = ((Long) zzbba.zzc().zzb(zzbfq.zzs)).longValue();
            this.zzi = ByteBuffer.allocate(this.zze.zzc);
            int i2 = 8192;
            byte[] bArr = new byte[8192];
            long j = jCurrentTimeMillis;
            while (true) {
                int iZzb = zzaqiVar.zzb(bArr, i, Math.min(this.zzi.remaining(), i2));
                if (iZzb == -1) {
                    this.zzn = true;
                    zzm(str, strZzs, (int) this.zzh.zza(this.zzi));
                    break;
                }
                synchronized (this.zzk) {
                    try {
                        if (!this.zzf) {
                            try {
                                this.zzi.put(bArr, 0, iZzb);
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        }
                        try {
                            if (this.zzi.remaining() <= 0) {
                                zzt();
                                break;
                            }
                            try {
                                if (this.zzf) {
                                    int iLimit = this.zzi.limit();
                                    StringBuilder sb = new StringBuilder(35);
                                    sb.append("Precache abort at ");
                                    sb.append(iLimit);
                                    sb.append(" bytes");
                                    throw new IOException(sb.toString());
                                }
                                long jCurrentTimeMillis2 = strZzj.currentTimeMillis();
                                if (jCurrentTimeMillis2 - j >= jLongValue) {
                                    zzt();
                                    j = jCurrentTimeMillis2;
                                }
                                if (jCurrentTimeMillis2 - jCurrentTimeMillis > 1000 * jLongValue2) {
                                    StringBuilder sb2 = new StringBuilder(49);
                                    sb2.append("Timeout exceeded. Limit: ");
                                    sb2.append(jLongValue2);
                                    sb2.append(" sec");
                                    throw new IOException(sb2.toString());
                                }
                                strZzs = strZzs;
                                i2 = 8192;
                                i = 0;
                            } catch (Exception e) {
                                e = e;
                                String canonicalName = e.getClass().getCanonicalName();
                                String message = e.getMessage();
                                StringBuilder sb3 = new StringBuilder(String.valueOf(canonicalName).length() + 1 + String.valueOf(message).length());
                                sb3.append(canonicalName);
                                sb3.append(":");
                                sb3.append(message);
                                String string = sb3.toString();
                                StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 34 + String.valueOf(string).length());
                                sb4.append("Failed to preload url ");
                                sb4.append(str);
                                sb4.append(" Exception: ");
                                sb4.append(string);
                                com.google.android.gms.ads.internal.util.zze.zzi(sb4.toString());
                                zzn(str, strZzs, strZzj, string);
                                return false;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            strZzj = "error";
                            String canonicalName2 = e.getClass().getCanonicalName();
                            String message2 = e.getMessage();
                            StringBuilder sb5 = new StringBuilder(String.valueOf(canonicalName2).length() + 1 + String.valueOf(message2).length());
                            sb5.append(canonicalName2);
                            sb5.append(":");
                            sb5.append(message2);
                            String string2 = sb5.toString();
                            StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 34 + String.valueOf(string2).length());
                            sb6.append("Failed to preload url ");
                            sb6.append(str);
                            sb6.append(" Exception: ");
                            sb6.append(string2);
                            com.google.android.gms.ads.internal.util.zze.zzi(sb6.toString());
                            zzn(str, strZzs, strZzj, string2);
                            return false;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
            }
            return true;
        } catch (Exception e3) {
            e = e3;
            strZzs = strZzs;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgs
    public final void zzg() {
        this.zzf = true;
    }

    @Override // com.google.android.gms.internal.ads.zzaqt
    public final /* bridge */ /* synthetic */ void zzj(zzaqe zzaqeVar, zzaqg zzaqgVar) {
        this.zzg.zzb((zzaqi) zzaqeVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaqt
    public final /* bridge */ /* synthetic */ void zzk(zzaqe zzaqeVar, int i) {
    }

    public final String zzp() {
        return this.zzd;
    }

    public final boolean zzq() {
        return this.zzn;
    }

    public final ByteBuffer zzr() {
        synchronized (this.zzk) {
            ByteBuffer byteBuffer = this.zzi;
            if (byteBuffer != null && !this.zzj) {
                byteBuffer.flip();
                this.zzj = true;
            }
            this.zzf = true;
        }
        return this.zzi;
    }
}
