package com.inmobi.media;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: AppInfo.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class hh {
    private static final String e = hh.class.getSimpleName();
    public String a;
    public String b;
    public Map<String, String> c;
    public byte d;
    private String f;
    private String g;

    /* JADX INFO: compiled from: AppInfo.java */
    static class a {
        static final hh a = new hh(0);
    }

    /* synthetic */ hh(byte b) {
        this();
    }

    private hh() {
        this.c = new HashMap();
        Context contextC = gu.c();
        try {
            PackageManager packageManager = contextC.getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(contextC.getPackageName(), 128);
            if (applicationInfo != null) {
                this.a = applicationInfo.packageName;
                this.f = applicationInfo.loadLabel(packageManager).toString();
                this.b = packageManager.getInstallerPackageName(this.a);
            }
            PackageInfo packageInfo = packageManager.getPackageInfo(contextC.getPackageName(), 128);
            String string = null;
            if (packageInfo != null && ((string = packageInfo.versionName) == null || "".equals(string))) {
                if (Build.VERSION.SDK_INT < 28) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(packageInfo.versionCode);
                    string = sb.toString();
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(packageInfo.getLongVersionCode());
                    string = sb2.toString();
                }
            }
            if (string != null && !"".equals(string)) {
                this.g = string;
            }
        } catch (Exception unused) {
        }
        this.d = b();
        this.c.put("u-appbid", this.a);
        this.c.put("u-appdnm", this.f);
        this.c.put("u-appver", this.g);
        this.c.put("u-appsecure", Byte.toString(this.d));
    }

    public static hh a() {
        return a.a;
    }

    private static byte b() {
        try {
            return (Build.VERSION.SDK_INT < 23 || NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted()) ? (byte) 0 : (byte) 1;
        } catch (Exception unused) {
            return (byte) 2;
        }
    }
}
