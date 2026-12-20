package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.util.Base64;
import com.unity3d.ads.metadata.MediationMetaData;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Ta {
    private final JSONObject a;
    private final C1657lz b;
    private final Context c;
    private final C1686na d;

    public Ta(Context context) {
        this(context, new C1686na(context), new C1657lz());
    }

    private List<ResolveInfo> h() throws UnsupportedEncodingException {
        return C1818sd.a(this.c, new String(Base64.decode("YW5kcm9pZC5pbnRlbnQuYWN0aW9uLk1BSU4=", 0), com.google.android.exoplayer2.C.UTF8_NAME), new String(Base64.decode("YW5kcm9pZC5pbnRlbnQuY2F0ZWdvcnkuTEFVTkNIRVI=", 0), com.google.android.exoplayer2.C.UTF8_NAME));
    }

    private JSONArray i() throws JSONException {
        return new JSONArray(Build.SUPPORTED_ABIS);
    }

    private JSONArray j() {
        ArrayList arrayList = new ArrayList();
        if (!"unknown".equals(Build.CPU_ABI)) {
            arrayList.add(Build.CPU_ABI);
        }
        if (!"unknown".equals(Build.CPU_ABI2)) {
            arrayList.add(Build.CPU_ABI2);
        }
        return new JSONArray((Collection) arrayList);
    }

    private String k() throws UnsupportedEncodingException {
        Intent intent = new Intent(new String(Base64.decode("YW5kcm9pZC5pbnRlbnQuYWN0aW9uLk1BSU4=", 0), com.google.android.exoplayer2.C.UTF8_NAME));
        intent.addCategory(new String(Base64.decode("YW5kcm9pZC5pbnRlbnQuY2F0ZWdvcnkuSE9NRQ==", 0), com.google.android.exoplayer2.C.UTF8_NAME));
        ResolveInfo resolveInfoC = this.b.c(this.c, intent, 65536);
        if (resolveInfoC != null) {
            return resolveInfoC.activityInfo.applicationInfo.packageName;
        }
        return null;
    }

    private Set<String> l() throws UnsupportedEncodingException {
        return a(m());
    }

    private List<ResolveInfo> m() throws UnsupportedEncodingException {
        return C1818sd.a(this.c, new String(Base64.decode("YW5kcm9pZC5pbnRlbnQuYWN0aW9uLk1BSU4=", 0), com.google.android.exoplayer2.C.UTF8_NAME), new String(Base64.decode("YW5kcm9pZC5pbnRlbnQuY2F0ZWdvcnkuSE9NRQ==", 0), com.google.android.exoplayer2.C.UTF8_NAME));
    }

    Ta a(boolean z) throws JSONException, UnsupportedEncodingException {
        JSONObject jSONObject = (JSONObject) a((JSONObject) a(this.a, "dfid", new JSONObject()), "au", new JSONObject());
        JSONArray jSONArray = (JSONArray) a(jSONObject, "aun", new JSONArray());
        JSONArray jSONArray2 = (JSONArray) a(jSONObject, "ausf", new JSONArray());
        JSONArray jSONArray3 = (JSONArray) a(jSONObject, "audf", new JSONArray());
        JSONArray jSONArray4 = (JSONArray) a(jSONObject, "aulu", new JSONArray());
        JSONArray jSONArray5 = new JSONArray();
        JSONArray jSONArray6 = (JSONArray) a(jSONObject, "aul", new JSONArray());
        if (z) {
            a(jSONObject, "aufi", jSONArray5);
        }
        List<ResolveInfo> listM = m();
        Set<String> setA = a(listM);
        String strK = k();
        HashSet hashSet = new HashSet();
        Integer numValueOf = null;
        List<ResolveInfo> listH = h();
        listH.addAll(listM);
        Iterator<ResolveInfo> it = listH.iterator();
        int i = 0;
        while (it.hasNext()) {
            ApplicationInfo applicationInfo = it.next().activityInfo.applicationInfo;
            if (hashSet.add(applicationInfo.packageName)) {
                jSONArray.put(applicationInfo.packageName);
                JSONArray jSONArray7 = jSONArray;
                boolean z2 = (applicationInfo.flags & 1) == 1;
                jSONArray2.put(z2);
                JSONArray jSONArray8 = jSONArray2;
                jSONArray4.put(new File(applicationInfo.sourceDir).lastModified());
                jSONArray3.put(!applicationInfo.enabled);
                if (z) {
                    a(jSONArray5, z2, applicationInfo);
                }
                if (setA.contains(applicationInfo.packageName)) {
                    jSONArray6.put(i);
                }
                if (applicationInfo.packageName.equals(strK)) {
                    numValueOf = Integer.valueOf(i);
                }
                i++;
                jSONArray = jSONArray7;
                jSONArray2 = jSONArray8;
            }
        }
        jSONObject.putOpt("audl", numValueOf);
        return this;
    }

    Ta b() throws Exception {
        Set<String> setL = l();
        String strK = k();
        JSONObject jSONObject = (JSONObject) a((JSONObject) a(this.a, "dfid", new JSONObject()), "apps", new JSONObject());
        JSONArray jSONArray = (JSONArray) a(jSONObject, "names", new JSONArray());
        JSONArray jSONArray2 = (JSONArray) a(jSONObject, "system_flags", new JSONArray());
        JSONArray jSONArray3 = (JSONArray) a(jSONObject, "disabled_flags", new JSONArray());
        JSONArray jSONArray4 = (JSONArray) a(jSONObject, "first_install_time", new JSONArray());
        JSONArray jSONArray5 = (JSONArray) a(jSONObject, "last_update_time", new JSONArray());
        JSONArray jSONArray6 = (JSONArray) a(jSONObject, "launchers", new JSONArray());
        jSONObject.put(MediationMetaData.KEY_VERSION, 0);
        Integer numValueOf = null;
        int i = 0;
        for (PackageInfo packageInfo : C1818sd.a(this.c)) {
            jSONArray.put(packageInfo.packageName);
            jSONArray2.put((packageInfo.applicationInfo.flags & 1) == 1);
            jSONArray3.put(true ^ packageInfo.applicationInfo.enabled);
            a(jSONArray4, packageInfo);
            b(jSONArray5, packageInfo);
            if (setL.contains(packageInfo.packageName)) {
                jSONArray6.put(i);
            }
            if (packageInfo.packageName.equals(strK)) {
                numValueOf = Integer.valueOf(i);
            }
            i++;
        }
        jSONObject.putOpt("default_launcher", numValueOf);
        return this;
    }

    Ta c() throws JSONException {
        ((JSONObject) a(this.a, "dfid", new JSONObject())).put("boot_time", C1495fy.a() / 1000);
        return this;
    }

    Ta d() throws JSONException {
        ((JSONObject) a(this.a, "dfid", new JSONObject())).put("cpu_abis", C1818sd.a(21) ? i() : j());
        return this;
    }

    Ta e() throws JSONException {
        JSONObject jSONObject = (JSONObject) a(this.a, "dfid", new JSONObject());
        C1686na.a aVarA = this.d.a();
        jSONObject.put("tds", aVarA.a);
        jSONObject.put("fds", aVarA.b);
        return this;
    }

    Ta f() throws IllegalAccessException, JSONException {
        try {
            Object obj = Class.forName("kotlin.KotlinVersion").getDeclaredField("CURRENT").get(null);
            int iIntValue = ((Integer) obj.getClass().getDeclaredMethod("getMajor", new Class[0]).invoke(obj, new Object[0])).intValue();
            int iIntValue2 = ((Integer) obj.getClass().getDeclaredMethod("getMinor", new Class[0]).invoke(obj, new Object[0])).intValue();
            ((JSONObject) a(this.a, "dfid", new JSONObject())).put("kotlin_runtime", new JSONObject().put("major", iIntValue).put("minor", iIntValue2).put("patch", ((Integer) obj.getClass().getDeclaredMethod("getPatch", new Class[0]).invoke(obj, new Object[0])).intValue()));
        } catch (Throwable unused) {
        }
        return this;
    }

    public Ta g() {
        try {
            e();
            c();
        } catch (Throwable unused) {
        }
        f();
        return this;
    }

    public String toString() {
        return this.a.toString();
    }

    public Ta(Context context, C1686na c1686na, C1657lz c1657lz) {
        this.a = new JSONObject();
        this.c = context;
        this.d = c1686na;
        this.b = c1657lz;
    }

    private void b(JSONArray jSONArray, PackageInfo packageInfo) {
        jSONArray.put(TimeUnit.MILLISECONDS.toSeconds(packageInfo.lastUpdateTime));
    }

    private void a(JSONArray jSONArray, boolean z, ApplicationInfo applicationInfo) {
        if (z) {
            jSONArray.put(0);
            return;
        }
        PackageInfo packageInfoB = this.b.b(this.c, applicationInfo.packageName);
        if (packageInfoB == null) {
            jSONArray.put(0);
        } else {
            jSONArray.put(TimeUnit.MILLISECONDS.toSeconds(packageInfoB.firstInstallTime));
        }
    }

    private Set<String> a(List<ResolveInfo> list) {
        HashSet hashSet = new HashSet();
        Iterator<ResolveInfo> it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().activityInfo.applicationInfo.packageName);
        }
        return hashSet;
    }

    private void a(JSONArray jSONArray, PackageInfo packageInfo) {
        jSONArray.put(TimeUnit.MILLISECONDS.toSeconds(packageInfo.firstInstallTime));
    }

    static <T> T a(JSONObject jSONObject, String str, T t) throws JSONException {
        if (!jSONObject.has(str)) {
            jSONObject.put(str, t);
        }
        return (T) jSONObject.get(str);
    }

    public String a() {
        return this.a.toString();
    }
}
