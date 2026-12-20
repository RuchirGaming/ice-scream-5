package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1612kh {
    private final Qe a;
    private final InterfaceC1900vh b;
    private final C1693nh c;
    private long d;
    private long e;
    private AtomicLong f;
    private boolean g;
    private volatile a h;
    private long i;
    private long j;
    private C1441dy k;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kh$a */
    static class a {
        private final String a;
        private final String b;
        private final String c;
        private final String d;
        private final String e;
        private final int f;
        private final int g;

        a(JSONObject jSONObject) {
            this.a = jSONObject.optString("analyticsSdkVersionName", null);
            this.b = jSONObject.optString("kitBuildNumber", null);
            this.c = jSONObject.optString("appVer", null);
            this.d = jSONObject.optString("appBuild", null);
            this.e = jSONObject.optString("osVer", null);
            this.f = jSONObject.optInt("osApiLev", -1);
            this.g = jSONObject.optInt("attribution_id", 0);
        }

        boolean a(C1650ls c1650ls) {
            return TextUtils.equals(c1650ls.b(), this.a) && TextUtils.equals(c1650ls.l(), this.b) && TextUtils.equals(c1650ls.f(), this.c) && TextUtils.equals(c1650ls.c(), this.d) && TextUtils.equals(c1650ls.r(), this.e) && this.f == c1650ls.q() && this.g == c1650ls.G();
        }

        public String toString() {
            return "SessionRequestParams{mKitVersionName='" + this.a + "', mKitBuildNumber='" + this.b + "', mAppVersion='" + this.c + "', mAppBuild='" + this.d + "', mOsVersion='" + this.e + "', mApiLevel=" + this.f + ", mAttributionId=" + this.g + '}';
        }
    }

    C1612kh(Qe qe, InterfaceC1900vh interfaceC1900vh, C1693nh c1693nh) {
        this(qe, interfaceC1900vh, c1693nh, new C1441dy());
    }

    private long d(long j) {
        return TimeUnit.MILLISECONDS.toSeconds(j - this.e);
    }

    private boolean i() {
        a aVarJ = j();
        if (aVarJ != null) {
            return aVarJ.a(this.a.p());
        }
        return false;
    }

    private a j() {
        if (this.h == null) {
            synchronized (this) {
                if (this.h == null) {
                    try {
                        String asString = this.a.l().a(b(), f()).getAsString("report_request_parameters");
                        if (!TextUtils.isEmpty(asString)) {
                            this.h = new a(new JSONObject(asString));
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        return this.h;
    }

    private void k() {
        this.e = this.c.a(this.k.c());
        this.d = this.c.c(-1L);
        this.f = new AtomicLong(this.c.b(0L));
        this.g = this.c.a(true);
        long jE = this.c.e(0L);
        this.i = jE;
        this.j = this.c.d(jE - this.e);
    }

    long a() {
        return Math.max(this.i - TimeUnit.MILLISECONDS.toSeconds(this.e), this.j);
    }

    public long b() {
        return this.d;
    }

    void c(long j) {
        InterfaceC1900vh interfaceC1900vh = this.b;
        long seconds = TimeUnit.MILLISECONDS.toSeconds(j);
        this.i = seconds;
        interfaceC1900vh.c(seconds).a();
    }

    protected int e() {
        return this.c.a(this.a.p().T());
    }

    protected EnumC1952xh f() {
        return this.c.a();
    }

    boolean g() {
        return this.g && b() > 0;
    }

    synchronized void h() {
        this.b.clear();
        this.h = null;
    }

    public String toString() {
        return "Session{mId=" + this.d + ", mInitTime=" + this.e + ", mCurrentReportId=" + this.f + ", mSessionRequestParams=" + this.h + ", mSleepStartSeconds=" + this.i + '}';
    }

    C1612kh(Qe qe, InterfaceC1900vh interfaceC1900vh, C1693nh c1693nh, C1441dy c1441dy) {
        this.a = qe;
        this.b = interfaceC1900vh;
        this.c = c1693nh;
        this.k = c1441dy;
        k();
    }

    boolean a(long j, long j2) {
        long j3 = this.i;
        return ((TimeUnit.MILLISECONDS.toSeconds(j2) > j3 ? 1 : (TimeUnit.MILLISECONDS.toSeconds(j2) == j3 ? 0 : -1)) < 0) || TimeUnit.MILLISECONDS.toSeconds(j) - j3 >= ((long) e()) || d(j) >= C1719oh.c;
    }

    boolean b(long j) {
        return ((this.d > 0L ? 1 : (this.d == 0L ? 0 : -1)) >= 0) && i() && (a(j, this.k.c()) ^ true);
    }

    long c() {
        return this.j;
    }

    long d() {
        long andIncrement = this.f.getAndIncrement();
        this.b.b(this.f.get()).a();
        return andIncrement;
    }

    long a(long j) {
        InterfaceC1900vh interfaceC1900vh = this.b;
        long jD = d(j);
        this.j = jD;
        interfaceC1900vh.a(jD);
        return this.j;
    }

    public void a(boolean z) {
        if (this.g != z) {
            this.g = z;
            this.b.a(z).a();
        }
    }
}
