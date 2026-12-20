package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzay implements zzm {
    private final zzax zzc;
    private final Map<String, zzav> zza = new LinkedHashMap(16, 0.75f, true);
    private long zzb = 0;
    private final int zzd = 5242880;

    public zzay(zzax zzaxVar, int i) {
        this.zzc = zzaxVar;
    }

    static void zzh(OutputStream outputStream, int i) throws IOException {
        outputStream.write(i & 255);
        outputStream.write((i >> 8) & 255);
        outputStream.write((i >> 16) & 255);
        outputStream.write((i >> 24) & 255);
    }

    static int zzi(InputStream inputStream) throws IOException {
        return (zzp(inputStream) << 24) | zzp(inputStream) | (zzp(inputStream) << 8) | (zzp(inputStream) << 16);
    }

    static void zzj(OutputStream outputStream, long j) throws IOException {
        outputStream.write((byte) j);
        outputStream.write((byte) (j >>> 8));
        outputStream.write((byte) (j >>> 16));
        outputStream.write((byte) (j >>> 24));
        outputStream.write((byte) (j >>> 32));
        outputStream.write((byte) (j >>> 40));
        outputStream.write((byte) (j >>> 48));
        outputStream.write((byte) (j >>> 56));
    }

    static long zzk(InputStream inputStream) throws IOException {
        return (((long) zzp(inputStream)) & 255) | ((((long) zzp(inputStream)) & 255) << 8) | ((((long) zzp(inputStream)) & 255) << 16) | ((((long) zzp(inputStream)) & 255) << 24) | ((((long) zzp(inputStream)) & 255) << 32) | ((((long) zzp(inputStream)) & 255) << 40) | ((((long) zzp(inputStream)) & 255) << 48) | ((255 & ((long) zzp(inputStream))) << 56);
    }

    static void zzl(OutputStream outputStream, String str) throws IOException {
        byte[] bytes = str.getBytes(C.UTF8_NAME);
        int length = bytes.length;
        zzj(outputStream, length);
        outputStream.write(bytes, 0, length);
    }

    static String zzm(zzaw zzawVar) throws IOException {
        return new String(zzg(zzawVar, zzk(zzawVar)), C.UTF8_NAME);
    }

    private final void zzn(String str, zzav zzavVar) {
        if (this.zza.containsKey(str)) {
            this.zzb += zzavVar.zza - this.zza.get(str).zza;
        } else {
            this.zzb += zzavVar.zza;
        }
        this.zza.put(str, zzavVar);
    }

    private final void zzo(String str) {
        zzav zzavVarRemove = this.zza.remove(str);
        if (zzavVarRemove != null) {
            this.zzb -= zzavVarRemove.zza;
        }
    }

    private static int zzp(InputStream inputStream) throws IOException {
        int i = inputStream.read();
        if (i != -1) {
            return i;
        }
        throw new EOFException();
    }

    private static final String zzq(String str) {
        int length = str.length() / 2;
        String strValueOf = String.valueOf(String.valueOf(str.substring(0, length).hashCode()));
        String strValueOf2 = String.valueOf(String.valueOf(str.substring(length).hashCode()));
        return strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
    }

    @Override // com.google.android.gms.internal.ads.zzm
    public final synchronized zzl zza(String str) {
        zzav zzavVar = this.zza.get(str);
        if (zzavVar == null) {
            return null;
        }
        File fileZzf = zzf(str);
        try {
            zzaw zzawVar = new zzaw(new BufferedInputStream(new FileInputStream(fileZzf)), fileZzf.length());
            try {
                zzav zzavVarZza = zzav.zza(zzawVar);
                if (!TextUtils.equals(str, zzavVarZza.zzb)) {
                    zzao.zzb("%s: key=%s, found=%s", fileZzf.getAbsolutePath(), str, zzavVarZza.zzb);
                    zzo(str);
                    zzawVar.close();
                    return null;
                }
                byte[] bArrZzg = zzg(zzawVar, zzawVar.zza());
                zzl zzlVar = new zzl();
                zzlVar.zza = bArrZzg;
                zzlVar.zzb = zzavVar.zzc;
                zzlVar.zzc = zzavVar.zzd;
                zzlVar.zzd = zzavVar.zze;
                zzlVar.zze = zzavVar.zzf;
                zzlVar.zzf = zzavVar.zzg;
                List<zzu> list = zzavVar.zzh;
                TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                for (zzu zzuVar : list) {
                    treeMap.put(zzuVar.zza(), zzuVar.zzb());
                }
                zzlVar.zzg = treeMap;
                zzlVar.zzh = Collections.unmodifiableList(zzavVar.zzh);
                zzawVar.close();
                return zzlVar;
            } catch (Throwable th) {
                zzawVar.close();
                throw th;
            }
        } catch (IOException e) {
            zzao.zzb("%s: %s", fileZzf.getAbsolutePath(), e.toString());
            zze(str);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzm
    public final synchronized void zzb(String str, zzl zzlVar) {
        long j = this.zzb;
        int length = zzlVar.zza.length;
        int i = this.zzd;
        if (j + ((long) length) <= i || length <= i * 0.9f) {
            File fileZzf = zzf(str);
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileZzf));
                zzav zzavVar = new zzav(str, zzlVar);
                try {
                    zzh(bufferedOutputStream, 538247942);
                    zzl(bufferedOutputStream, zzavVar.zzb);
                    String str2 = zzavVar.zzc;
                    if (str2 == null) {
                        str2 = "";
                    }
                    zzl(bufferedOutputStream, str2);
                    zzj(bufferedOutputStream, zzavVar.zzd);
                    zzj(bufferedOutputStream, zzavVar.zze);
                    zzj(bufferedOutputStream, zzavVar.zzf);
                    zzj(bufferedOutputStream, zzavVar.zzg);
                    List<zzu> list = zzavVar.zzh;
                    if (list != null) {
                        zzh(bufferedOutputStream, list.size());
                        for (zzu zzuVar : list) {
                            zzl(bufferedOutputStream, zzuVar.zza());
                            zzl(bufferedOutputStream, zzuVar.zzb());
                        }
                    } else {
                        zzh(bufferedOutputStream, 0);
                    }
                    bufferedOutputStream.flush();
                    bufferedOutputStream.write(zzlVar.zza);
                    bufferedOutputStream.close();
                    zzavVar.zza = fileZzf.length();
                    zzn(str, zzavVar);
                    if (this.zzb >= this.zzd) {
                        if (zzao.zzb) {
                            zzao.zza("Pruning old cache entries.", new Object[0]);
                        }
                        long j2 = this.zzb;
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        Iterator<Map.Entry<String, zzav>> it = this.zza.entrySet().iterator();
                        int i2 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                jElapsedRealtime = jElapsedRealtime;
                                break;
                            }
                            zzav value = it.next().getValue();
                            if (zzf(value.zzb).delete()) {
                                this.zzb -= value.zza;
                            } else {
                                String str3 = value.zzb;
                                zzao.zzb("Could not delete cache entry for key=%s, filename=%s", str3, zzq(str3));
                            }
                            it.remove();
                            i2++;
                            if (this.zzb < this.zzd * 0.9f) {
                                break;
                            } else {
                                jElapsedRealtime = jElapsedRealtime;
                            }
                        }
                        if (zzao.zzb) {
                            zzao.zza("pruned %d files, %d bytes, %d ms", Integer.valueOf(i2), Long.valueOf(this.zzb - j2), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                        }
                    }
                } catch (IOException e) {
                    zzao.zzb("%s", e.toString());
                    bufferedOutputStream.close();
                    zzao.zzb("Failed to write header for %s", fileZzf.getAbsolutePath());
                    throw new IOException();
                }
            } catch (IOException unused) {
                if (!fileZzf.delete()) {
                    zzao.zzb("Could not clean up file %s", fileZzf.getAbsolutePath());
                }
                if (!this.zzc.zza().exists()) {
                    zzao.zzb("Re-initializing cache after external clearing.", new Object[0]);
                    this.zza.clear();
                    this.zzb = 0L;
                    zzc();
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzm
    public final synchronized void zzc() {
        try {
            File fileZza = this.zzc.zza();
            if (!fileZza.exists()) {
                if (fileZza.mkdirs()) {
                    return;
                }
                zzao.zzc("Unable to create cache dir %s", fileZza.getAbsolutePath());
                return;
            }
            File[] fileArrListFiles = fileZza.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            for (File file : fileArrListFiles) {
                try {
                    long length = file.length();
                    zzaw zzawVar = new zzaw(new BufferedInputStream(new FileInputStream(file)), length);
                    try {
                        zzav zzavVarZza = zzav.zza(zzawVar);
                        zzavVarZza.zza = length;
                        zzn(zzavVarZza.zzb, zzavVarZza);
                        zzawVar.close();
                    } catch (Throwable th) {
                        zzawVar.close();
                        throw th;
                    }
                } catch (IOException unused) {
                    file.delete();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzm
    public final synchronized void zzd(String str, boolean z) {
        zzl zzlVarZza = zza(str);
        if (zzlVarZza != null) {
            zzlVarZza.zzf = 0L;
            zzlVarZza.zze = 0L;
            zzb(str, zzlVarZza);
        }
    }

    public final synchronized void zze(String str) {
        boolean zDelete = zzf(str).delete();
        zzo(str);
        if (zDelete) {
            return;
        }
        zzao.zzb("Could not delete cache entry for key=%s, filename=%s", str, zzq(str));
    }

    public final File zzf(String str) {
        return new File(this.zzc.zza(), zzq(str));
    }

    public zzay(File file, int i) {
        this.zzc = new zzau(this, file);
    }

    static byte[] zzg(zzaw zzawVar, long j) throws IOException {
        long jZza = zzawVar.zza();
        if (j >= 0 && j <= jZza) {
            int i = (int) j;
            if (i == j) {
                byte[] bArr = new byte[i];
                new DataInputStream(zzawVar).readFully(bArr);
                return bArr;
            }
        }
        StringBuilder sb = new StringBuilder(73);
        sb.append("streamToBytes length=");
        sb.append(j);
        sb.append(", maxLength=");
        sb.append(jZza);
        throw new IOException(sb.toString());
    }
}
