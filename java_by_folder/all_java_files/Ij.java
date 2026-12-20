package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ij extends Kj {

    @Deprecated
    static final Io c = new Io(IronSourceConstants.TYPE_UUID);
    static final Io d = new Io("UUID_RESULT");

    @Deprecated
    static final Io e = new Io("DEVICE_ID_POSSIBLE");

    @Deprecated
    static final Io f = new Io("DEVICE_ID");
    static final Io g = new Io("DEVICE_ID_RESULT");

    @Deprecated
    static final Io h = new Io("DEVICE_ID_HASH");
    static final Io i = new Io("DEVICE_ID_HASH_RESULT");

    @Deprecated
    static final Io j = new Io("AD_URL_GET");
    static final Io k = new Io("AD_URL_GET_RESULT");

    @Deprecated
    static final Io l = new Io("AD_URL_REPORT");
    static final Io m = new Io("AD_URL_REPORT_RESULT");
    static final Io n = new Io("CUSTOM_HOSTS");
    static final Io o = new Io("SERVER_TIME_OFFSET");
    static final Io p = new Io("STARTUP_REQUEST_TIME");

    @Deprecated
    static final Io q = new Io("CLIDS");
    static final Io r = new Io("RESPONSE_CLIDS_RESULT");
    static final Io s = new Io("CLIENT_CLIDS");
    static final Io t = new Io("REFERRER");
    static final Io u = new Io("DEFERRED_DEEP_LINK_WAS_CHECKED");
    static final Io v = new Io("REFERRER_FROM_PLAY_SERVICES_WAS_CHECKED");
    static final Io w = new Io("DEPRECATED_NATIVE_CRASHES_CHECKED");
    static final Io x = new Io("API_LEVEL");
    static final Io y = new Io("ADS_REQUESTED_CONTEXT");
    static final Io z = new Io("CONTEXT_HISTORY");
    static final Io A = new Io("ACCESS_CONFIG");
    static final Io B = new Io("LAST_UI_CONTEXT_ID");
    static final Io C = new Io(IronSourceConstants.TYPE_GAID);
    static final Io D = new Io("HOAID");
    static final Io E = new Io("CLIENT_CLIDS_CHANGED_AFTER_LAST_IDENTIFIERS_UPDATE");

    public Ij(Ni ni) {
        super(ni);
    }

    private Ra t(String str) {
        Ra raA;
        try {
            String strA = a(str, (String) null);
            raA = strA != null ? Lx.a(new JSONObject(strA)) : null;
        } catch (Throwable unused) {
        }
        return raA == null ? new Ra(null, Na.UNKNOWN, "no identifier in preferences") : raA;
    }

    public long a(long j2) {
        return a(x.a(), j2);
    }

    public boolean b(boolean z2) {
        return a(E.a(), z2);
    }

    public Ra c() {
        return t(k.a());
    }

    public Ra d() {
        return t(m.a());
    }

    @Deprecated
    public String e(String str) {
        return a(j.a(), str);
    }

    @Deprecated
    public String f(String str) {
        return a(l.a(), str);
    }

    public Ra g() {
        return t(i.a());
    }

    public Ra h() {
        return t(g.a());
    }

    public Ra i() {
        return t(C.a());
    }

    public Ra j() {
        return t(D.a());
    }

    @Deprecated
    public String k(String str) {
        return a(c.a(), str);
    }

    public String l() {
        return a(t.a(), (String) null);
    }

    public Ra m() {
        return t(r.a());
    }

    @Deprecated
    public Ij n(String str) {
        return (Ij) b(q.a(), str);
    }

    public Ra o() {
        return t(d.a());
    }

    public boolean p() {
        return a(u.a(), false);
    }

    public boolean q() {
        return a(v.a(), false);
    }

    public Ij r(String str) {
        return (Ij) b(t.a(), str);
    }

    @Deprecated
    public Ij s(String str) {
        return (Ij) b(c.a(), str);
    }

    public Ij a(Ra ra) {
        return a(k.a(), ra);
    }

    public Ij b(Ra ra) {
        return a(m.a(), ra);
    }

    public long c(long j2) {
        return a(o.b(), j2);
    }

    public long d(long j2) {
        return a(p.a(), j2);
    }

    public Ij e(Ra ra) {
        return a(C.a(), ra);
    }

    public List<String> f() {
        String strA = a(n.a(), (String) null);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return Lx.b(strA);
    }

    @Deprecated
    public String g(String str) {
        return a(q.a(), str);
    }

    public Ij h(Ra ra) {
        return a(d.a(), ra);
    }

    @Deprecated
    public String i(String str) {
        return a(f.a(), str);
    }

    @Deprecated
    public String j(String str) {
        return a(h.a(), str);
    }

    @Deprecated
    public String k() {
        return a(e.a(), "");
    }

    @Deprecated
    public Ij l(String str) {
        return (Ij) b(j.a(), str);
    }

    @Deprecated
    public Ij m(String str) {
        return (Ij) b(l.a(), str);
    }

    public Xw n() {
        try {
            String strA = a(A.a(), (String) null);
            if (strA != null) {
                return Lx.c(new JSONObject(strA));
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public Ij o(String str) {
        return (Ij) b(s.a(), str);
    }

    @Deprecated
    public Ij p(String str) {
        return (Ij) b(f.a(), str);
    }

    @Deprecated
    public Ij q(String str) {
        return (Ij) b(e.a(), str);
    }

    public Ij r() {
        return (Ij) b(u.a(), true);
    }

    public Ij s() {
        return (Ij) b(v.a(), true);
    }

    public boolean a(boolean z2) {
        return a(y.a(), z2);
    }

    public Ij b(List<String> list) {
        return (Ij) b(n.a(), Lx.a(list));
    }

    public Ij c(Ra ra) {
        return a(i.a(), ra);
    }

    public Ij d(Ra ra) {
        return a(g.a(), ra);
    }

    public Ij e(long j2) {
        return (Ij) b(x.a(), j2);
    }

    public Ij g(Ra ra) {
        return a(r.a(), ra);
    }

    public Ij h(long j2) {
        return (Ij) b(p.a(), j2);
    }

    public Ij a(List<String> list) {
        return (Ij) b(z.a(), list);
    }

    public Ij c(boolean z2) {
        return (Ij) b(y.a(), z2);
    }

    public Ij d(boolean z2) {
        return (Ij) b(E.a(), z2);
    }

    public List<String> e() {
        LinkedList linkedList = new LinkedList();
        List<String> listA = a(z.a(), linkedList);
        return listA == null ? linkedList : listA;
    }

    public Ij f(Ra ra) {
        return a(D.a(), ra);
    }

    public Ij g(long j2) {
        return (Ij) b(o.a(), j2);
    }

    public String h(String str) {
        return a(s.a(), str);
    }

    public Ij a(Xw xw) {
        String string;
        if (xw != null) {
            try {
                string = Lx.a(xw).toString();
            } catch (Throwable unused) {
                string = null;
            }
        } else {
            string = null;
        }
        if (string != null) {
            b(A.a(), string);
        }
        return this;
    }

    public long b(long j2) {
        return a(B.a(), j2);
    }

    public Ij f(long j2) {
        return (Ij) b(B.a(), j2);
    }

    private Ij a(String str, Ra ra) {
        String string;
        if (ra != null) {
            try {
                string = Lx.a(ra).toString();
            } catch (Throwable unused) {
                string = null;
            }
        } else {
            string = null;
        }
        if (string != null) {
            b(str, string);
        }
        return this;
    }
}
