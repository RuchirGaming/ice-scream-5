package com.bytedance.sdk.openadsdk.core.widget.webview.a;

import android.webkit.WebResourceResponse;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.e.l;
import com.bytedance.sdk.openadsdk.core.e.m;
import com.bytedance.sdk.openadsdk.l.g;
import com.bytedance.sdk.openadsdk.utils.k;
import com.bytedance.sdk.openadsdk.utils.q;
import com.ironsource.sdk.constants.Events;
import java.io.File;
import java.io.FileInputStream;
import java.util.Set;

/* JADX INFO: compiled from: TTDynamic.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class a {
    public static void a() {
        b.a();
        d.a();
    }

    public static void b() {
        try {
            f.d();
            File fileF = b.f();
            if (fileF != null && fileF.exists()) {
                if (fileF.getParentFile() != null) {
                    k.c(fileF.getParentFile());
                } else {
                    k.c(fileF);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(i iVar) {
        d.a().a(iVar);
    }

    public static String c() {
        return c.c();
    }

    public static m a(String str) {
        return d.a().a(str);
    }

    public static Set<String> b(String str) {
        return d.a().b(str);
    }

    public static m b(i iVar) {
        if (iVar == null || iVar.z() == null) {
            return null;
        }
        m mVarA = d.a().a(iVar.z().b());
        if (mVarA != null) {
            mVarA.a(Long.valueOf(System.currentTimeMillis()));
            a(mVarA);
        }
        return mVarA;
    }

    private static void a(final m mVar) {
        com.bytedance.sdk.openadsdk.l.e.a(new g("_updateTmplTime") { // from class: com.bytedance.sdk.openadsdk.core.widget.webview.a.a.1
            @Override // java.lang.Runnable
            public void run() {
                c.a().a(mVar);
            }
        }, 10);
    }

    public static l d() {
        return b.a().d();
    }

    public static boolean e() {
        return b.a().c();
    }

    public static WebResourceResponse a(String str, e.a aVar) throws Throwable {
        File file;
        if (e()) {
            for (l.a aVar2 : d().d()) {
                if (aVar2.a() != null && aVar2.a().equals(str)) {
                    file = new File(b.f(), com.bytedance.sdk.openadsdk.utils.i.a(aVar2.a()));
                    String strA = com.bytedance.sdk.openadsdk.utils.i.a(file);
                    if (aVar2.b() == null || !aVar2.b().equals(strA)) {
                        break;
                    }
                }
            }
            file = null;
        } else {
            file = null;
        }
        if (file == null) {
            return null;
        }
        try {
            return new WebResourceResponse(aVar.a(), Events.CHARSET_FORMAT, new FileInputStream(file));
        } catch (Throwable th) {
            q.c("TTDynamic", "get html WebResourceResponse error", th);
            return null;
        }
    }
}
