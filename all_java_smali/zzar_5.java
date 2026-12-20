package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class zzar implements zzv {
    protected final zzat zza;

    @Deprecated
    protected final zzaq zzb;
    private final zzaq zzc;

    public zzar(zzaq zzaqVar) {
        zzat zzatVar = new zzat(4096);
        this.zzc = zzaqVar;
        this.zzb = zzaqVar;
        this.zza = zzatVar;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:145:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:149:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:150:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:153:0x02f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:156:0x0316  */
    /* JADX WARN: Code duplicated, block: B:170:0x0357  */
    /* JADX WARN: Code duplicated, block: B:180:0x02b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x02d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x03ab A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzv
    public zzy zza(zzac<?> zzacVar) throws Throwable {
        zzba zzbaVar;
        byte[] bArr;
        String strValueOf;
        String str;
        int iZza;
        zzbf zzbfVar;
        zzy zzyVar;
        zzbf zzbfVar2;
        int iZzo;
        Map mapEmptyMap;
        byte[] byteArray;
        byte[] bArrZza;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            Collections.emptyList();
            boolean z = true;
            try {
                zzl zzlVarZzk = zzacVar.zzk();
                if (zzlVarZzk == null) {
                    mapEmptyMap = Collections.emptyMap();
                } else {
                    HashMap map = new HashMap();
                    String str2 = zzlVarZzk.zzb;
                    if (str2 != null) {
                        map.put("If-None-Match", str2);
                    }
                    long j = zzlVarZzk.zzd;
                    if (j > 0) {
                        map.put("If-Modified-Since", zzaz.zzc(j));
                    }
                    mapEmptyMap = map;
                }
                String strZzh = zzacVar.zzh();
                HashMap map2 = new HashMap();
                map2.putAll(mapEmptyMap);
                map2.putAll(zzacVar.zzm());
                URL url = new URL(strZzh);
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
                int iZzo2 = zzacVar.zzo();
                httpURLConnection.setConnectTimeout(iZzo2);
                httpURLConnection.setReadTimeout(iZzo2);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setDoInput(true);
                "https".equals(url.getProtocol());
                try {
                    for (String str3 : map2.keySet()) {
                        httpURLConnection.setRequestProperty(str3, (String) map2.get(str3));
                    }
                    if (zzacVar.zza() != 0) {
                        httpURLConnection.setRequestMethod("POST");
                        byte[] bArrZzn = zzacVar.zzn();
                        if (bArrZzn != null) {
                            httpURLConnection.setDoOutput(true);
                            if (!httpURLConnection.getRequestProperties().containsKey("Content-Type")) {
                                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
                            }
                            DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                            dataOutputStream.write(bArrZzn);
                            dataOutputStream.close();
                        }
                    } else {
                        httpURLConnection.setRequestMethod("GET");
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == -1) {
                        try {
                            throw new IOException("Could not retrieve response code from HttpUrlConnection.");
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            if (!z) {
                                httpURLConnection.disconnect();
                            }
                            throw th;
                        }
                    }
                    zzacVar.zza();
                    if ((responseCode >= 100 && responseCode < 200) || responseCode == 204 || responseCode == 304) {
                        zzbaVar = new zzba(responseCode, zzbd.zza(httpURLConnection.getHeaderFields()), -1, null);
                        httpURLConnection.disconnect();
                    } else {
                        try {
                            zzbaVar = new zzba(responseCode, zzbd.zza(httpURLConnection.getHeaderFields()), httpURLConnection.getContentLength(), new zzbb(httpURLConnection));
                        } catch (Throwable th2) {
                            th = th2;
                            if (!z) {
                                try {
                                    httpURLConnection.disconnect();
                                } catch (IOException e) {
                                    e = e;
                                    zzbaVar = null;
                                    bArr = null;
                                    if (e instanceof SocketTimeoutException) {
                                        zzbfVar = new zzbf("socket", new zzak(), null);
                                    } else {
                                        if (e instanceof MalformedURLException) {
                                            strValueOf = String.valueOf(zzacVar.zzh());
                                            if (strValueOf.length() != 0) {
                                                str = "Bad URL ".concat(strValueOf);
                                            } else {
                                                str = new String("Bad URL ");
                                            }
                                            throw new RuntimeException(str, e);
                                        }
                                        if (zzbaVar != null) {
                                            throw new zzz(e);
                                        }
                                        iZza = zzbaVar.zza();
                                        zzao.zzc("Unexpected response code %d for %s", Integer.valueOf(iZza), zzacVar.zzh());
                                        if (bArr != null) {
                                            zzyVar = new zzy(iZza, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, zzbaVar.zzb());
                                            if (iZza == 401) {
                                            }
                                            zzbfVar = new zzbf("auth", new zzk(zzyVar), null);
                                        } else {
                                            zzbfVar = new zzbf("network", new zzx(), null);
                                        }
                                    }
                                    zzbfVar2 = zzbfVar;
                                    zzq zzqVarZzy = zzacVar.zzy();
                                    iZzo = zzacVar.zzo();
                                    try {
                                        zzqVarZzy.zzc(zzbfVar2.zzb);
                                        zzacVar.zzc(String.format("%s-retry [timeout=%s]", zzbfVar2.zza, Integer.valueOf(iZzo)));
                                    } catch (zzal e2) {
                                        zzacVar.zzc(String.format("%s-timeout-giveup [timeout=%s]", zzbfVar2.zza, Integer.valueOf(iZzo)));
                                        throw e2;
                                    }
                                }
                            }
                            throw th;
                        }
                    }
                    try {
                        int iZza2 = zzbaVar.zza();
                        List<zzu> listZzb = zzbaVar.zzb();
                        if (iZza2 == 304) {
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            zzl zzlVarZzk2 = zzacVar.zzk();
                            if (zzlVarZzk2 == null) {
                                return new zzy(304, (byte[]) null, true, jElapsedRealtime2, listZzb);
                            }
                            TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                            if (!listZzb.isEmpty()) {
                                Iterator<zzu> it = listZzb.iterator();
                                while (it.hasNext()) {
                                    treeSet.add(it.next().zza());
                                }
                            }
                            ArrayList arrayList = new ArrayList(listZzb);
                            List<zzu> list = zzlVarZzk2.zzh;
                            if (list != null) {
                                if (!list.isEmpty()) {
                                    for (zzu zzuVar : zzlVarZzk2.zzh) {
                                        if (!treeSet.contains(zzuVar.zza())) {
                                            arrayList.add(zzuVar);
                                        }
                                    }
                                }
                            } else if (!zzlVarZzk2.zzg.isEmpty()) {
                                for (Map.Entry<String, String> entry : zzlVarZzk2.zzg.entrySet()) {
                                    if (!treeSet.contains(entry.getKey())) {
                                        arrayList.add(new zzu(entry.getKey(), entry.getValue()));
                                    }
                                }
                            }
                            return new zzy(304, zzlVarZzk2.zza, true, jElapsedRealtime2, (List<zzu>) arrayList);
                        }
                        InputStream inputStreamZzd = zzbaVar.zzd();
                        if (inputStreamZzd != null) {
                            int iZzc = zzbaVar.zzc();
                            try {
                                zzat zzatVar = this.zza;
                                zzbg zzbgVar = new zzbg(zzatVar, iZzc);
                                try {
                                    bArrZza = zzatVar.zza(1024);
                                    while (true) {
                                        try {
                                            int i = inputStreamZzd.read(bArrZza);
                                            if (i == -1) {
                                                break;
                                            }
                                            zzbgVar.write(bArrZza, 0, i);
                                        } catch (Throwable th3) {
                                            th = th3;
                                            try {
                                                inputStreamZzd.close();
                                            } catch (IOException unused) {
                                                zzao.zza("Error occurred when closing InputStream", new Object[0]);
                                            }
                                            zzatVar.zzb(bArrZza);
                                            zzbgVar.close();
                                            throw th;
                                        }
                                        if (e instanceof SocketTimeoutException) {
                                            zzbfVar = new zzbf("socket", new zzak(), null);
                                        } else {
                                            if (e instanceof MalformedURLException) {
                                                strValueOf = String.valueOf(zzacVar.zzh());
                                                if (strValueOf.length() != 0) {
                                                    str = "Bad URL ".concat(strValueOf);
                                                } else {
                                                    str = new String("Bad URL ");
                                                }
                                                throw new RuntimeException(str, e);
                                            }
                                            if (zzbaVar != null) {
                                                throw new zzz(e);
                                            }
                                            iZza = zzbaVar.zza();
                                            zzao.zzc("Unexpected response code %d for %s", Integer.valueOf(iZza), zzacVar.zzh());
                                            if (bArr != null) {
                                                zzyVar = new zzy(iZza, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, zzbaVar.zzb());
                                                if (iZza == 401 && iZza != 403) {
                                                    if (iZza < 400 || iZza > 499) {
                                                        throw new zzaj(zzyVar);
                                                    }
                                                    throw new zzp(zzyVar);
                                                }
                                                zzbfVar = new zzbf("auth", new zzk(zzyVar), null);
                                            } else {
                                                zzbfVar = new zzbf("network", new zzx(), null);
                                            }
                                        }
                                        zzbfVar2 = zzbfVar;
                                        zzq zzqVarZzy2 = zzacVar.zzy();
                                        iZzo = zzacVar.zzo();
                                        zzqVarZzy2.zzc(zzbfVar2.zzb);
                                        zzacVar.zzc(String.format("%s-retry [timeout=%s]", zzbfVar2.zza, Integer.valueOf(iZzo)));
                                    }
                                    byteArray = zzbgVar.toByteArray();
                                    try {
                                        inputStreamZzd.close();
                                    } catch (IOException unused2) {
                                        zzao.zza("Error occurred when closing InputStream", new Object[0]);
                                    }
                                    zzatVar.zzb(bArrZza);
                                    zzbgVar.close();
                                } catch (Throwable th4) {
                                    th = th4;
                                    bArrZza = null;
                                }
                            } catch (IOException e3) {
                                e = e3;
                                bArr = null;
                            }
                        } else {
                            byteArray = new byte[0];
                        }
                        try {
                            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            if (zzao.zzb || jElapsedRealtime3 > 3000) {
                                Object[] objArr = new Object[5];
                                objArr[0] = zzacVar;
                                objArr[1] = Long.valueOf(jElapsedRealtime3);
                                objArr[2] = byteArray != null ? Integer.valueOf(byteArray.length) : "null";
                                objArr[3] = Integer.valueOf(iZza2);
                                objArr[4] = Integer.valueOf(zzacVar.zzy().zzb());
                                zzao.zzb("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", objArr);
                            }
                            if (iZza2 < 200 || iZza2 > 299) {
                                throw new IOException();
                            }
                            return new zzy(iZza2, byteArray, false, SystemClock.elapsedRealtime() - jElapsedRealtime, listZzb);
                        } catch (IOException e4) {
                            e = e4;
                            bArr = byteArray;
                        }
                    } catch (IOException e5) {
                        e = e5;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (IOException e6) {
                e = e6;
            }
        }
    }
}
