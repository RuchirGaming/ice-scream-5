package com.yandex.metrica.impl.ob;

import android.content.Context;
import com.applovin.impl.sdk.utils.JsonUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
@Deprecated
public class Do extends Bo {
    private static final Io g = new Io("SESSION_SLEEP_START_");
    private static final Io h = new Io("SESSION_ID_");
    private static final Io i = new Io("SESSION_COUNTER_ID_");
    private static final Io j = new Io("SESSION_INIT_TIME_");
    private static final Io k = new Io("SESSION_ALIVE_TIME_");
    private static final Io l = new Io("SESSION_IS_ALIVE_REPORT_NEEDED_");
    private static final Io m = new Io("BG_SESSION_ID_");
    private static final Io n = new Io("BG_SESSION_SLEEP_START_");
    private static final Io o = new Io("BG_SESSION_COUNTER_ID_");
    private static final Io p = new Io("BG_SESSION_INIT_TIME_");
    private static final Io q = new Io("COLLECT_INSTALLED_APPS_");
    private static final Io r = new Io("IDENTITY_SEND_TIME_");
    private static final Io s = new Io("USER_INFO_");
    private static final Io t = new Io("REFERRER_");

    @Deprecated
    public static final Io u = new Io("APP_ENVIRONMENT");

    @Deprecated
    public static final Io v = new Io("APP_ENVIRONMENT_REVISION");
    private static final Io w = new Io("APP_ENVIRONMENT_");
    private static final Io x = new Io("APP_ENVIRONMENT_REVISION_");
    private Io A;
    private Io B;
    private Io C;
    private Io D;
    private Io E;
    private Io F;
    private Io G;
    private Io H;
    private Io I;
    private Io J;
    private Io K;
    private Io L;
    private Io M;
    private Io N;
    private Io y;
    private Io z;

    public Do(Context context, String str) {
        super(context, str);
        this.y = new Io(g.b(), b());
        this.z = new Io(h.b(), b());
        this.A = new Io(i.b(), b());
        this.B = new Io(j.b(), b());
        this.C = new Io(k.b(), b());
        this.D = new Io(l.b(), b());
        this.E = new Io(m.b(), b());
        this.F = new Io(n.b(), b());
        this.G = new Io(o.b(), b());
        this.H = new Io(p.b(), b());
        this.I = new Io(r.b(), b());
        this.J = new Io(q.b(), b());
        this.K = new Io(s.b(), b());
        this.L = new Io(t.b(), b());
        this.M = new Io(w.b(), b());
        this.N = new Io(x.b(), b());
        a(-1);
        c(0);
        b(0);
    }

    public long a(long j2) {
        return a(this.H.a(), j2);
    }

    public long b(long j2) {
        return a(this.G.a(), j2);
    }

    public long c(long j2) {
        return a(this.E.a(), j2);
    }

    @Override // com.yandex.metrica.impl.ob.Bo
    protected String c() {
        return "_boundentrypreferences";
    }

    public long d(long j2) {
        return a(this.F.a(), j2);
    }

    public long e(long j2) {
        return a(this.B.a(), j2);
    }

    public long f(long j2) {
        return a(this.A.a(), j2);
    }

    public long g(long j2) {
        return a(this.z.a(), j2);
    }

    public long h(long j2) {
        return a(this.y.a(), j2);
    }

    public long i(long j2) {
        return a(this.I.a(), j2);
    }

    public Do j() {
        return (Do) a(this.L.a());
    }

    private long a(String str, long j2) {
        return this.d.getLong(str, j2);
    }

    public String b(String str) {
        return this.d.getString(this.L.a(), str);
    }

    public String c(String str) {
        return this.d.getString(this.K.a(), str);
    }

    public C1658m.a e() {
        synchronized (this) {
            if (!this.d.contains(this.M.a()) || !this.d.contains(this.N.a())) {
                return null;
            }
            return new C1658m.a(this.d.getString(this.M.a(), JsonUtils.EMPTY_JSON), this.d.getLong(this.N.a(), 0L));
        }
    }

    public Boolean f() {
        int i2 = this.d.getInt(this.J.a(), -1);
        if (i2 != 0) {
            return i2 != 1 ? null : true;
        }
        return false;
    }

    public boolean g() {
        return this.d.contains(this.B.a()) || this.d.contains(this.C.a()) || this.d.contains(this.D.a()) || this.d.contains(this.y.a()) || this.d.contains(this.z.a()) || this.d.contains(this.A.a()) || this.d.contains(this.H.a()) || this.d.contains(this.F.a()) || this.d.contains(this.E.a()) || this.d.contains(this.G.a()) || this.d.contains(this.M.a()) || this.d.contains(this.K.a()) || this.d.contains(this.L.a()) || this.d.contains(this.I.a());
    }

    public Do h() {
        return this.d.contains(this.J.a()) ? (Do) a(this.J.a()) : this;
    }

    public void i() {
        this.d.edit().remove(this.H.a()).remove(this.G.a()).remove(this.E.a()).remove(this.F.a()).remove(this.B.a()).remove(this.A.a()).remove(this.z.a()).remove(this.y.a()).remove(this.D.a()).remove(this.C.a()).remove(this.K.a()).remove(this.M.a()).remove(this.N.a()).remove(this.L.a()).remove(this.I.a()).apply();
    }

    private void b(int i2) {
        Jo.a(this.d, this.A.a(), i2);
    }

    private void c(int i2) {
        Jo.a(this.d, this.y.a(), i2);
    }

    public Boolean a(boolean z) {
        return Boolean.valueOf(this.d.getBoolean(this.D.a(), z));
    }

    public Do a(C1658m.a aVar) {
        synchronized (this) {
            a(this.M.a(), aVar.a);
            a(this.N.a(), Long.valueOf(aVar.b));
        }
        return this;
    }

    private void a(int i2) {
        Jo.a(this.d, this.C.a(), i2);
    }
}
