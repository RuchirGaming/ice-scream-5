package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1749pl {
    private final C1657lz a = new C1657lz();

    private void b(Context context, String str, String str2) {
        Ia.a(context, str, str2);
    }

    public void a(Context context, C1697nl c1697nl, C1726oo c1726oo) {
        try {
            C1723ol c1723olB = b(context);
            String strA = null;
            if (c1723olB != null && c1723olB.a() != null) {
                strA = c1723olB.a().a();
            }
            String strC = new C1723ol(c1697nl, new C1775ql(context, strA, c1726oo), System.currentTimeMillis()).c();
            if (a()) {
                c(context, strC);
            }
            b(context, "credentials.dat", strC);
        } catch (Throwable unused) {
        }
    }

    void c(Context context, String str) {
        Ia.b(context, "credentials.dat", str);
    }

    private C1723ol b(Context context) {
        C1723ol c1723olB;
        C1723ol c1723olA = a(context, context.getPackageName());
        if (c1723olA == null) {
            return null;
        }
        return (!a() || (c1723olB = b(context, context.getPackageName())) == null) ? c1723olA : c1723olB;
    }

    C1723ol b(Context context, String str) {
        return a(context, str, new File(context.getNoBackupFilesDir(), "credentials.dat"));
    }

    public C1697nl a(Context context) {
        C1723ol c1723olB = b(context);
        if (c1723olB == null) {
            return null;
        }
        return c1723olB.b();
    }

    boolean a() {
        return Ia.a();
    }

    C1723ol a(Context context, String str) {
        return a(context, str, context.getFileStreamPath("credentials.dat"));
    }

    private C1723ol a(Context context, String str, File file) {
        ApplicationInfo applicationInfoA = this.a.a(context, str, 8192);
        if (applicationInfoA != null) {
            return a(context, str, a(file, context.getApplicationInfo().dataDir, applicationInfoA.dataDir));
        }
        return null;
    }

    private C1723ol a(Context context, String str, String str2) {
        String strA;
        try {
            File file = new File(str2);
            if (file.exists() && (strA = Ia.a(context, file)) != null) {
                return new C1723ol(new JSONObject(strA), file.lastModified());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private String a(File file, String str, String str2) {
        return file.getAbsolutePath().replace(str, str2);
    }
}
