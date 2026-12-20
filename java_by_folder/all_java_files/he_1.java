package com.tapjoy.internal;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.Window;
import com.ironsource.sdk.constants.Constants;
import com.tapjoy.TapjoyConnectFlag;
import com.tapjoy.TapjoyConstants;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class he {
    public static final String a = UUID.randomUUID().toString();
    private static he d;
    public final fi.a b;
    public final hl c;
    private final fb.a e;
    private final ev.a f;
    private final Context g;

    public static synchronized he a(Context context) {
        if (d == null) {
            d = new he(context, hl.a(context));
        }
        return d;
    }

    private he(Context context, hl hlVar) {
        hp.a();
        this.e = new fb.a();
        this.f = new ev.a();
        this.b = new fi.a();
        this.e.p = "12.8.1/Android";
        this.e.g = Constants.JAVASCRIPT_INTERFACE_NAME;
        this.e.h = Build.VERSION.RELEASE;
        this.e.e = Build.MANUFACTURER;
        this.e.f = Build.MODEL;
        this.e.l = Locale.getDefault().toString();
        this.e.m = TimeZone.getDefault().getID();
        Context applicationContext = context.getApplicationContext();
        this.g = applicationContext;
        fb.a aVar = this.e;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0);
        File file = new File(hb.c(applicationContext), "deviceid");
        String string = sharedPreferences.getString(TapjoyConstants.PREF_ANALYTICS_ID, null);
        if (js.c(string)) {
            String strB = file.exists() ? js.b(bb.a(file)) : null;
            string = strB == null ? UUID.randomUUID().toString() : strB;
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString(TapjoyConstants.PREF_ANALYTICS_ID, string);
            editorEdit.apply();
        }
        aVar.d = string;
        if (!gc.b().a(TapjoyConnectFlag.DISABLE_ANDROID_ID_AS_ANALYTICS_ID, true)) {
            fb.a aVar2 = this.e;
            String string2 = Settings.Secure.getString(applicationContext.getContentResolver(), TapjoyConstants.TJC_ANDROID_ID);
            aVar2.t = !"9774d56d682e549c".equals(string2) ? js.b(string2) : null;
        }
        PackageManager packageManager = applicationContext.getPackageManager();
        TelephonyManager telephonyManager = (TelephonyManager) applicationContext.getSystemService("phone");
        if (telephonyManager != null) {
            String simCountryIso = telephonyManager.getSimCountryIso();
            if (!js.c(simCountryIso)) {
                this.e.q = simCountryIso.toUpperCase(Locale.US);
            }
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!js.c(networkCountryIso)) {
                this.e.r = networkCountryIso.toUpperCase(Locale.US);
            }
        }
        String packageName = applicationContext.getPackageName();
        this.e.n = packageName;
        fb.a aVar3 = this.e;
        Signature[] signatureArrE = y.e(packageManager, packageName);
        aVar3.o = js.a((signatureArrE == null || signatureArrE.length <= 0) ? null : Base64.encodeToString(cc.a(signatureArrE[0].toByteArray()), 2));
        this.f.c = y.a(packageManager, packageName);
        this.f.d = Integer.valueOf(y.b(packageManager, packageName));
        String installerPackageName = packageManager.getInstallerPackageName(packageName);
        if (!js.c(installerPackageName)) {
            this.f.f = installerPackageName;
        }
        String strA = a(packageManager, packageName);
        if (!js.c(strA)) {
            this.f.g = strA;
        }
        a();
        this.c = hlVar;
        String strA2 = hlVar.c.a();
        if (strA2 != null && strA2.length() > 0) {
            this.e.p = strA2 + " 12.8.1/Android";
        }
        String strB2 = this.c.b();
        if (strB2 != null) {
            this.b.d = strB2;
        }
        fi.a aVar4 = this.b;
        hl hlVar2 = this.c;
        long jC = hlVar2.b.getLong("it", 0L);
        if (jC == 0) {
            Context context2 = hlVar2.a;
            jC = y.c(context2.getPackageManager(), context2.getPackageName());
            if (jC == 0) {
                jC = hb.d(hlVar2.a).lastModified();
                if (jC == 0) {
                    Context context3 = hlVar2.a;
                    jC = new File(y.d(context3.getPackageManager(), context3.getPackageName())).lastModified();
                    if (jC == 0) {
                        jC = System.currentTimeMillis();
                    }
                }
            }
            hlVar2.b.edit().putLong("it", jC).apply();
        }
        aVar4.c = Long.valueOf(jC);
        int iB = this.c.f.b();
        this.b.e = Integer.valueOf(a(7, iB));
        this.b.f = Integer.valueOf(a(30, iB));
        int iB2 = this.c.h.b();
        if (iB2 > 0) {
            this.b.h = Integer.valueOf(iB2);
        }
        long jA = this.c.i.a();
        if (jA > 0) {
            this.b.i = Long.valueOf(jA);
        }
        long jA2 = this.c.j.a();
        if (jA2 > 0) {
            this.b.j = Long.valueOf(jA2);
        }
        long jA3 = this.c.k.a();
        if (jA3 > 0) {
            this.b.k = Long.valueOf(jA3);
        }
        String strA3 = this.c.l.a();
        if (strA3 != null) {
            this.b.l = strA3;
        }
        int iB3 = this.c.m.b();
        if (iB3 > 0) {
            this.b.m = Integer.valueOf(iB3);
        }
        double dA = this.c.n.a();
        if (dA != 0.0d) {
            this.b.n = Double.valueOf(dA);
        }
        long jA4 = this.c.o.a();
        if (jA4 > 0) {
            this.b.o = Long.valueOf(jA4);
        }
        double dA2 = this.c.p.a();
        if (dA2 != 0.0d) {
            this.b.p = Double.valueOf(dA2);
        }
        String strA4 = this.c.g.a();
        if (strA4 != null) {
            try {
                fg fgVarA = fg.c.a(Base64.decode(strA4, 2));
                this.b.g.clear();
                this.b.g.addAll(fgVarA.d);
            } catch (IOException unused) {
                this.c.g.c();
            } catch (IllegalArgumentException unused2) {
                this.c.g.c();
            }
        }
        this.f.e = this.c.q.a();
        this.b.s = this.c.r.a();
        int iIntValue = this.c.s.a().intValue();
        this.b.t = iIntValue != -1 ? Integer.valueOf(iIntValue) : null;
        int iIntValue2 = this.c.t.a().intValue();
        this.b.u = iIntValue2 != -1 ? Integer.valueOf(iIntValue2) : null;
        this.b.v = this.c.u.a();
        this.b.w = this.c.v.a();
        this.b.x = this.c.w.a();
        this.b.y = this.c.x.a();
        this.b.z = this.c.y.a();
        String strA5 = this.c.z.a();
        if (strA5 != null) {
            try {
                fh fhVarA = fh.c.a(Base64.decode(strA5, 2));
                this.b.A.clear();
                this.b.A.addAll(fhVarA.d);
            } catch (IOException unused3) {
                this.c.z.c();
            } catch (IllegalArgumentException unused4) {
                this.c.z.c();
            }
        }
        String strA6 = this.c.A.a();
        boolean zBooleanValue = this.c.B.a().booleanValue();
        if (strA6 != null) {
            this.b.q = strA6;
            this.b.r = Boolean.valueOf(zBooleanValue);
        } else {
            this.b.q = null;
            this.b.r = null;
        }
        this.b.B = this.c.C.a();
    }

    private static String a(PackageManager packageManager, String str) {
        Object obj;
        try {
            Bundle bundle = packageManager.getApplicationInfo(str, 128).metaData;
            if (bundle == null || (obj = bundle.get("com.tapjoy.appstore")) == null) {
                return null;
            }
            return obj.toString().trim();
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    final void a() {
        Window window;
        synchronized (this) {
            try {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                h.a(this.g).getDefaultDisplay().getMetrics(displayMetrics);
                Activity activityA = gt.a();
                if (activityA != null && (window = activityA.getWindow()) != null) {
                    displayMetrics.heightPixels -= ac.a(window);
                }
                this.e.i = Integer.valueOf(displayMetrics.densityDpi);
                this.e.j = Integer.valueOf(displayMetrics.widthPixels);
                this.e.k = Integer.valueOf(displayMetrics.heightPixels);
            } catch (Exception unused) {
            }
        }
    }

    public final fc b() {
        fc fcVar;
        synchronized (this) {
            this.e.l = Locale.getDefault().toString();
            this.e.m = TimeZone.getDefault().getID();
            boolean z = false;
            long jCurrentTimeMillis = System.currentTimeMillis() - 259200000;
            Iterator<ff> it = this.b.g.iterator();
            while (it.hasNext()) {
                if (it.next().g.longValue() <= jCurrentTimeMillis) {
                    it.remove();
                    z = true;
                }
            }
            if (z) {
                g();
            }
            fcVar = new fc(this.e.b(), this.f.b(), this.b.b());
        }
        return fcVar;
    }

    final String c() {
        String strA;
        synchronized (this) {
            strA = this.c.d.a();
        }
        return strA;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00da  */
    /* JADX WARN: Code duplicated, block: B:24:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x00de A[Catch: all -> 0x0141, TryCatch #0 {, blocks: (B:4:0x0003, B:7:0x002f, B:28:0x012f, B:29:0x013d, B:8:0x004a, B:11:0x0083, B:21:0x00d4, B:27:0x00e4, B:25:0x00de, B:26:0x00e1, B:12:0x008e, B:15:0x00c2, B:17:0x00ca, B:13:0x00a8, B:31:0x013f), top: B:38:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00e1 A[Catch: all -> 0x0141, TryCatch #0 {, blocks: (B:4:0x0003, B:7:0x002f, B:28:0x012f, B:29:0x013d, B:8:0x004a, B:11:0x0083, B:21:0x00d4, B:27:0x00e4, B:25:0x00de, B:26:0x00e1, B:12:0x008e, B:15:0x00c2, B:17:0x00ca, B:13:0x00a8, B:31:0x013f), top: B:38:0x0003 }] */
    @Nullable
    public final fd d() {
        Calendar calendar;
        long timeInMillis;
        int i;
        int i2;
        fd fdVar;
        synchronized (this) {
            Calendar calendar2 = Calendar.getInstance();
            int i3 = 1;
            int i4 = (calendar2.get(1) * 10000) + (calendar2.get(2) * 100) + 100 + calendar2.get(5);
            int iIntValue = this.c.e.a().intValue();
            if (iIntValue == i4) {
                return null;
            }
            if (iIntValue == 0) {
                this.b.e = 1;
                this.b.f = 1;
                fdVar = new fd("fq7_0_1", "fq30_0_1", null);
            } else {
                int iIntValue2 = this.c.f.a().intValue();
                int iA = a(7, iIntValue2);
                int iA2 = a(30, iIntValue2);
                Calendar calendar3 = Calendar.getInstance();
                calendar3.set(iIntValue / 10000, ((iIntValue / 100) % 100) - 1, iIntValue % 100);
                int iSignum = Integer.signum(calendar2.get(1) - calendar3.get(1));
                if (iSignum != -1) {
                    if (iSignum != 1) {
                        i = calendar2.get(6) - calendar3.get(6);
                    } else {
                        calendar = (Calendar) calendar2.clone();
                        calendar.set(calendar3.get(1), calendar3.get(2), calendar3.get(5));
                        timeInMillis = calendar2.getTimeInMillis();
                    }
                    if (Math.abs(i) >= 30) {
                        i2 = 0;
                    } else if (i >= 0) {
                        i2 = iIntValue2 << i;
                    } else {
                        i2 = iIntValue2 >> (-i);
                    }
                    i3 = 1 | i2;
                    int iA3 = a(7, i3);
                    int iA4 = a(30, i3);
                    this.b.e = Integer.valueOf(iA3);
                    this.b.f = Integer.valueOf(iA4);
                    fdVar = new fd("fq7_" + iA + "_" + iA3, "fq30_" + iA2 + "_" + iA4, null);
                } else {
                    calendar = (Calendar) calendar3.clone();
                    calendar.set(calendar2.get(1), calendar2.get(2), calendar2.get(5));
                    timeInMillis = calendar3.getTimeInMillis();
                }
                i = 0;
                while (calendar.getTimeInMillis() < timeInMillis) {
                    calendar.add(5, 1);
                    i++;
                }
                if (iSignum <= 0) {
                    i = -i;
                }
                if (Math.abs(i) >= 30) {
                    i2 = 0;
                } else if (i >= 0) {
                    i2 = iIntValue2 << i;
                } else {
                    i2 = iIntValue2 >> (-i);
                }
                i3 = 1 | i2;
                int iA5 = a(7, i3);
                int iA6 = a(30, i3);
                this.b.e = Integer.valueOf(iA5);
                this.b.f = Integer.valueOf(iA6);
                fdVar = new fd("fq7_" + iA + "_" + iA5, "fq30_" + iA2 + "_" + iA6, null);
            }
            this.c.e.a(i4);
            this.c.f.a(i3);
            return fdVar;
        }
    }

    private static int a(int i, int i2) {
        return Integer.bitCount(((1 << i) - 1) & i2);
    }

    public final void a(String str, double d2) {
        synchronized (this) {
            SharedPreferences.Editor editorA = this.c.a();
            int iB = 1;
            if (str.equals(this.c.l.a())) {
                iB = 1 + this.c.m.b();
                this.c.m.a(editorA, iB);
                d2 += this.c.n.a();
                this.c.n.a(editorA, d2);
                editorA.apply();
            } else {
                this.c.l.a(editorA, str);
                this.c.m.a(editorA, 1);
                this.c.n.a(editorA, d2);
                this.c.o.a(editorA);
                this.c.p.a(editorA);
                editorA.apply();
                this.b.l = str;
                this.b.o = null;
                this.b.p = null;
            }
            this.b.m = Integer.valueOf(iB);
            this.b.n = Double.valueOf(d2);
        }
    }

    public final void a(long j, double d2) {
        synchronized (this) {
            SharedPreferences.Editor editorA = this.c.a();
            this.c.o.a(editorA, j);
            this.c.p.a(editorA, d2);
            editorA.apply();
            this.b.o = Long.valueOf(j);
            this.b.p = Double.valueOf(d2);
        }
    }

    final boolean a(String str, long j, boolean z) {
        synchronized (this) {
            int size = this.b.g.size();
            for (int i = 0; i < size; i++) {
                ff ffVar = this.b.g.get(i);
                if (ffVar.f.equals(str)) {
                    if (!z) {
                        return false;
                    }
                    ff.a aVarB = ffVar.b();
                    aVarB.d = Long.valueOf(j);
                    this.b.g.set(i, aVarB.b());
                    return true;
                }
            }
            this.b.g.add(new ff(str, Long.valueOf(j)));
            g();
            return true;
        }
    }

    private void g() {
        this.c.g.a(Base64.encodeToString(fg.c.b(new fg(this.b.g)), 2));
    }

    public final boolean a(String str) {
        boolean z;
        synchronized (this) {
            this.c.q.a(str);
            z = true;
            if (str != null) {
                if (jq.a(this.f.e, str)) {
                    z = false;
                }
                this.f.e = str;
            } else {
                if (this.f.e == null) {
                    z = false;
                }
                this.f.e = null;
            }
        }
        return z;
    }

    public final boolean b(String str) {
        boolean z;
        synchronized (this) {
            this.c.r.a(str);
            z = !jq.a(this.b.s, str);
            if (z) {
                this.b.s = str;
            }
        }
        return z;
    }

    public final boolean a(Integer num) {
        boolean z;
        synchronized (this) {
            this.c.s.a(num);
            z = !jq.a(this.b.t, num);
            if (z) {
                this.b.t = num;
            }
        }
        return z;
    }

    public final boolean b(Integer num) {
        boolean z;
        synchronized (this) {
            this.c.t.a(num);
            z = !jq.a(this.b.u, num);
            if (z) {
                this.b.u = num;
            }
        }
        return z;
    }

    public final boolean a(int i, String str) {
        boolean z;
        synchronized (this) {
            z = false;
            try {
                if (i == 1) {
                    this.c.u.a(str);
                    z = !jq.a(this.b.v, str);
                    if (z) {
                        this.b.v = str;
                    }
                } else if (i == 2) {
                    this.c.v.a(str);
                    z = !jq.a(this.b.w, str);
                    if (z) {
                        this.b.w = str;
                    }
                } else if (i == 3) {
                    this.c.w.a(str);
                    z = !jq.a(this.b.x, str);
                    if (z) {
                        this.b.x = str;
                    }
                } else if (i == 4) {
                    this.c.x.a(str);
                    z = !jq.a(this.b.y, str);
                    if (z) {
                        this.b.y = str;
                    }
                } else if (i == 5) {
                    this.c.y.a(str);
                    z = !jq.a(this.b.z, str);
                    if (z) {
                        this.b.z = str;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final Set<String> e() {
        HashSet hashSet;
        synchronized (this) {
            hashSet = new HashSet(this.b.A);
        }
        return hashSet;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0034 A[Catch: all -> 0x0044, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x0042, B:7:0x0034), top: B:13:0x0003 }] */
    public final void a(Set<String> set) {
        synchronized (this) {
            if (set != null) {
                if (!set.isEmpty()) {
                    this.c.z.a(Base64.encodeToString(fh.c.b(new fh(new ArrayList(set))), 2));
                    this.b.A.clear();
                    this.b.A.addAll(set);
                } else {
                    this.c.z.c();
                    this.b.A.clear();
                }
            } else {
                this.c.z.c();
                this.b.A.clear();
            }
            throw th;
        }
    }

    public final boolean c(String str) {
        synchronized (this) {
            for (int size = this.b.g.size() - 1; size >= 0; size--) {
                ff ffVar = this.b.g.get(size);
                if (ffVar.f.equals(str)) {
                    ff.a aVarB = ffVar.b();
                    aVarB.e = Long.valueOf(System.currentTimeMillis());
                    this.b.g.set(size, aVarB.b());
                    g();
                    return true;
                }
            }
            return false;
        }
    }

    public final boolean f() {
        return ((Boolean) jq.b(this.b.B, fi.r)).booleanValue();
    }

    public final boolean a(boolean z) {
        boolean z2;
        synchronized (this) {
            this.c.C.a(z);
            z2 = z != ((Boolean) jq.b(this.b.B, fi.r)).booleanValue();
            this.b.B = Boolean.valueOf(z);
        }
        return z2;
    }
}
