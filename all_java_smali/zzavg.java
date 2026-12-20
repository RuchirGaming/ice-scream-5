package com.google.android.gms.internal.ads;

import android.os.Environment;
import android.util.Base64;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzavg {
    private final zzavm zza;
    private final zzawz zzb;
    private final boolean zzc;

    private zzavg() {
        this.zzb = zzaxa.zze();
        this.zzc = false;
        this.zza = new zzavm();
    }

    public static zzavg zza() {
        return new zzavg();
    }

    private final synchronized void zzd(zzavi zzaviVar) {
        zzawz zzawzVar = this.zzb;
        zzawzVar.zzd();
        List<String> listZzd = zzbfq.zzd();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = listZzd.iterator();
        while (it.hasNext()) {
            for (String str : it.next().split(",")) {
                try {
                    arrayList.add(Long.valueOf(str));
                } catch (NumberFormatException unused) {
                    com.google.android.gms.ads.internal.util.zze.zza("Experiment ID is not a number");
                }
            }
        }
        zzawzVar.zzc(arrayList);
        zzavl zzavlVar = new zzavl(this.zza, this.zzb.zzah().zzao(), null);
        zzavlVar.zzb(zzaviVar.zza());
        zzavlVar.zza();
        String strValueOf = String.valueOf(Integer.toString(zzaviVar.zza(), 10));
        com.google.android.gms.ads.internal.util.zze.zza(strValueOf.length() != 0 ? "Logging Event with event code : ".concat(strValueOf) : new String("Logging Event with event code : "));
    }

    private final synchronized void zze(zzavi zzaviVar) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(externalStorageDirectory, "clearcut_events.txt"), true);
            try {
                fileOutputStream.write(zzf(zzaviVar).getBytes());
            } catch (IOException unused) {
                com.google.android.gms.ads.internal.util.zze.zza("Could not write Clearcut to file.");
            } finally {
                try {
                    fileOutputStream.close();
                } catch (IOException unused2) {
                    com.google.android.gms.ads.internal.util.zze.zza("Could not close Clearcut output stream.");
                }
            }
        } catch (FileNotFoundException unused3) {
            com.google.android.gms.ads.internal.util.zze.zza("Could not find file for Clearcut");
        }
    }

    private final synchronized String zzf(zzavi zzaviVar) {
        return String.format("id=%s,timestamp=%s,event=%s,data=%s\n", this.zzb.zza(), Long.valueOf(com.google.android.gms.ads.internal.zzs.zzj().elapsedRealtime()), Integer.valueOf(zzaviVar.zza()), Base64.encodeToString(this.zzb.zzah().zzao(), 3));
    }

    public final synchronized void zzb(zzavi zzaviVar) {
        if (this.zzc) {
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzdf)).booleanValue()) {
                zze(zzaviVar);
            } else {
                zzd(zzaviVar);
            }
        }
    }

    public final synchronized void zzc(zzavf zzavfVar) {
        if (this.zzc) {
            try {
                zzavfVar.zza(this.zzb);
            } catch (NullPointerException e) {
                com.google.android.gms.ads.internal.zzs.zzg().zzg(e, "AdMobClearcutLogger.modify");
            }
        }
    }

    public zzavg(zzavm zzavmVar) {
        this.zzb = zzaxa.zze();
        this.zza = zzavmVar;
        this.zzc = ((Boolean) zzbba.zzc().zzb(zzbfq.zzde)).booleanValue();
    }
}
