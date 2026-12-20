package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzib implements zzago {
    private final zzahk zza;
    private final zzia zzb;
    private zzlg zzc;
    private zzago zzd;
    private boolean zze = true;
    private boolean zzf;

    public zzib(zzia zziaVar, zzaft zzaftVar) {
        this.zzb = zziaVar;
        this.zza = new zzahk(zzaftVar);
    }

    public final void zza() {
        this.zzf = true;
        this.zza.zza();
    }

    public final void zzb() {
        this.zzf = false;
        this.zza.zzb();
    }

    public final void zzc(long j) {
        this.zza.zzc(j);
    }

    public final void zzd(zzlg zzlgVar) throws zzid {
        zzago zzagoVar;
        zzago zzagoVarZzd = zzlgVar.zzd();
        if (zzagoVarZzd == null || zzagoVarZzd == (zzagoVar = this.zzd)) {
            return;
        }
        if (zzagoVar != null) {
            throw zzid.zzd(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
        this.zzd = zzagoVarZzd;
        this.zzc = zzlgVar;
        zzagoVarZzd.zzh(this.zza.zzi());
    }

    public final void zze(zzlg zzlgVar) {
        if (zzlgVar == this.zzc) {
            this.zzd = null;
            this.zzc = null;
            this.zze = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    public final long zzf(boolean z) {
        zzku zzkuVarZzi;
        zzlg zzlgVar = this.zzc;
        if (zzlgVar == null || zzlgVar.zzM() || (!this.zzc.zzL() && (z || this.zzc.zzj()))) {
            this.zze = true;
            if (this.zzf) {
                this.zza.zza();
            }
        } else {
            zzago zzagoVar = this.zzd;
            if (zzagoVar == null) {
                throw null;
            }
            long jZzg = zzagoVar.zzg();
            if (!this.zze) {
                this.zza.zzc(jZzg);
                zzkuVarZzi = zzagoVar.zzi();
                if (!zzkuVarZzi.equals(this.zza.zzi())) {
                    this.zza.zzh(zzkuVarZzi);
                    this.zzb.zza(zzkuVarZzi);
                }
            } else if (jZzg < this.zza.zzg()) {
                this.zza.zzb();
            } else {
                this.zze = false;
                if (this.zzf) {
                    this.zza.zza();
                }
                this.zza.zzc(jZzg);
                zzkuVarZzi = zzagoVar.zzi();
                if (!zzkuVarZzi.equals(this.zza.zzi())) {
                    this.zza.zzh(zzkuVarZzi);
                    this.zzb.zza(zzkuVarZzi);
                }
            }
        }
        if (this.zze) {
            return this.zza.zzg();
        }
        zzago zzagoVar2 = this.zzd;
        if (zzagoVar2 != null) {
            return zzagoVar2.zzg();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final long zzg() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzh(zzku zzkuVar) {
        zzago zzagoVar = this.zzd;
        if (zzagoVar != null) {
            zzagoVar.zzh(zzkuVar);
            zzkuVar = this.zzd.zzi();
        }
        this.zza.zzh(zzkuVar);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final zzku zzi() {
        zzago zzagoVar = this.zzd;
        return zzagoVar != null ? zzagoVar.zzi() : this.zza.zzi();
    }
}
