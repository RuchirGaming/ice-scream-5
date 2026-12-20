package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import com.google.android.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zznv extends zzwz implements zzago {
    private final Context zzb;
    private final zzms zzc;
    private final zzmz zzd;
    private int zze;
    private boolean zzf;
    private zzjq zzg;
    private long zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private zzlf zzl;

    public zznv(Context context, zzwu zzwuVar, zzxb zzxbVar, boolean z, Handler handler, zzmt zzmtVar, zzmz zzmzVar) {
        super(1, zzwuVar, zzxbVar, false, 44100.0f);
        this.zzb = context.getApplicationContext();
        this.zzd = zzmzVar;
        this.zzc = new zzms(handler, zzmtVar);
        zzmzVar.zza(new zznu(this, null));
    }

    private final void zzaA() {
        long jZzd = this.zzd.zzd(zzM());
        if (jZzd != Long.MIN_VALUE) {
            if (!this.zzj) {
                jZzd = Math.max(this.zzh, jZzd);
            }
            this.zzh = jZzd;
            this.zzj = false;
        }
    }

    private final int zzaz(zzwx zzwxVar, zzjq zzjqVar) {
        if (!"OMX.google.raw.decoder".equals(zzwxVar.zza) || zzaht.zza >= 24 || (zzaht.zza == 23 && zzaht.zzW(this.zzb))) {
            return zzjqVar.zzm;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzwz, com.google.android.gms.internal.ads.zzhv
    protected final void zzA() {
        try {
            super.zzA();
            if (this.zzk) {
            }
        } finally {
            if (this.zzk) {
                this.zzk = false;
                this.zzd.zzw();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlg, com.google.android.gms.internal.ads.zzlh
    public final String zzJ() {
        return "MediaCodecAudioRenderer";
    }

    @Override // com.google.android.gms.internal.ads.zzwz, com.google.android.gms.internal.ads.zzlg
    public final boolean zzL() {
        return this.zzd.zzk() || super.zzL();
    }

    @Override // com.google.android.gms.internal.ads.zzwz, com.google.android.gms.internal.ads.zzlg
    public final boolean zzM() {
        return super.zzM() && this.zzd.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final int zzO(zzxb zzxbVar, zzjq zzjqVar) throws zzxi {
        if (!zzags.zza(zzjqVar.zzl)) {
            return 0;
        }
        int i = zzaht.zza >= 21 ? 32 : 0;
        Class cls = zzjqVar.zzE;
        boolean zZzax = zzax(zzjqVar);
        if (zZzax && this.zzd.zzb(zzjqVar) && (cls == null || zzxn.zza() != null)) {
            return i | 12;
        }
        if ((MimeTypes.AUDIO_RAW.equals(zzjqVar.zzl) && !this.zzd.zzb(zzjqVar)) || !this.zzd.zzb(zzaht.zzM(2, zzjqVar.zzy, zzjqVar.zzz))) {
            return 1;
        }
        List<zzwx> listZzP = zzP(zzxbVar, zzjqVar, false);
        if (listZzP.isEmpty()) {
            return 1;
        }
        if (!zZzax) {
            return 2;
        }
        zzwx zzwxVar = listZzP.get(0);
        boolean zZzc = zzwxVar.zzc(zzjqVar);
        int i2 = 8;
        if (zZzc && zzwxVar.zzd(zzjqVar)) {
            i2 = 16;
        }
        return (true != zZzc ? 3 : 4) | i2 | i;
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final List<zzwx> zzP(zzxb zzxbVar, zzjq zzjqVar, boolean z) throws zzxi {
        zzwx zzwxVarZza;
        String str = zzjqVar.zzl;
        if (str == null) {
            return Collections.emptyList();
        }
        if (this.zzd.zzb(zzjqVar) && (zzwxVarZza = zzxn.zza()) != null) {
            return Collections.singletonList(zzwxVarZza);
        }
        List<zzwx> listZzd = zzxn.zzd(zzxn.zzc(str, false, false), zzjqVar);
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(str)) {
            ArrayList arrayList = new ArrayList(listZzd);
            arrayList.addAll(zzxn.zzc(MimeTypes.AUDIO_E_AC3, false, false));
            listZzd = arrayList;
        }
        return Collections.unmodifiableList(listZzd);
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final boolean zzQ(zzjq zzjqVar) {
        return this.zzd.zzb(zzjqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final zzom zzR(zzwx zzwxVar, zzjq zzjqVar, zzjq zzjqVar2) {
        int i;
        int i2;
        zzom zzomVarZze = zzwxVar.zze(zzjqVar, zzjqVar2);
        int i3 = zzomVarZze.zze;
        if (zzaz(zzwxVar, zzjqVar2) > this.zze) {
            i3 |= 64;
        }
        String str = zzwxVar.zza;
        if (i3 != 0) {
            i2 = i3;
            i = 0;
        } else {
            i = zzomVarZze.zzd;
            i2 = 0;
        }
        return new zzom(str, zzjqVar, zzjqVar2, i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final float zzS(float f, zzjq zzjqVar, zzjq[] zzjqVarArr) {
        int iMax = -1;
        for (zzjq zzjqVar2 : zzjqVarArr) {
            int i = zzjqVar2.zzz;
            if (i != -1) {
                iMax = Math.max(iMax, i);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f;
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final void zzT(String str, long j, long j2) {
        this.zzc.zzb(str, j, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final void zzU(String str) {
        this.zzc.zzf(str);
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final void zzV(Exception exc) {
        zzagm.zzb("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.zzc.zzj(exc);
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final zzom zzW(zzjr zzjrVar) throws zzid {
        zzom zzomVarZzW = super.zzW(zzjrVar);
        this.zzc.zzc(zzjrVar.zza, zzomVarZzW);
        return zzomVarZzW;
    }

    protected final void zzY() {
        this.zzj = true;
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final void zzZ(zzol zzolVar) {
        if (!this.zzi || zzolVar.zzb()) {
            return;
        }
        if (Math.abs(zzolVar.zzd - this.zzh) > 500000) {
            this.zzh = zzolVar.zzd;
        }
        this.zzi = false;
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final void zzaa() {
        this.zzd.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final void zzae(zzwx zzwxVar, zzxr zzxrVar, zzjq zzjqVar, MediaCrypto mediaCrypto, float f) {
        zzjq[] zzjqVarArrZzC = zzC();
        int iZzaz = zzaz(zzwxVar, zzjqVar);
        if (zzjqVarArrZzC.length != 1) {
            for (zzjq zzjqVar2 : zzjqVarArrZzC) {
                if (zzwxVar.zze(zzjqVar, zzjqVar2).zzd != 0) {
                    iZzaz = Math.max(iZzaz, zzaz(zzwxVar, zzjqVar2));
                }
            }
        }
        this.zze = iZzaz;
        this.zzf = zzaht.zza < 24 && "OMX.SEC.aac.dec".equals(zzwxVar.zza) && "samsung".equals(zzaht.zzc) && (zzaht.zzb.startsWith("zeroflte") || zzaht.zzb.startsWith("herolte") || zzaht.zzb.startsWith("heroqlte"));
        String str = zzwxVar.zzc;
        int i = this.zze;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", zzjqVar.zzy);
        mediaFormat.setInteger("sample-rate", zzjqVar.zzz);
        zzagp.zza(mediaFormat, zzjqVar.zzn);
        zzagp.zzb(mediaFormat, "max-input-size", i);
        if (zzaht.zza >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f && (zzaht.zza != 23 || (!"ZTE B2017G".equals(zzaht.zzd) && !"AXON 7 mini".equals(zzaht.zzd)))) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (zzaht.zza <= 28 && MimeTypes.AUDIO_AC4.equals(zzjqVar.zzl)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (zzaht.zza >= 24 && this.zzd.zzc(zzaht.zzM(4, zzjqVar.zzy, zzjqVar.zzz)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        zzxrVar.zza(mediaFormat, null, null, 0);
        if (!MimeTypes.AUDIO_RAW.equals(zzwxVar.zzb) || MimeTypes.AUDIO_RAW.equals(zzjqVar.zzl)) {
            zzjqVar = null;
        }
        this.zzg = zzjqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhv, com.google.android.gms.internal.ads.zzlg
    public final zzago zzd() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final long zzg() {
        if (zze() == 2) {
            zzaA();
        }
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzh(zzku zzkuVar) {
        this.zzd.zzl(zzkuVar);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final zzku zzi() {
        return this.zzd.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzhv, com.google.android.gms.internal.ads.zzlc
    public final void zzt(int i, Object obj) throws zzid {
        if (i == 2) {
            this.zzd.zzt(((Float) obj).floatValue());
            return;
        }
        if (i == 3) {
            this.zzd.zzo((zzmd) obj);
            return;
        }
        if (i == 5) {
            this.zzd.zzq((zzne) obj);
            return;
        }
        switch (i) {
            case 101:
                this.zzd.zzn(((Boolean) obj).booleanValue());
                break;
            case 102:
                this.zzd.zzp(((Integer) obj).intValue());
                break;
            case 103:
                this.zzl = (zzlf) obj;
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwz, com.google.android.gms.internal.ads.zzhv
    protected final void zzu(boolean z, boolean z2) throws zzid {
        super.zzu(z, z2);
        this.zzc.zza(this.zza);
        if (zzD().zzb) {
            this.zzd.zzr();
        } else {
            this.zzd.zzs();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwz, com.google.android.gms.internal.ads.zzhv
    protected final void zzw(long j, boolean z) throws zzid {
        super.zzw(j, z);
        this.zzd.zzv();
        this.zzh = j;
        this.zzi = true;
        this.zzj = true;
    }

    @Override // com.google.android.gms.internal.ads.zzhv
    protected final void zzx() {
        this.zzd.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzhv
    protected final void zzy() {
        zzaA();
        this.zzd.zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzwz, com.google.android.gms.internal.ads.zzhv
    protected final void zzz() {
        this.zzk = true;
        try {
            this.zzd.zzv();
            try {
                super.zzz();
            } finally {
                this.zzc.zzg(this.zza);
            }
        } catch (Throwable th) {
            try {
                super.zzz();
                throw th;
            } finally {
                this.zzc.zzg(this.zza);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final void zzab() throws zzid {
        try {
            this.zzd.zzi();
        } catch (zzmy e) {
            throw zzE(e, e.zzb, e.zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final boolean zzaf(long j, long j2, zzxr zzxrVar, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, zzjq zzjqVar) throws zzid {
        if (byteBuffer == null) {
            throw null;
        }
        if (this.zzg != null && (i2 & 2) != 0) {
            if (zzxrVar == null) {
                throw null;
            }
            zzxrVar.zzj(i, false);
            return true;
        }
        if (z) {
            if (zzxrVar != null) {
                zzxrVar.zzj(i, false);
            }
            this.zza.zzf += i3;
            this.zzd.zzg();
            return true;
        }
        try {
            if (!this.zzd.zzh(byteBuffer, j3, i3)) {
                return false;
            }
            if (zzxrVar != null) {
                zzxrVar.zzj(i, false);
            }
            this.zza.zze += i3;
            return true;
        } catch (zzmv e) {
            throw zzE(e, e.zzb, false);
        } catch (zzmy e2) {
            throw zzE(e2, zzjqVar, e2.zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final void zzX(zzjq zzjqVar, MediaFormat mediaFormat) throws zzid {
        int iZzN;
        int i;
        zzjq zzjqVar2 = this.zzg;
        int[] iArr = null;
        if (zzjqVar2 != null) {
            zzjqVar = zzjqVar2;
        } else if (zzay() != null) {
            if (MimeTypes.AUDIO_RAW.equals(zzjqVar.zzl)) {
                iZzN = zzjqVar.zzA;
            } else if (zzaht.zza >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                iZzN = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                iZzN = zzaht.zzN(mediaFormat.getInteger("v-bits-per-sample"));
            } else {
                iZzN = MimeTypes.AUDIO_RAW.equals(zzjqVar.zzl) ? zzjqVar.zzA : 2;
            }
            zzjp zzjpVar = new zzjp();
            zzjpVar.zzj(MimeTypes.AUDIO_RAW);
            zzjpVar.zzy(iZzN);
            zzjpVar.zzz(zzjqVar.zzB);
            zzjpVar.zzA(zzjqVar.zzC);
            zzjpVar.zzw(mediaFormat.getInteger("channel-count"));
            zzjpVar.zzx(mediaFormat.getInteger("sample-rate"));
            zzjq zzjqVarZzD = zzjpVar.zzD();
            if (this.zzf && zzjqVarZzD.zzy == 6 && (i = zzjqVar.zzy) < 6) {
                iArr = new int[i];
                for (int i2 = 0; i2 < zzjqVar.zzy; i2++) {
                    iArr[i2] = i2;
                }
            }
            zzjqVar = zzjqVarZzD;
        }
        try {
            this.zzd.zze(zzjqVar, 0, iArr);
        } catch (zzmu e) {
            throw zzE(e, e.zza, false);
        }
    }
}
