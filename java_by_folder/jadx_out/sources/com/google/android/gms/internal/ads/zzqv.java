package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzqv {
    public static int zza(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static zzqs zzb(zzahd zzahdVar, boolean z, boolean z2) throws zzkr {
        if (z) {
            zzc(3, zzahdVar, false);
        }
        String strZzE = zzahdVar.zzE((int) zzahdVar.zzu(), zzfeg.zzc);
        int length = strZzE.length();
        long jZzu = zzahdVar.zzu();
        String[] strArr = new String[(int) jZzu];
        int length2 = length + 15;
        for (int i = 0; i < jZzu; i++) {
            String strZzE2 = zzahdVar.zzE((int) zzahdVar.zzu(), zzfeg.zzc);
            strArr[i] = strZzE2;
            length2 = length2 + 4 + strZzE2.length();
        }
        if (z2 && (zzahdVar.zzn() & 1) == 0) {
            throw new zzkr("framing bit expected to be set");
        }
        return new zzqs(strZzE, strArr, length2 + 1);
    }

    public static boolean zzc(int i, zzahd zzahdVar, boolean z) throws zzkr {
        if (zzahdVar.zzd() < 7) {
            if (z) {
                return false;
            }
            int iZzd = zzahdVar.zzd();
            StringBuilder sb = new StringBuilder(29);
            sb.append("too short header: ");
            sb.append(iZzd);
            throw new zzkr(sb.toString());
        }
        if (zzahdVar.zzn() != i) {
            if (z) {
                return false;
            }
            String strValueOf = String.valueOf(Integer.toHexString(i));
            throw new zzkr(strValueOf.length() != 0 ? "expected header type ".concat(strValueOf) : new String("expected header type "));
        }
        if (zzahdVar.zzn() == 118 && zzahdVar.zzn() == 111 && zzahdVar.zzn() == 114 && zzahdVar.zzn() == 98 && zzahdVar.zzn() == 105 && zzahdVar.zzn() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw new zzkr("expected characters 'vorbis'");
    }
}
