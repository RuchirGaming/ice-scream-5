package com.bytedance.sdk.adnet.b;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.sdk.adnet.core.l;
import com.bytedance.sdk.adnet.core.m;
import com.bytedance.sdk.adnet.core.o;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: FileLoader.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class b {
    private final l c;
    private Context d;
    private final Handler b = new Handler(Looper.getMainLooper());
    private final Map<String, C0049b> a = Collections.synchronizedMap(new LinkedHashMap());

    /* JADX INFO: compiled from: FileLoader.java */
    public interface a extends c.a {
        File a(String str);

        void a(String str, File file);

        File b(String str);
    }

    public b(Context context, l lVar) {
        this.d = context;
        this.c = lVar;
    }

    public void a(String str, a aVar) {
        a(str, aVar, true);
    }

    public void a(String str, final a aVar, boolean z) {
        C0049b c0049b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (a(str) && (c0049b = this.a.get(str)) != null) {
            c0049b.a(aVar);
            return;
        }
        final File fileA = aVar.a(str);
        if (fileA != null && aVar != null) {
            this.b.post(new Runnable() { // from class: com.bytedance.sdk.adnet.b.b.1
                @Override // java.lang.Runnable
                public void run() {
                    aVar.a(fileA.length(), fileA.length());
                    aVar.a(m.a(fileA, (com.bytedance.sdk.adnet.face.a.C0052a) null));
                }
            });
        } else {
            a(b(str, aVar, z));
        }
    }

    private void a(C0049b c0049b) {
        if (c0049b == null) {
            return;
        }
        c0049b.a();
        this.a.put(c0049b.a, c0049b);
    }

    private boolean a(String str) {
        return this.a.containsKey(str);
    }

    private C0049b b(String str, a aVar, boolean z) {
        String absolutePath;
        File fileB = aVar != null ? aVar.b(str) : null;
        if (fileB == null) {
            absolutePath = new File(a(), new String(Base64.encode(str.getBytes(), 0))).getAbsolutePath();
        } else {
            absolutePath = fileB.getAbsolutePath();
        }
        return new C0049b(str, absolutePath, aVar, z);
    }

    private String a() {
        File file = new File(com.bytedance.sdk.adnet.a.b(this.d), "fileLoader");
        file.mkdirs();
        return file.getAbsolutePath();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.adnet.b.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FileLoader.java */
    class C0049b {
        String a;
        String b;
        List<a> c;
        boolean d;
        c e;

        C0049b(String str, String str2, a aVar, boolean z) {
            this.a = str;
            this.b = str2;
            this.d = z;
            a(aVar);
        }

        void a(a aVar) {
            if (aVar == null) {
                return;
            }
            if (this.c == null) {
                this.c = Collections.synchronizedList(new ArrayList());
            }
            this.c.add(aVar);
        }

        void a() {
            c cVar = new c(this.b, this.a, new c.a() { // from class: com.bytedance.sdk.adnet.b.b.b.1
                @Override // com.bytedance.sdk.adnet.b.c.a
                public void a(long j, long j2) {
                    if (C0049b.this.c != null) {
                        Iterator<a> it = C0049b.this.c.iterator();
                        while (it.hasNext()) {
                            try {
                                it.next().a(j, j2);
                            } catch (Throwable th) {
                                o.a(th, "file loader onDownloadProgress error", new Object[0]);
                            }
                        }
                    }
                }

                @Override // com.bytedance.sdk.adnet.core.m.a
                public void a(m<File> mVar) {
                    if (C0049b.this.c != null) {
                        for (a aVar : C0049b.this.c) {
                            try {
                                aVar.a(mVar);
                            } catch (Throwable th) {
                                o.a(th, "file loader onResponse error", new Object[0]);
                            }
                            try {
                                aVar.a(C0049b.this.a, mVar.a);
                            } catch (Throwable th2) {
                                o.a(th2, "file loader putFile error", new Object[0]);
                            }
                        }
                        C0049b.this.c.clear();
                    }
                    b.this.a.remove(C0049b.this.a);
                }

                @Override // com.bytedance.sdk.adnet.core.m.a
                public void b(m<File> mVar) {
                    if (C0049b.this.c != null) {
                        Iterator<a> it = C0049b.this.c.iterator();
                        while (it.hasNext()) {
                            try {
                                it.next().b(mVar);
                            } catch (Throwable th) {
                                o.a(th, "file loader onErrorResponse error", new Object[0]);
                            }
                        }
                        C0049b.this.c.clear();
                    }
                    b.this.a.remove(C0049b.this.a);
                }
            });
            this.e = cVar;
            cVar.setTag("FileLoader#" + this.a);
            b.this.c.a(this.e);
        }

        public boolean equals(Object obj) {
            if (obj instanceof C0049b) {
                return ((C0049b) obj).a.equals(this.a);
            }
            return super.equals(obj);
        }
    }
}
