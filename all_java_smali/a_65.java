package com.bytedance.sdk.adnet.face;

import com.bytedance.sdk.adnet.core.Header;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ICache.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public interface a {
    C0052a a(String str);

    void a();

    void a(String str, C0052a c0052a);

    /* JADX INFO: renamed from: com.bytedance.sdk.adnet.face.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ICache.java */
    public static class C0052a {
        public int a;
        public byte[] b;
        public String c;
        public long d;
        public long e;
        public long f;
        public long g;
        public Map<String, String> h = Collections.emptyMap();
        public List<Header> i;

        public boolean a() {
            return this.f < System.currentTimeMillis();
        }

        public boolean b() {
            return this.g < System.currentTimeMillis();
        }
    }
}
