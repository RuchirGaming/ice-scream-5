package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.adnet.core.m;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.e.o;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.q;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: FullScreenVideoCache.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class a {
    private static volatile a a;
    private final Context b;
    private final i c;
    private Map<com.bytedance.sdk.openadsdk.core.e.i, Long> d = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FullScreenVideoCache.java */
    interface InterfaceC0054a<T> {
        void a(boolean z, T t);
    }

    public void a(String str) {
        this.c.d(str);
    }

    public void a() {
        File[] fileArrListFiles;
        File file;
        File[] fileArrListFiles2;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                file = new File(this.b.getDataDir(), "shared_prefs");
            } else {
                file = new File(this.b.getDatabasePath("1").getParentFile().getParentFile(), "shared_prefs");
            }
            if (file.exists() && file.isDirectory() && (fileArrListFiles2 = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.1
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    if (file2 != null) {
                        return file2.getName().contains("sp_full_screen_video");
                    }
                    return false;
                }
            })) != null) {
                for (File file2 : fileArrListFiles2) {
                    try {
                        String strReplace = file2.getName().replace(".xml", "");
                        if (Build.VERSION.SDK_INT >= 24) {
                            this.b.deleteSharedPreferences(strReplace);
                        } else {
                            this.b.getSharedPreferences(strReplace, 0).edit().clear().apply();
                            com.bytedance.sdk.openadsdk.utils.k.c(file2);
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        try {
            File cacheDir = this.b.getCacheDir();
            if (cacheDir == null || !cacheDir.exists() || !cacheDir.isDirectory() || (fileArrListFiles = cacheDir.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.2
                @Override // java.io.FileFilter
                public boolean accept(File file3) {
                    if (file3 != null) {
                        return file3.getName().contains("full_screen_video_cache");
                    }
                    return false;
                }
            })) == null || fileArrListFiles.length <= 0) {
                return;
            }
            for (File file3 : fileArrListFiles) {
                try {
                    com.bytedance.sdk.openadsdk.utils.k.c(file3);
                } catch (Throwable unused3) {
                }
            }
        } catch (Throwable unused4) {
        }
    }

    public void a(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.e.i iVar) {
        a(adSlot);
        if (iVar != null) {
            try {
                this.c.a(adSlot.getCodeId(), iVar.ai().toString());
            } catch (Throwable unused) {
            }
        }
    }

    public AdSlot b(String str) {
        return this.c.e(str);
    }

    public void a(AdSlot adSlot) {
        this.c.a(adSlot);
    }

    public void b(AdSlot adSlot) {
        this.c.b(adSlot);
    }

    public AdSlot b() {
        return this.c.a();
    }

    public static a a(Context context) {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a(context);
                }
            }
        }
        return a;
    }

    private a(Context context) {
        Context contextA = context == null ? n.a() : context.getApplicationContext();
        this.b = contextA;
        this.c = new i(contextA, "sp_full_screen_video");
    }

    public String a(com.bytedance.sdk.openadsdk.core.e.i iVar) {
        if (iVar == null || iVar.B() == null || TextUtils.isEmpty(iVar.B().h())) {
            return null;
        }
        return a(iVar.B().h(), iVar.B().k(), String.valueOf(ag.d(iVar.S())));
    }

    public String a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = com.bytedance.sdk.openadsdk.utils.i.a(str);
        }
        File fileA = a(this.b, a(String.valueOf(str3), com.bytedance.sdk.openadsdk.multipro.b.b()), str2);
        if (fileA != null && fileA.exists() && fileA.isFile()) {
            return fileA.getAbsolutePath();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.core.e.i c(String str) {
        com.bytedance.sdk.openadsdk.core.e.i iVarA;
        long jB = this.c.b(str);
        boolean zC = this.c.c(str);
        if (!(System.currentTimeMillis() - jB < 10800000) || zC) {
            return null;
        }
        try {
            String strA = this.c.a(str);
            if (TextUtils.isEmpty(strA) || (iVarA = com.bytedance.sdk.openadsdk.core.b.a(new JSONObject(strA))) == null) {
                return null;
            }
            if (iVarA.x()) {
                return iVarA;
            }
            if (iVarA.B() == null) {
                return null;
            }
            o oVarB = iVarA.B();
            if (TextUtils.isEmpty(a(oVarB.h(), oVarB.k(), str))) {
                return null;
            }
            return iVarA;
        } catch (Exception unused) {
            return null;
        }
    }

    private String a(String str, boolean z) {
        if (z) {
            return "full_screen_video_cache_" + str + "/";
        }
        return "/full_screen_video_cache_" + str + "/";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, com.bytedance.sdk.openadsdk.core.e.i iVar, long j, m mVar) {
        Long lRemove = this.d.remove(iVar);
        long jElapsedRealtime = lRemove == null ? 0L : SystemClock.elapsedRealtime() - lRemove.longValue();
        com.bytedance.sdk.openadsdk.d.e.a(this.b, iVar, "fullscreen_interstitial_ad", z ? "load_video_success" : "load_video_error", ag.a(z, iVar, jElapsedRealtime, j, (z || mVar == null || mVar.c == null) ? null : mVar.c.getMessage()));
    }

    public void a(final com.bytedance.sdk.openadsdk.core.e.i iVar, final InterfaceC0054a<Object> interfaceC0054a) {
        this.d.put(iVar, Long.valueOf(SystemClock.elapsedRealtime()));
        if (iVar == null || iVar.B() == null || TextUtils.isEmpty(iVar.B().h())) {
            if (interfaceC0054a != null) {
                interfaceC0054a.a(false, null);
            }
            a(false, iVar, -1L, null);
            return;
        }
        String strH = iVar.B().h();
        String strK = iVar.B().k();
        if (TextUtils.isEmpty(strK)) {
            strK = com.bytedance.sdk.openadsdk.utils.i.a(strH);
        }
        final String str = strK;
        int iD = ag.d(iVar.S());
        String strA = a(String.valueOf(iD), com.bytedance.sdk.openadsdk.multipro.b.b());
        q.e("FullScreenVideoCache", "ritId:" + iD + ",cacheDirPath=" + strA);
        final File fileA = a(this.b, strA, str);
        com.bytedance.sdk.openadsdk.j.e.c().a(strH, new com.bytedance.sdk.adnet.b.b.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.3
            @Override // com.bytedance.sdk.adnet.b.c.a
            public void a(long j, long j2) {
            }

            @Override // com.bytedance.sdk.adnet.b.b.a
            public File a(String str2) {
                try {
                    File parentFile = fileA.getParentFile();
                    if (parentFile == null || !parentFile.exists()) {
                        return null;
                    }
                    return com.bytedance.sdk.openadsdk.core.g.b().n().a(str, parentFile);
                } catch (IOException e) {
                    q.e("FullScreenVideoCache", "datastoreGet throw IOException : " + e.toString());
                    return null;
                }
            }

            @Override // com.bytedance.sdk.adnet.b.b.a
            public void a(String str2, File file) {
                if (file != null) {
                    a.this.a(file);
                }
            }

            @Override // com.bytedance.sdk.adnet.b.b.a
            public File b(String str2) {
                return fileA;
            }

            @Override // com.bytedance.sdk.adnet.core.m.a
            public void a(m<File> mVar) {
                if (mVar != null && mVar.a != null && fileA.exists()) {
                    InterfaceC0054a interfaceC0054a2 = interfaceC0054a;
                    if (interfaceC0054a2 != null) {
                        interfaceC0054a2.a(true, null);
                    }
                    a.this.a(true, iVar, 0L, mVar);
                    return;
                }
                InterfaceC0054a interfaceC0054a3 = interfaceC0054a;
                if (interfaceC0054a3 != null) {
                    interfaceC0054a3.a(false, null);
                }
                a.this.a(false, iVar, mVar == null ? -3L : mVar.h, mVar);
            }

            @Override // com.bytedance.sdk.adnet.core.m.a
            public void b(m<File> mVar) {
                InterfaceC0054a interfaceC0054a2 = interfaceC0054a;
                if (interfaceC0054a2 != null) {
                    interfaceC0054a2.a(false, null);
                }
                a.this.a(false, iVar, mVar == null ? -2L : mVar.h, mVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(File file) {
        try {
            com.bytedance.sdk.openadsdk.core.g.b().n().a(file);
        } catch (IOException e) {
            q.e("FullScreenVideoCache", "trimFileCache IOException:" + e.toString());
        }
    }

    private File a(Context context, String str, String str2) {
        return com.bytedance.sdk.openadsdk.utils.k.a(context, com.bytedance.sdk.openadsdk.multipro.b.b(), str, str2);
    }
}
