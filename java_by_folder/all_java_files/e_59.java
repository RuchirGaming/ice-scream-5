package com.bytedance.sdk.openadsdk.k;

import android.content.Context;
import android.util.Log;
import com.bytedance.sdk.openadsdk.utils.q;
import java.util.Set;

/* JADX INFO: compiled from: Proxy.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class e {
    static volatile com.bytedance.sdk.openadsdk.k.a.b a;
    static volatile com.bytedance.sdk.openadsdk.k.a.c b;
    public static volatile boolean d;
    static volatile boolean f;
    public static volatile Integer i;
    private static volatile com.bytedance.sdk.openadsdk.k.b.c j;
    private static volatile Context k;
    public static final boolean c = q.c();
    static volatile boolean e = true;
    static volatile int g = 0;
    public static volatile int h = 3;

    public static Context a() {
        return k;
    }

    public static void a(boolean z) {
        e = z;
    }

    public static void b(boolean z) {
        f = z;
    }

    public static void a(int i2) {
        g = i2;
    }

    public static void a(com.bytedance.sdk.openadsdk.k.a.c cVar, Context context) {
        if (cVar == null || context == null) {
            throw new IllegalArgumentException("DiskLruCache and Context can't be null !!!");
        }
        k = context.getApplicationContext();
        if (b != null) {
            return;
        }
        com.bytedance.sdk.openadsdk.k.a.b bVar = a;
        if (bVar != null && bVar.a.getAbsolutePath().equals(cVar.a.getAbsolutePath())) {
            throw new IllegalArgumentException("DiskLruCache and DiskCache cannot use the same directory");
        }
        b = cVar;
        j = com.bytedance.sdk.openadsdk.k.b.c.a(context);
        b.a(new com.bytedance.sdk.openadsdk.k.a.c.a() { // from class: com.bytedance.sdk.openadsdk.k.e.1
            @Override // com.bytedance.sdk.openadsdk.k.a.c.a
            public void a(String str) {
                if (e.c) {
                    Log.i("TAG_PROXY_DiskLruCache", "new cache created: " + str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.k.a.c.a
            public void a(Set<String> set) {
                e.j.a(set, 0);
                if (e.c) {
                    Log.i("TAG_PROXY_DiskLruCache", "cache file removed, " + set);
                }
            }
        });
        f fVarA = f.a();
        fVarA.a(cVar);
        fVarA.a(j);
        d dVarC = d.c();
        dVarC.a(cVar);
        dVarC.a(j);
    }

    public static com.bytedance.sdk.openadsdk.k.a.c b() {
        return b;
    }

    public static com.bytedance.sdk.openadsdk.k.a.b c() {
        return a;
    }
}
