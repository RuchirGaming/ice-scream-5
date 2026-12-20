package com.bytedance.sdk.adnet.core;

import com.bytedance.sdk.adnet.err.VAdError;
import java.util.Map;

/* JADX INFO: compiled from: Response.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class m<T> {
    public final T a;
    public final com.bytedance.sdk.adnet.face.a.C0052a b;
    public final VAdError c;
    public boolean d;
    public long e;
    public long f;
    public Map<String, Object> g;
    public long h;

    /* JADX INFO: compiled from: Response.java */
    public interface a<T> {
        void a(m<T> mVar);

        void b(m<T> mVar);
    }

    public static <T> m<T> a(T t, com.bytedance.sdk.adnet.face.a.C0052a c0052a) {
        return new m<>(t, c0052a);
    }

    public static <T> m<T> a(VAdError vAdError) {
        return new m<>(vAdError);
    }

    public boolean a() {
        return this.c == null;
    }

    private m(T t, com.bytedance.sdk.adnet.face.a.C0052a c0052a) {
        this.d = false;
        this.e = 0L;
        this.f = 0L;
        this.h = 0L;
        this.a = t;
        this.b = c0052a;
        this.c = null;
        if (c0052a != null) {
            this.h = c0052a.a;
        }
    }

    private m(VAdError vAdError) {
        this.d = false;
        this.e = 0L;
        this.f = 0L;
        this.h = 0L;
        this.a = null;
        this.b = null;
        this.c = vAdError;
        if (0 != 0 || vAdError == null) {
            return;
        }
        if (vAdError.networkResponse != null) {
            this.h = vAdError.networkResponse.a;
        } else {
            this.h = vAdError.getErrorCode();
        }
        com.bytedance.sdk.adnet.d.d.b("Response", "Response error code = " + this.h);
    }

    public m a(long j) {
        this.e = j;
        return this;
    }

    public m b(long j) {
        this.f = j;
        return this;
    }

    public String a(String str, String str2) {
        String str3;
        com.bytedance.sdk.adnet.face.a.C0052a c0052a = this.b;
        return (c0052a == null || c0052a.h == null || (str3 = this.b.h.get(str)) == null) ? str2 : str3;
    }
}
