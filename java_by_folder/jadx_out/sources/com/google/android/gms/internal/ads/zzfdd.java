package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.facebook.ads.AdError;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfdd {
    private static final HashMap<String, Class<?>> zza = new HashMap<>();
    private final Context zzb;
    private final zzfde zzc;
    private final zzfbb zzd;
    private final zzfax zze;
    private zzfcs zzf;
    private final Object zzg = new Object();

    public zzfdd(Context context, zzfde zzfdeVar, zzfbb zzfbbVar, zzfax zzfaxVar) {
        this.zzb = context;
        this.zzc = zzfdeVar;
        this.zzd = zzfbbVar;
        this.zze = zzfaxVar;
    }

    private final synchronized Class<?> zzd(zzfct zzfctVar) throws zzfdc {
        String strZza = zzfctVar.zza().zza();
        Class<?> cls = zza.get(strZza);
        if (cls != null) {
            return cls;
        }
        try {
            if (!this.zze.zza(zzfctVar.zzb())) {
                throw new zzfdc(2026, "VM did not pass signature verification");
            }
            try {
                File fileZzc = zzfctVar.zzc();
                if (!fileZzc.exists()) {
                    fileZzc.mkdirs();
                }
                Class<?> clsLoadClass = new DexClassLoader(zzfctVar.zzb().getAbsolutePath(), fileZzc.getAbsolutePath(), null, this.zzb.getClassLoader()).loadClass("com.google.ccc.abuse.droidguard.DroidGuard");
                zza.put(strZza, clsLoadClass);
                return clsLoadClass;
            } catch (ClassNotFoundException | IllegalArgumentException | SecurityException e) {
                throw new zzfdc(AdError.REMOTE_ADS_SERVICE_ERROR, e);
            }
        } catch (GeneralSecurityException e2) {
            throw new zzfdc(2026, e2);
        }
    }

    public final boolean zza(zzfct zzfctVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                zzfcs zzfcsVar = new zzfcs(zzd(zzfctVar).getDeclaredConstructor(Context.class, String.class, byte[].class, Object.class, Bundle.class, Integer.TYPE).newInstance(this.zzb, "msa-r", zzfctVar.zzd(), null, new Bundle(), 2), zzfctVar, this.zzc, this.zzd);
                if (!zzfcsVar.zzf()) {
                    throw new zzfdc(4000, "init failed");
                }
                int iZzh = zzfcsVar.zzh();
                if (iZzh != 0) {
                    StringBuilder sb = new StringBuilder(15);
                    sb.append("ci: ");
                    sb.append(iZzh);
                    throw new zzfdc(4001, sb.toString());
                }
                synchronized (this.zzg) {
                    try {
                        zzfcs zzfcsVar2 = this.zzf;
                        if (zzfcsVar2 != null) {
                            try {
                                zzfcsVar2.zzg();
                            } catch (zzfdc e) {
                                this.zzd.zzd(e.zza(), -1L, e);
                            }
                        }
                        this.zzf = zzfcsVar;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.zzd.zzc(PathInterpolatorCompat.MAX_NUM_POINTS, System.currentTimeMillis() - jCurrentTimeMillis);
                return true;
            } catch (Exception e2) {
                throw new zzfdc(2004, e2);
            }
        } catch (zzfdc e3) {
            this.zzd.zzd(e3.zza(), System.currentTimeMillis() - jCurrentTimeMillis, e3);
            return false;
        } catch (Exception e4) {
            this.zzd.zzd(4010, System.currentTimeMillis() - jCurrentTimeMillis, e4);
            return false;
        }
    }

    public final zzfbe zzb() {
        zzfcs zzfcsVar;
        synchronized (this.zzg) {
            zzfcsVar = this.zzf;
        }
        return zzfcsVar;
    }

    public final zzfct zzc() {
        synchronized (this.zzg) {
            zzfcs zzfcsVar = this.zzf;
            if (zzfcsVar == null) {
                return null;
            }
            return zzfcsVar.zze();
        }
    }
}
