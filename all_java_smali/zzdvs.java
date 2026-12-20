package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.util.IOUtils;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdvs implements zzewp<zzdvq, zzdvr> {
    protected final Context zza;
    protected final String zzb;
    protected final zzbxr zzc;

    public zzdvs(Context context, String str, zzbxr zzbxrVar, int i, byte[] bArr) {
        this.zza = context;
        this.zzb = str;
        this.zzc = zzbxrVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x024c A[Catch: all -> 0x024d, TRY_LEAVE, TryCatch #10 {all -> 0x024d, blocks: (B:20:0x009f, B:96:0x022c, B:98:0x023e, B:100:0x024c, B:21:0x00a5, B:23:0x00ae, B:26:0x00c7, B:30:0x00cf, B:31:0x00d2, B:32:0x00d3, B:33:0x00f1, B:35:0x00f7, B:37:0x010f, B:38:0x0119, B:39:0x0123, B:41:0x0128, B:51:0x015f, B:53:0x016d, B:56:0x0180, B:57:0x0186, B:58:0x0187, B:65:0x019b, B:66:0x019e, B:71:0x01a6, B:73:0x01b2, B:77:0x01d5, B:78:0x01e1, B:79:0x01e2, B:80:0x01ee, B:81:0x01ef, B:82:0x0217), top: B:112:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:98:0x023e A[Catch: all -> 0x024d, TryCatch #10 {all -> 0x024d, blocks: (B:20:0x009f, B:96:0x022c, B:98:0x023e, B:100:0x024c, B:21:0x00a5, B:23:0x00ae, B:26:0x00c7, B:30:0x00cf, B:31:0x00d2, B:32:0x00d3, B:33:0x00f1, B:35:0x00f7, B:37:0x010f, B:38:0x0119, B:39:0x0123, B:41:0x0128, B:51:0x015f, B:53:0x016d, B:56:0x0180, B:57:0x0186, B:58:0x0187, B:65:0x019b, B:66:0x019e, B:71:0x01a6, B:73:0x01b2, B:77:0x01d5, B:78:0x01e1, B:79:0x01e2, B:80:0x01ee, B:81:0x01ef, B:82:0x0217), top: B:112:0x009f }] */
    @Override // com.google.android.gms.internal.ads.zzewp
    public final /* bridge */ /* synthetic */ zzdvr zza(zzdvq zzdvqVar) throws Exception {
        HttpURLConnection httpURLConnection;
        zzdvr zzdvrVar;
        InputStreamReader inputStreamReader;
        zzdvq zzdvqVar2 = zzdvqVar;
        String str = zzdvqVar2.zza;
        int i = zzdvqVar2.zzb;
        Map<String, String> map = zzdvqVar2.zzc;
        String str2 = zzdvqVar2.zzd;
        long jElapsedRealtime = com.google.android.gms.ads.internal.zzs.zzj().elapsedRealtime();
        try {
            zzdvr zzdvrVar2 = new zzdvr();
            String strValueOf = String.valueOf(this.zzb);
            com.google.android.gms.ads.internal.util.zze.zzh(strValueOf.length() != 0 ? "SDK version: ".concat(strValueOf) : new String("SDK version: "));
            String strValueOf2 = String.valueOf(str);
            com.google.android.gms.ads.internal.util.zze.zzd(strValueOf2.length() != 0 ? "AdRequestServiceImpl: Sending request: ".concat(strValueOf2) : new String("AdRequestServiceImpl: Sending request: "));
            URL url = new URL(str);
            HashMap map2 = new HashMap();
            int i2 = 0;
            while (true) {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) url.openConnection();
                try {
                    HttpURLConnection httpURLConnection3 = httpURLConnection2;
                    zzdvr zzdvrVar3 = zzdvrVar2;
                    try {
                        com.google.android.gms.ads.internal.zzs.zzc().zzb(this.zza, this.zzb, false, httpURLConnection2, false, i);
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            httpURLConnection = httpURLConnection3;
                            try {
                                try {
                                    httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                                    httpURLConnection3 = httpURLConnection;
                                } catch (zzdsp e) {
                                    e = e;
                                    zzdvrVar = zzdvrVar3;
                                    if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfB)).booleanValue()) {
                                        throw e;
                                    }
                                    zzdvrVar.zzd = com.google.android.gms.ads.internal.zzs.zzj().elapsedRealtime() - jElapsedRealtime;
                                    httpURLConnection.disconnect();
                                    return zzdvrVar;
                                }
                            } catch (Throwable th) {
                                th = th;
                                httpURLConnection.disconnect();
                                throw th;
                            }
                        }
                        httpURLConnection = httpURLConnection3;
                        BufferedOutputStream bufferedOutputStream = null;
                        if (str2.length() > 0) {
                            byte[] bytes = str2.getBytes(zzfeg.zzc);
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.setFixedLengthStreamingMode(bytes.length);
                            try {
                                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection.getOutputStream());
                                try {
                                    bufferedOutputStream2.write(bytes);
                                    IOUtils.closeQuietly(bufferedOutputStream2);
                                } catch (Throwable th2) {
                                    th = th2;
                                    bufferedOutputStream = bufferedOutputStream2;
                                    IOUtils.closeQuietly(bufferedOutputStream);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        zzccm zzccmVar = new zzccm(null);
                        zzccmVar.zza(httpURLConnection, str2.getBytes(zzfeg.zzc));
                        int responseCode = httpURLConnection.getResponseCode();
                        for (Map.Entry<String, List<String>> entry2 : httpURLConnection.getHeaderFields().entrySet()) {
                            String key = entry2.getKey();
                            List<String> value = entry2.getValue();
                            if (map2.containsKey(key)) {
                                ((List) map2.get(key)).addAll(value);
                            } else {
                                map2.put(key, new ArrayList(value));
                            }
                        }
                        zzccmVar.zzc(httpURLConnection, responseCode);
                        zzdvrVar = zzdvrVar3;
                        try {
                            zzdvrVar.zza = responseCode;
                            zzdvrVar.zzb = map2;
                            zzdvrVar.zzc = "";
                            if (responseCode >= 200 && responseCode < 300) {
                                try {
                                    inputStreamReader = new InputStreamReader(httpURLConnection.getInputStream());
                                    try {
                                        com.google.android.gms.ads.internal.zzs.zzc();
                                        StringBuilder sb = new StringBuilder(8192);
                                        char[] cArr = new char[2048];
                                        while (true) {
                                            int i3 = inputStreamReader.read(cArr);
                                            if (i3 == -1) {
                                                break;
                                            }
                                            sb.append(cArr, 0, i3);
                                        }
                                        String string = sb.toString();
                                        IOUtils.closeQuietly(inputStreamReader);
                                        zzccmVar.zze(string);
                                        zzdvrVar.zzc = string;
                                        if (TextUtils.isEmpty(string)) {
                                            if (!((Boolean) zzbba.zzc().zzb(zzbfq.zzdH)).booleanValue()) {
                                                throw new zzdsp(3);
                                            }
                                        }
                                        zzdvrVar.zzd = com.google.android.gms.ads.internal.zzs.zzj().elapsedRealtime() - jElapsedRealtime;
                                        break;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        IOUtils.closeQuietly(inputStreamReader);
                                        throw th;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    inputStreamReader = null;
                                }
                            } else {
                                if (responseCode < 300 || responseCode >= 400) {
                                    StringBuilder sb2 = new StringBuilder(46);
                                    sb2.append("Received error HTTP response code: ");
                                    sb2.append(responseCode);
                                    com.google.android.gms.ads.internal.util.zze.zzi(sb2.toString());
                                    StringBuilder sb3 = new StringBuilder(46);
                                    sb3.append("Received error HTTP response code: ");
                                    sb3.append(responseCode);
                                    throw new zzdsp(1, sb3.toString());
                                }
                                String headerField = httpURLConnection.getHeaderField("Location");
                                if (TextUtils.isEmpty(headerField)) {
                                    com.google.android.gms.ads.internal.util.zze.zzi("No location header to follow redirect.");
                                    throw new zzdsp(1, "No location header to follow redirect");
                                }
                                URL url2 = new URL(headerField);
                                int i4 = i2 + 1;
                                if (i4 > ((Integer) zzbba.zzc().zzb(zzbfq.zzdj)).intValue()) {
                                    com.google.android.gms.ads.internal.util.zze.zzi("Too many redirects.");
                                    throw new zzdsp(1, "Too many redirects");
                                }
                                httpURLConnection.disconnect();
                                i2 = i4;
                                zzdvrVar2 = zzdvrVar;
                                url = url2;
                            }
                        } catch (zzdsp e2) {
                            e = e2;
                            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfB)).booleanValue()) {
                                throw e;
                            }
                            zzdvrVar.zzd = com.google.android.gms.ads.internal.zzs.zzj().elapsedRealtime() - jElapsedRealtime;
                        }
                    } catch (zzdsp e3) {
                        e = e3;
                        httpURLConnection = httpURLConnection3;
                    } catch (Throwable th6) {
                        th = th6;
                        httpURLConnection = httpURLConnection3;
                    }
                } catch (zzdsp e4) {
                    e = e4;
                    httpURLConnection = httpURLConnection2;
                    zzdvrVar = zzdvrVar2;
                } catch (Throwable th7) {
                    th = th7;
                    httpURLConnection = httpURLConnection2;
                }
            }
            httpURLConnection.disconnect();
            return zzdvrVar;
        } catch (IOException e5) {
            String strValueOf3 = String.valueOf(e5.getMessage());
            String strConcat = strValueOf3.length() != 0 ? "Error while connecting to ad server: ".concat(strValueOf3) : new String("Error while connecting to ad server: ");
            com.google.android.gms.ads.internal.util.zze.zzi(strConcat);
            throw new zzdsp(1, strConcat, e5);
        }
    }
}
