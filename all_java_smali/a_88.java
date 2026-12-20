package com.bytedance.sdk.openadsdk.core.video.b;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.adnet.core.m;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.l.e;
import com.bytedance.sdk.openadsdk.l.g;
import com.bytedance.sdk.openadsdk.utils.aj;
import com.bytedance.sdk.openadsdk.utils.k;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.s;
import com.ironsource.sdk.constants.Events;
import java.io.File;
import java.io.FileInputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: PlayableCache.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class a {
    private static volatile a a;
    private String b;
    private Map<i, b> c = Collections.synchronizedMap(new HashMap());
    private Map<String, JSONObject> d = Collections.synchronizedMap(new HashMap());
    private AtomicBoolean e = new AtomicBoolean(false);
    private Set<String> f = Collections.synchronizedSet(new HashSet());
    private Handler g = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.b.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PlayableCache.java */
    public interface InterfaceC0061a {
        void a(boolean z);
    }

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a();
                }
            }
        }
        return a;
    }

    private a() {
    }

    public boolean a(i iVar) {
        if (this.e.get() && iVar != null && iVar.B() != null && iVar.B().j() != null) {
            try {
                String strA = com.bytedance.sdk.openadsdk.utils.i.a(iVar.B().j());
                if (this.d.get(strA) == null) {
                    return false;
                }
                return e(new File(c(), strA));
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public void b() {
        if (this.e.get()) {
            return;
        }
        e.a(new g("PlayableCache_init") { // from class: com.bytedance.sdk.openadsdk.core.video.b.a.1
            @Override // java.lang.Runnable
            public void run() {
                File[] fileArrListFiles;
                try {
                    String strC = a.this.c();
                    if (!TextUtils.isEmpty(strC)) {
                        File file = new File(strC);
                        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                            for (File file2 : fileArrListFiles) {
                                try {
                                    a.this.a(a.this.a(file2), true);
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
                a.this.e.set(true);
            }
        }, 5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject a(File file, boolean z) {
        byte[] bArrD;
        String strA;
        try {
            if (!b(file) || (bArrD = k.d(file)) == null || bArrD.length <= 0) {
                return null;
            }
            if (TextUtils.equals(file.getName(), "tt_open_ad_sdk_check_res.dat")) {
                strA = com.bytedance.sdk.openadsdk.utils.a.b(new String(bArrD));
            } else {
                strA = com.bytedance.sdk.openadsdk.c.a.a(new String(bArrD), com.bytedance.sdk.openadsdk.core.a.a());
            }
            if (TextUtils.isEmpty(strA)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strA);
            if (z && jSONObject.length() > 0) {
                this.d.put(file.getParentFile().getName(), jSONObject);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File a(File file) {
        File file2 = new File(file, "tt_open_ad_sdk_check_res.dat");
        return b(file2) ? file2 : new File(file, "tt_open_ad_sdk_check_res.dat");
    }

    private boolean b(File file) {
        return file != null && file.exists() && file.isFile() && file.canRead();
    }

    public WebResourceResponse a(String str, String str2, String str3) {
        try {
            if (!this.e.get() || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
                return null;
            }
            try {
                if (str3.startsWith("http") && str3.contains("?")) {
                    str3 = str3.split("\\?")[0];
                    if (str3.endsWith("/")) {
                        str3 = str3.substring(0, str3.length() - 1);
                    }
                }
            } catch (Throwable unused) {
            }
            String strA = s.a(n.a(), str3);
            if (TextUtils.isEmpty(strA)) {
                return null;
            }
            String strA2 = com.bytedance.sdk.openadsdk.utils.i.a(str);
            if (TextUtils.isEmpty(strA2)) {
                return null;
            }
            File file = new File(c(), strA2);
            if (e(file)) {
                String strA3 = a(str2);
                if (TextUtils.isEmpty(strA3)) {
                    return null;
                }
                String strReplace = str3.replace(strA3, "");
                if (TextUtils.isEmpty(strReplace)) {
                    return null;
                }
                File file2 = new File(file, strReplace);
                if (a(strA2, strReplace, file2)) {
                    return new WebResourceResponse(strA, Events.CHARSET_FORMAT, new FileInputStream(file2));
                }
            }
        } catch (Throwable th) {
            q.c("PlayableCache", "playable intercept error: ", th);
        }
        return null;
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("\\?");
        if (strArrSplit != null && strArrSplit.length == 2) {
            if (strArrSplit[0] != null && strArrSplit[0].endsWith("/")) {
                str = str.substring(0, strArrSplit.length - 1);
            }
            if (strArrSplit[0] != null && strArrSplit[0].endsWith("index.html")) {
                str = strArrSplit[0];
            }
        }
        return str.replace("index.html", "");
    }

    private boolean a(String str, String str2, File file) {
        JSONObject jSONObject;
        String strOptString;
        return (file == null || !file.exists() || (jSONObject = this.d.get(str)) == null || (strOptString = jSONObject.optString(str2)) == null || !strOptString.equalsIgnoreCase(com.bytedance.sdk.openadsdk.utils.i.a(file))) ? false : true;
    }

    public void a(final i iVar, final InterfaceC0061a interfaceC0061a) {
        if (iVar == null || iVar.B() == null || TextUtils.isEmpty(iVar.B().j())) {
            com.bytedance.sdk.openadsdk.core.video.b.b.a(n.a(), iVar, -701, (String) null);
            a(interfaceC0061a, false);
            return;
        }
        final String strJ = iVar.B().j();
        if (this.f.contains(strJ)) {
            return;
        }
        this.c.put(iVar, new b().a(System.currentTimeMillis()));
        com.bytedance.sdk.openadsdk.core.video.b.b.a(n.a(), iVar);
        final String strA = com.bytedance.sdk.openadsdk.utils.i.a(strJ);
        final File file = new File(c(), strA);
        if (e(file)) {
            com.bytedance.sdk.openadsdk.core.video.b.b.a(n.a(), iVar, -702, (String) null);
            d(file);
            this.c.remove(iVar);
            a(interfaceC0061a, true);
            return;
        }
        try {
            k.c(file);
        } catch (Throwable unused) {
        }
        this.f.add(strJ);
        com.bytedance.sdk.openadsdk.j.e.c().a(strJ, new com.bytedance.sdk.adnet.b.b.a() { // from class: com.bytedance.sdk.openadsdk.core.video.b.a.2
            @Override // com.bytedance.sdk.adnet.b.b.a
            public File a(String str) {
                return null;
            }

            @Override // com.bytedance.sdk.adnet.b.c.a
            public void a(long j, long j2) {
            }

            @Override // com.bytedance.sdk.adnet.b.b.a
            public void a(String str, File file2) {
            }

            @Override // com.bytedance.sdk.adnet.b.b.a
            public File b(String str) {
                return new File(a.this.d(), strA + ".zip");
            }

            @Override // com.bytedance.sdk.adnet.core.m.a
            public void a(final m<File> mVar) {
                a.this.f.remove(strJ);
                final b bVar = (b) a.this.c.remove(iVar);
                if (bVar != null) {
                    bVar.b(System.currentTimeMillis());
                }
                if (mVar != null && mVar.a != null) {
                    e.a(new g("_downloadZip_onResponse") { // from class: com.bytedance.sdk.openadsdk.core.video.b.a.2.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public void run() {
                            long jB;
                            long j;
                            boolean z = true;
                            try {
                                if (bVar != null) {
                                    bVar.c(System.currentTimeMillis());
                                }
                                aj.a(((File) mVar.a).getAbsolutePath(), a.this.c());
                                if (bVar != null) {
                                    bVar.d(System.currentTimeMillis());
                                }
                                if (bVar != null) {
                                    long jA = bVar.a();
                                    jB = bVar.b();
                                    j = jA;
                                } else {
                                    jB = 0;
                                    j = 0;
                                }
                                com.bytedance.sdk.openadsdk.core.video.b.b.a(n.a(), iVar, j, jB);
                                a.this.c(file);
                                try {
                                    a.this.a(a.this.a(file), true);
                                } catch (Throwable unused2) {
                                }
                            } catch (Throwable th) {
                                q.c("PlayableCache", "unzip error: ", th);
                                com.bytedance.sdk.openadsdk.core.video.b.b.a(n.a(), iVar, -704, th.getMessage());
                                z = false;
                            }
                            try {
                                ((File) mVar.a).delete();
                            } catch (Throwable unused3) {
                            }
                            a.this.a(interfaceC0061a, z);
                        }
                    }, 5);
                    return;
                }
                int iIntValue = -700;
                if (mVar != null && mVar.h != 0) {
                    iIntValue = Long.valueOf(mVar.h).intValue();
                }
                com.bytedance.sdk.openadsdk.core.video.b.b.a(n.a(), iVar, iIntValue, (String) null);
                a.this.a(interfaceC0061a, false);
            }

            @Override // com.bytedance.sdk.adnet.core.m.a
            public void b(m<File> mVar) {
                a.this.f.remove(strJ);
                a.this.c.remove(iVar);
                int iIntValue = -700;
                String message = null;
                if (mVar != null) {
                    if (mVar.h != 0) {
                        iIntValue = Long.valueOf(mVar.h).intValue();
                    } else if (mVar.c != null && mVar.c.networkResponse != null && mVar.c.networkResponse.a != 0) {
                        iIntValue = mVar.c.networkResponse.a;
                    }
                    if (mVar.c != null) {
                        message = mVar.c.getMessage();
                    }
                }
                com.bytedance.sdk.openadsdk.core.video.b.b.a(n.a(), iVar, iIntValue, message);
                a.this.a(interfaceC0061a, false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final InterfaceC0061a interfaceC0061a, final boolean z) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (interfaceC0061a != null) {
                interfaceC0061a.a(z);
            }
        } else if (interfaceC0061a != null) {
            this.g.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.b.a.3
                @Override // java.lang.Runnable
                public void run() {
                    InterfaceC0061a interfaceC0061a2 = interfaceC0061a;
                    if (interfaceC0061a2 != null) {
                        interfaceC0061a2.a(z);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(File file) {
        d(file);
        try {
            com.bytedance.sdk.openadsdk.core.g.b().o().a(file);
        } catch (Throwable unused) {
        }
    }

    private void d(File file) {
        try {
            if (file.exists()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (file.setLastModified(jCurrentTimeMillis)) {
                    return;
                }
                file.renameTo(file);
                if (file.lastModified() < jCurrentTimeMillis) {
                    q.d("PlayableCache", "Last modified date " + new Date(file.lastModified()) + " is not set for file " + file.getAbsolutePath());
                }
            }
        } catch (Throwable unused) {
        }
    }

    private boolean e(File file) {
        String[] list;
        if (file == null || !file.isDirectory() || (list = file.list()) == null || list.length <= 0) {
            return false;
        }
        return Arrays.asList(list).contains("index.html");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c() {
        File file = new File(d(), "games");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String d() {
        if (TextUtils.isEmpty(this.b)) {
            try {
                File file = new File(n.a().getCacheDir(), "playable");
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.b = file.getAbsolutePath();
            } catch (Throwable th) {
                q.e("PlayableCache", "init root path error: " + th);
            }
        }
        return this.b;
    }

    /* JADX INFO: compiled from: PlayableCache.java */
    private static class b {
        long a;
        long b;
        long c;
        long d;

        private b() {
        }

        public long a() {
            return this.b - this.a;
        }

        public long b() {
            return this.d - this.c;
        }

        public b a(long j) {
            this.a = j;
            return this;
        }

        public b b(long j) {
            this.b = j;
            return this;
        }

        public b c(long j) {
            this.c = j;
            return this;
        }

        public b d(long j) {
            this.d = j;
            return this;
        }
    }
}
