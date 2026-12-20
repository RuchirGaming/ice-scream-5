package com.yandex.metrica.impl.ob;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Jj extends Kj {
    public static final String c = null;

    @Deprecated
    public static final Io d = new Io("COLLECT_INSTALLED_APPS");
    private static final Io e = new Io("IDENTITY_SEND_TIME");
    private static final Io f = new Io("PERMISSIONS_CHECK_TIME");
    private static final Io g = new Io("USER_INFO");
    private static final Io h = new Io("PROFILE_ID");
    private static final Io i = new Io("APP_ENVIRONMENT");
    private static final Io j = new Io("APP_ENVIRONMENT_REVISION");
    private static final Io k = new Io("LAST_MIGRATION_VERSION");
    private static final Io l = new Io("LAST_APP_VERSION_WITH_FEATURES");
    private static final Io m = new Io("APPLICATION_FEATURES");
    private static final Io n = new Io("CURRENT_SESSION_ID");
    private static final Io o = new Io("ATTRIBUTION_ID");
    private static final Io p = new Io("LAST_STAT_SENDING_DISABLED_REPORTING_TIMESTAMP");
    private static final Io q = new Io("NEXT_EVENT_GLOBAL_NUMBER");
    private static final Io r = new Io("LAST_REQUEST_ID");
    private static final Io s = new Io("CERTIFICATES_SHA1_FINGERPRINTS");
    static final Io t = new Io("DEPRECATED_NATIVE_CRASHES_CHECKED");
    private static final Io u = new Io("REFERRER_HANDLED");
    private static final Gj v = new Gj();

    public Jj(Ni ni) {
        super(ni);
    }

    public int a(int i2) {
        return a(v.a(i2), 0);
    }

    public Jj b(long j2) {
        return (Jj) b(e.a(), j2);
    }

    public C1658m.a c() {
        C1658m.a aVar;
        synchronized (this) {
            aVar = new C1658m.a(a(i.a(), JsonUtils.EMPTY_JSON), a(j.a(), 0L));
        }
        return aVar;
    }

    public String d() {
        return a(m.a(), "");
    }

    public Jj e(long j2) {
        return (Jj) b(f.a(), j2);
    }

    public Jj f(String str) {
        return (Jj) b(m.a(), str);
    }

    public int g() {
        return a(q.a(), 0);
    }

    public int h() {
        return a(l.a(), -1);
    }

    public long i() {
        return a(k.a(), 0L);
    }

    public int j() {
        return a(r.a(), -1);
    }

    public long k() {
        return a(p.a(), 0L);
    }

    public long l() {
        return a(f.a(), 0L);
    }

    public String m() {
        return c(h.a());
    }

    public long n() {
        return a(n.a(), -1L);
    }

    public String o() {
        return a(g.a(), c);
    }

    public boolean p() {
        return a(t.a(), false);
    }

    public Jj q() {
        return (Jj) b(t.a(), true);
    }

    public Jj r() {
        return (Jj) b(u.a(), true);
    }

    public boolean s() {
        return a(u.a(), false);
    }

    public long a(long j2) {
        return a(e.a(), j2);
    }

    public Jj b(int i2) {
        return (Jj) b(o.a(), i2);
    }

    public Jj d(int i2) {
        return (Jj) b(l.a(), i2);
    }

    public String e(String str) {
        return a(new Io("SESSION_", str).a(), "");
    }

    public Jj f(long j2) {
        return (Jj) b(n.a(), j2);
    }

    public Jj g(String str) {
        return (Jj) b(h.a(), str);
    }

    public Jj h(String str) {
        return (Jj) b(g.a(), str);
    }

    public Jj a(int i2, int i3) {
        return (Jj) b(v.a(i2), i3);
    }

    public Jj d(long j2) {
        return (Jj) b(p.a(), j2);
    }

    public int e() {
        return a(o.a(), 1);
    }

    public List<String> f() {
        return a(s.a(), Collections.emptyList());
    }

    public Jj a(C1658m.a aVar) {
        synchronized (this) {
            b(i.a(), aVar.a);
            b(j.a(), aVar.b);
        }
        return this;
    }

    public Jj e(int i2) {
        return (Jj) b(r.a(), i2);
    }

    public Jj c(int i2) {
        return (Jj) b(q.a(), i2);
    }

    public Jj c(long j2) {
        return (Jj) b(k.a(), j2);
    }

    public Jj a(List<String> list) {
        return (Jj) b(s.a(), list);
    }

    public Jj c(String str, String str2) {
        return (Jj) b(new Io("SESSION_", str).a(), str2);
    }
}
