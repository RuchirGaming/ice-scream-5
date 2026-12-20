package com.bytedance.sdk.openadsdk.core.widget.webview.a;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.e.l;
import com.bytedance.sdk.openadsdk.utils.i;
import com.bytedance.sdk.openadsdk.utils.q;
import com.ironsource.sdk.constants.Events;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: compiled from: Version.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class f {
    private static l a;

    public static void a() {
        FileInputStream fileInputStream;
        Throwable th;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                File file = new File(b.f(), "temp_pkg_info.json");
                Long lValueOf = Long.valueOf(file.length());
                if (lValueOf.longValue() > 0 && file.exists() && file.isFile()) {
                    byte[] bArr = new byte[lValueOf.intValue()];
                    fileInputStream = new FileInputStream(file);
                    try {
                        fileInputStream.read(bArr);
                        l lVarA = l.a(new JSONObject(new String(bArr, Events.CHARSET_FORMAT)));
                        if (lVarA != null) {
                            a = lVarA;
                            q.b("Version", "old version read success: " + a.b());
                        }
                        fileInputStream2 = fileInputStream;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            q.c("Version", "version init error", th);
                            if (fileInputStream == null) {
                                return;
                            } else {
                                fileInputStream.close();
                            }
                        } catch (Throwable th3) {
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException unused) {
                                }
                            }
                            throw th3;
                        }
                    }
                } else {
                    q.b("Version", "version pkg json file does not exist");
                }
                if (fileInputStream2 != null) {
                    fileInputStream2.close();
                }
            } catch (IOException unused2) {
            }
        } catch (Throwable th4) {
            fileInputStream = null;
            th = th4;
        }
    }

    public static synchronized l b() {
        return a;
    }

    public static synchronized void a(l lVar) {
        if (lVar != null) {
            if (lVar.e()) {
                a = lVar;
            }
        }
    }

    public static void c() {
        l lVar = a;
        if (lVar == null) {
            q.b("Version", "version save error1");
            return;
        }
        String strF = lVar.f();
        if (TextUtils.isEmpty(strF)) {
            q.b("Version", "version save error2");
            return;
        }
        File file = new File(b.f(), "temp_pkg_info.json");
        File file2 = new File(file + ".tmp");
        if (file2.exists()) {
            file2.delete();
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                try {
                    fileOutputStream2.write(strF.getBytes(Events.CHARSET_FORMAT));
                    if (file.exists()) {
                        file.delete();
                    }
                    file2.renameTo(file);
                    fileOutputStream2.close();
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    try {
                        q.c("Version", "version save error3", th);
                        if (fileOutputStream == null) {
                        } else {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th2) {
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th2;
                    }
                }
            } catch (IOException unused2) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static l.a a(String str) {
        if (!TextUtils.isEmpty(str) && b() != null && b().d() != null && b().e()) {
            for (l.a aVar : b().d()) {
                if (aVar.a() != null && aVar.a().equals(str)) {
                    return aVar;
                }
            }
        }
        return null;
    }

    public static boolean b(String str) {
        try {
            if (b() != null && !TextUtils.isEmpty(b().b())) {
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                String strB = b().b();
                String[] strArrSplit = str.split("\\.");
                String[] strArrSplit2 = strB.split("\\.");
                int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
                for (int i = 0; i < iMin; i++) {
                    int length = strArrSplit[i].length() - strArrSplit2[i].length();
                    if (length != 0) {
                        return length > 0;
                    }
                    int iCompareTo = strArrSplit[i].compareTo(strArrSplit2[i]);
                    if (iCompareTo > 0) {
                        return true;
                    }
                    if (iCompareTo < 0) {
                        return false;
                    }
                    if (i == iMin - 1) {
                        return strArrSplit.length > strArrSplit2.length;
                    }
                }
                return false;
            }
            return true;
        } catch (Throwable unused) {
        }
    }

    public static void d() {
        l lVarB = b();
        if (lVarB == null) {
            return;
        }
        File fileF = b.f();
        try {
            new File(fileF, "temp_pkg_info.json").delete();
        } catch (Throwable unused) {
        }
        if (lVarB.d() != null) {
            Iterator<l.a> it = lVarB.d().iterator();
            while (it.hasNext()) {
                try {
                    new File(fileF, i.a(it.next().a())).delete();
                } catch (Throwable unused2) {
                }
            }
        }
        a = null;
    }
}
