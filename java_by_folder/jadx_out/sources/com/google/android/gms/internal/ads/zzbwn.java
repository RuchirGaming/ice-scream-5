package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.wrappers.Wrappers;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
@ParametersAreNonnullByDefault
public final class zzbwn implements zzbwp {
    private final Context zze;
    private final ExecutorService zzg;
    private final zzcct zzh;
    private static final Object zzc = new Object();
    static zzbwp zza = null;
    static zzbwp zzb = null;
    private final Object zzd = new Object();
    private final WeakHashMap<Thread, Boolean> zzf = new WeakHashMap<>();

    protected zzbwn(Context context, zzcct zzcctVar) {
        zzfdw.zza();
        this.zzg = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        this.zze = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.zzh = zzcctVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0033 A[Catch: all -> 0x003e, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x0015, B:10:0x0027, B:11:0x0033, B:12:0x003a), top: B:18:0x0003 }] */
    public static zzbwp zza(Context context) {
        synchronized (zzc) {
            if (zza == null) {
                if (zzbhj.zze.zze().booleanValue()) {
                    if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfe)).booleanValue()) {
                        zza = new zzbwo();
                    } else {
                        zza = new zzbwn(context, zzcct.zza());
                    }
                } else {
                    zza = new zzbwo();
                }
            }
        }
        return zza;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0063 A[Catch: all -> 0x006e, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x0015, B:10:0x0027, B:12:0x0036, B:13:0x0038, B:16:0x0044, B:20:0x0053, B:21:0x0054, B:22:0x0063, B:23:0x006a, B:14:0x0039, B:15:0x0043), top: B:31:0x0003, inners: #0 }] */
    public static zzbwp zzb(Context context, zzcct zzcctVar) {
        synchronized (zzc) {
            if (zzb == null) {
                if (zzbhj.zze.zze().booleanValue()) {
                    if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfe)).booleanValue()) {
                        zzb = new zzbwo();
                    } else {
                        zzbwn zzbwnVar = new zzbwn(context, zzcctVar);
                        Thread thread = Looper.getMainLooper().getThread();
                        if (thread != null) {
                            synchronized (zzbwnVar.zzd) {
                                zzbwnVar.zzf.put(thread, true);
                            }
                            thread.setUncaughtExceptionHandler(new zzbwm(zzbwnVar, thread.getUncaughtExceptionHandler()));
                        }
                        Thread.setDefaultUncaughtExceptionHandler(new zzbwl(zzbwnVar, Thread.getDefaultUncaughtExceptionHandler()));
                        zzb = zzbwnVar;
                    }
                } else {
                    zzb = new zzbwo();
                }
            }
        }
        return zzb;
    }

    protected final void zzc(Thread thread, Throwable th) {
        if (th != null) {
            boolean zZzi = false;
            boolean zEquals = false;
            for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                for (StackTraceElement stackTraceElement : cause.getStackTrace()) {
                    zZzi |= zzccg.zzi(stackTraceElement.getClassName());
                    zEquals |= getClass().getName().equals(stackTraceElement.getClassName());
                }
            }
            if (!zZzi || zEquals) {
                return;
            }
            zze(th, "", 1.0f);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwp
    public final void zzd(Throwable th, String str) {
        zze(th, str, 1.0f);
    }

    @Override // com.google.android.gms.internal.ads.zzbwp
    public final void zze(Throwable th, String str, float f) {
        boolean zIsCallerInstantApp;
        String packageName;
        if (zzccg.zzg(th) == null) {
            return;
        }
        String name = th.getClass().getName();
        StringWriter stringWriter = new StringWriter();
        zzfwq.zzc(th, new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        double d = f;
        double dRandom = Math.random();
        int i = f > 0.0f ? (int) (1.0f / f) : 1;
        if (dRandom < d) {
            ArrayList<String> arrayList = new ArrayList();
            try {
                zIsCallerInstantApp = Wrappers.packageManager(this.zze).isCallerInstantApp();
            } catch (Throwable th2) {
                zzccn.zzg("Error fetching instant app info", th2);
                zIsCallerInstantApp = false;
            }
            try {
                packageName = this.zze.getPackageName();
            } catch (Throwable unused) {
                zzccn.zzi("Cannot obtain package name, proceeding.");
                packageName = "unknown";
            }
            Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("https").path("//pagead2.googlesyndication.com/pagead/gen_204").appendQueryParameter("is_aia", Boolean.toString(zIsCallerInstantApp)).appendQueryParameter("id", "gmob-apps-report-exception").appendQueryParameter("os", Build.VERSION.RELEASE).appendQueryParameter("api", String.valueOf(Build.VERSION.SDK_INT));
            String str2 = Build.MANUFACTURER;
            String string2 = Build.MODEL;
            if (!string2.startsWith(str2)) {
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(string2).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(string2);
                string2 = sb.toString();
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("device", string2).appendQueryParameter("js", this.zzh.zza).appendQueryParameter("appid", packageName).appendQueryParameter("exceptiontype", name).appendQueryParameter("stacktrace", string).appendQueryParameter("eids", TextUtils.join(",", zzbfq.zzc())).appendQueryParameter("exceptionkey", str).appendQueryParameter("cl", "374971692").appendQueryParameter("rc", "dev").appendQueryParameter("sampling_rate", Integer.toString(i)).appendQueryParameter("pb_tm", String.valueOf(zzbhj.zzc.zze()));
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzaV)).booleanValue()) {
                builderAppendQueryParameter2.appendQueryParameter("gmscv", String.valueOf(GoogleApiAvailabilityLight.getInstance().getApkVersion(this.zze))).appendQueryParameter("lite", true != this.zzh.zze ? "0" : "1");
            }
            arrayList.add(builderAppendQueryParameter2.toString());
            for (final String str3 : arrayList) {
                final zzccs zzccsVar = new zzccs(null);
                this.zzg.execute(new Runnable(zzccsVar, str3) { // from class: com.google.android.gms.internal.ads.zzbwk
                    private final zzccs zza;
                    private final String zzb;

                    {
                        this.zza = zzccsVar;
                        this.zzb = str3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zza.zza(this.zzb);
                    }
                });
            }
        }
    }
}
