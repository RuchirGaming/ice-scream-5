package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.common.util.Hex;
import java.io.File;
import java.util.HashSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfcu {
    final File zza;
    private final File zzb;
    private final SharedPreferences zzc;
    private final zzhj zzd;

    public zzfcu(Context context, zzhj zzhjVar) {
        this.zzc = context.getSharedPreferences("pcvmspf", 0);
        File dir = context.getDir("pccache", 0);
        zzfcv.zzd(dir, false);
        this.zzb = dir;
        File dir2 = context.getDir("tmppccache", 0);
        zzfcv.zzd(dir2, true);
        this.zza = dir2;
        this.zzd = zzhjVar;
    }

    static String zzb(zzhp zzhpVar) {
        return Hex.bytesToStringLowercase(zzhpVar.zzan().zzz());
    }

    private final File zze() {
        File file = new File(this.zzb, Integer.toString(this.zzd.zza()));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    private final String zzf() {
        int iZza = this.zzd.zza();
        StringBuilder sb = new StringBuilder(17);
        sb.append("FBAMTD");
        sb.append(iZza);
        return sb.toString();
    }

    private final String zzg() {
        int iZza = this.zzd.zza();
        StringBuilder sb = new StringBuilder(17);
        sb.append("LATMTD");
        sb.append(iZza);
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0087  */
    public final boolean zza(zzhm zzhmVar, zzfda zzfdaVar) {
        boolean z;
        String strZza = zzhmVar.zza().zza();
        byte[] bArrZzz = zzhmVar.zzc().zzz();
        byte[] bArrZzz2 = zzhmVar.zzd().zzz();
        if (!TextUtils.isEmpty(strZza) && bArrZzz2 != null && bArrZzz2.length != 0) {
            zzfcv.zze(this.zza);
            this.zza.mkdirs();
            zzfcv.zzc(strZza, this.zza).mkdirs();
            File fileZza = zzfcv.zza(strZza, "pcam.jar", this.zza);
            if ((bArrZzz == null || bArrZzz.length <= 0 || zzfcv.zzb(fileZza, bArrZzz)) && zzfcv.zzb(zzfcv.zza(strZza, "pcbc", this.zza), bArrZzz2)) {
                File fileZza2 = zzfcv.zza(zzhmVar.zza().zza(), "pcam.jar", this.zza);
                if (fileZza2.exists() && zzfdaVar != null && !zzfdaVar.zza(fileZza2)) {
                    return false;
                }
                String strZza2 = zzhmVar.zza().zza();
                if (TextUtils.isEmpty(strZza2)) {
                    z = false;
                } else {
                    File fileZza3 = zzfcv.zza(strZza2, "pcam.jar", this.zza);
                    File fileZza4 = zzfcv.zza(strZza2, "pcbc", this.zza);
                    File fileZza5 = zzfcv.zza(strZza2, "pcam.jar", zze());
                    File fileZza6 = zzfcv.zza(strZza2, "pcbc", zze());
                    if ((!fileZza3.exists() || fileZza3.renameTo(fileZza5)) && fileZza4.exists() && fileZza4.renameTo(fileZza6)) {
                        zzho zzhoVarZzi = zzhp.zzi();
                        zzhoVarZzi.zza(zzhmVar.zza().zza());
                        zzhoVarZzi.zzb(zzhmVar.zza().zzc());
                        zzhoVarZzi.zzd(zzhmVar.zza().zze());
                        zzhoVarZzi.zze(zzhmVar.zza().zzf());
                        zzhoVarZzi.zzc(zzhmVar.zza().zzd());
                        zzhp zzhpVarZzah = zzhoVarZzi.zzah();
                        zzhp zzhpVarZzd = zzd(1);
                        SharedPreferences.Editor editorEdit = this.zzc.edit();
                        if (zzhpVarZzd != null && !zzhpVarZzah.zza().equals(zzhpVarZzd.zza())) {
                            editorEdit.putString(zzf(), zzb(zzhpVarZzd));
                        }
                        editorEdit.putString(zzg(), zzb(zzhpVarZzah));
                        if (editorEdit.commit()) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                }
                HashSet hashSet = new HashSet();
                zzhp zzhpVarZzd2 = zzd(1);
                if (zzhpVarZzd2 != null) {
                    hashSet.add(zzhpVarZzd2.zza());
                }
                zzhp zzhpVarZzd3 = zzd(2);
                if (zzhpVarZzd3 != null) {
                    hashSet.add(zzhpVarZzd3.zza());
                }
                for (File file : zze().listFiles()) {
                    String name = file.getName();
                    if (!hashSet.contains(name)) {
                        zzfcv.zze(zzfcv.zzc(name, zze()));
                    }
                }
                return z;
            }
        }
        return false;
    }

    public final zzfct zzc(int i) {
        zzhp zzhpVarZzd = zzd(1);
        if (zzhpVarZzd == null) {
            return null;
        }
        String strZza = zzhpVarZzd.zza();
        File fileZza = zzfcv.zza(strZza, "pcam.jar", zze());
        if (!fileZza.exists()) {
            fileZza = zzfcv.zza(strZza, "pcam", zze());
        }
        return new zzfct(zzhpVarZzd, fileZza, zzfcv.zza(strZza, "pcbc", zze()), zzfcv.zza(strZza, "pcopt", zze()));
    }

    final zzhp zzd(int i) {
        String string = i == 1 ? this.zzc.getString(zzg(), null) : this.zzc.getString(zzf(), null);
        if (!TextUtils.isEmpty(string)) {
            try {
                zzhp zzhpVarZzg = zzhp.zzg(zzfxj.zzt(Hex.stringToBytes(string)));
                String strZza = zzhpVarZzg.zza();
                File fileZza = zzfcv.zza(strZza, "pcam.jar", zze());
                if (!fileZza.exists()) {
                    fileZza = zzfcv.zza(strZza, "pcam", zze());
                }
                File fileZza2 = zzfcv.zza(strZza, "pcbc", zze());
                if (fileZza.exists() && fileZza2.exists()) {
                    return zzhpVarZzg;
                }
            } catch (zzfyy unused) {
            }
        }
        return null;
    }
}
