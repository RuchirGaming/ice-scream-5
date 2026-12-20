package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzjp<T> implements zzkb<T> {
    private final zzjj zza;
    private final zzkt<?, ?> zzb;
    private final boolean zzc;
    private final zzhn<?> zzd;

    private zzjp(zzkt<?, ?> zzktVar, zzhn<?> zzhnVar, zzjj zzjjVar) {
        this.zzb = zzktVar;
        this.zzc = zzhnVar.zza(zzjjVar);
        this.zzd = zzhnVar;
        this.zza = zzjjVar;
    }

    static <T> zzjp<T> zza(zzkt<?, ?> zzktVar, zzhn<?> zzhnVar, zzjj zzjjVar) {
        return new zzjp<>(zzktVar, zzhnVar, zzjjVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzkb
    public final T zza() {
        return (T) this.zza.zzbu().zzx();
    }

    @Override // com.google.android.gms.internal.measurement.zzkb
    public final boolean zza(T t, T t2) {
        if (!this.zzb.zzb(t).equals(this.zzb.zzb(t2))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zza(t).equals(this.zzd.zza(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzkb
    public final int zza(T t) {
        int iHashCode = this.zzb.zzb(t).hashCode();
        return this.zzc ? (iHashCode * 53) + this.zzd.zza(t).hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzkb
    public final void zzb(T t, T t2) {
        zzkd.zza(this.zzb, t, t2);
        if (this.zzc) {
            zzkd.zza(this.zzd, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzkb
    public final void zza(T t, zzlm zzlmVar) throws IOException {
        Iterator itZzd = this.zzd.zza(t).zzd();
        while (itZzd.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzd.next();
            zzht zzhtVar = (zzht) entry.getKey();
            if (zzhtVar.zzc() != zzln.MESSAGE || zzhtVar.zzd() || zzhtVar.zze()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof zzim) {
                zzlmVar.zza(zzhtVar.zza(), (Object) ((zzim) entry).zza().zzc());
            } else {
                zzlmVar.zza(zzhtVar.zza(), entry.getValue());
            }
        }
        zzkt<?, ?> zzktVar = this.zzb;
        zzktVar.zzb(zzktVar.zzb(t), zzlmVar);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x0099 A[EDGE_INSN: B:57:0x0099->B:34:0x0099 BREAK  A[LOOP:1: B:18:0x0053->B:62:0x0053], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzkb
    public final void zza(T t, byte[] bArr, int i, int i2, zzgo zzgoVar) throws IOException {
        zzhy zzhyVar = (zzhy) t;
        zzks zzksVarZzb = zzhyVar.zzb;
        if (zzksVarZzb == zzks.zza()) {
            zzksVarZzb = zzks.zzb();
            zzhyVar.zzb = zzksVarZzb;
        }
        ((zzhy.zzd) t).zza();
        zzhy.zzf zzfVar = null;
        while (i < i2) {
            int iZza = zzgl.zza(bArr, i, zzgoVar);
            int i3 = zzgoVar.zza;
            if (i3 == 11) {
                int i4 = 0;
                zzgp zzgpVar = null;
                while (iZza < i2) {
                    iZza = zzgl.zza(bArr, iZza, zzgoVar);
                    int i5 = zzgoVar.zza;
                    int i6 = i5 >>> 3;
                    int i7 = i5 & 7;
                    if (i6 == 2) {
                        if (i7 != 0) {
                            if (i5 != 12) {
                                break;
                                break;
                            }
                            iZza = zzgl.zza(i5, bArr, iZza, i2, zzgoVar);
                        } else {
                            iZza = zzgl.zza(bArr, iZza, zzgoVar);
                            i4 = zzgoVar.zza;
                            zzfVar = (zzhy.zzf) this.zzd.zza(zzgoVar.zzd, this.zza, i4);
                        }
                    } else {
                        if (i6 == 3) {
                            if (zzfVar != null) {
                                zzjx.zza();
                                throw new NoSuchMethodError();
                            }
                            if (i7 == 2) {
                                iZza = zzgl.zze(bArr, iZza, zzgoVar);
                                zzgpVar = (zzgp) zzgoVar.zzc;
                            }
                        }
                        if (i5 != 12) {
                            break;
                        } else {
                            iZza = zzgl.zza(i5, bArr, iZza, i2, zzgoVar);
                        }
                    }
                }
                if (zzgpVar != null) {
                    zzksVarZzb.zza((i4 << 3) | 2, zzgpVar);
                }
                i = iZza;
            } else if ((i3 & 7) == 2) {
                zzfVar = (zzhy.zzf) this.zzd.zza(zzgoVar.zzd, this.zza, i3 >>> 3);
                if (zzfVar != null) {
                    zzjx.zza();
                    throw new NoSuchMethodError();
                }
                i = zzgl.zza(i3, bArr, iZza, i2, zzksVarZzb, zzgoVar);
            } else {
                i = zzgl.zza(i3, bArr, iZza, i2, zzgoVar);
            }
        }
        if (i != i2) {
            throw zzij.zzg();
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[LOOP:0: B:46:0x000c->B:54:?, LOOP_END, SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zzkb
    public final void zza(T t, zzjy zzjyVar, zzhl zzhlVar) throws IOException {
        boolean zZzc;
        zzkt<?, ?> zzktVar = this.zzb;
        zzhn<?> zzhnVar = this.zzd;
        Object objZzc = zzktVar.zzc(t);
        zzhr<T> zzhrVarZzb = zzhnVar.zzb(t);
        while (zzjyVar.zza() != Integer.MAX_VALUE) {
            try {
                int iZzb = zzjyVar.zzb();
                if (iZzb != 11) {
                    if ((iZzb & 7) == 2) {
                        Object objZza = zzhnVar.zza(zzhlVar, this.zza, iZzb >>> 3);
                        if (objZza != null) {
                            zzhnVar.zza(zzjyVar, objZza, zzhlVar, zzhrVarZzb);
                        } else {
                            zZzc = zzktVar.zza(objZzc, zzjyVar);
                        }
                    } else {
                        zZzc = zzjyVar.zzc();
                    }
                    if (!zZzc) {
                        zzktVar.zzb(t, objZzc);
                        return;
                    }
                } else {
                    int iZzo = 0;
                    Object objZza2 = null;
                    zzgp zzgpVarZzn = null;
                    while (zzjyVar.zza() != Integer.MAX_VALUE) {
                        int iZzb2 = zzjyVar.zzb();
                        if (iZzb2 == 16) {
                            iZzo = zzjyVar.zzo();
                            objZza2 = zzhnVar.zza(zzhlVar, this.zza, iZzo);
                        } else if (iZzb2 == 26) {
                            if (objZza2 != null) {
                                zzhnVar.zza(zzjyVar, objZza2, zzhlVar, zzhrVarZzb);
                            } else {
                                zzgpVarZzn = zzjyVar.zzn();
                            }
                        } else if (!zzjyVar.zzc()) {
                            break;
                        }
                    }
                    if (zzjyVar.zzb() != 12) {
                        throw zzij.zze();
                    }
                    if (zzgpVarZzn != null) {
                        if (objZza2 != null) {
                            zzhnVar.zza(zzgpVarZzn, objZza2, zzhlVar, zzhrVarZzb);
                        } else {
                            zzktVar.zza(objZzc, iZzo, zzgpVarZzn);
                        }
                    }
                }
                zZzc = true;
                if (!zZzc) {
                    zzktVar.zzb(t, objZzc);
                    return;
                }
            } catch (Throwable th) {
                zzktVar.zzb(t, objZzc);
                throw th;
            }
        }
        zzktVar.zzb(t, objZzc);
    }

    @Override // com.google.android.gms.internal.measurement.zzkb
    public final void zzc(T t) {
        this.zzb.zzd(t);
        this.zzd.zzc(t);
    }

    @Override // com.google.android.gms.internal.measurement.zzkb
    public final boolean zzd(T t) {
        return this.zzd.zza(t).zzf();
    }

    @Override // com.google.android.gms.internal.measurement.zzkb
    public final int zzb(T t) {
        zzkt<?, ?> zzktVar = this.zzb;
        int iZze = zzktVar.zze(zzktVar.zzb(t)) + 0;
        return this.zzc ? iZze + this.zzd.zza(t).zzg() : iZze;
    }
}
