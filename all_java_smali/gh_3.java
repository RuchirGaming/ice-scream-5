package com.inmobi.media;

import android.util.Base64;
import com.ironsource.sdk.constants.Constants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: NetworkRequest.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class gh {
    private static final String a = gh.class.getSimpleName();
    private String b;
    private hy c;
    private byte[] d;
    private byte[] e;
    private boolean f;
    protected Map<String, String> g;
    protected Map<String, String> h;
    protected Map<String, String> i;
    protected JSONObject j;
    String k;
    String l;
    public int m;
    public int n;
    public boolean o;
    boolean p;
    public boolean q;
    long r;
    boolean s;
    public boolean t;
    protected boolean u;
    protected String v;
    public boolean w;
    private fm x;

    public gh(String str, String str2, hy hyVar) {
        this(str, str2, false, hyVar, false, false, "application/x-www-form-urlencoded");
    }

    public gh(String str, String str2) {
        this(str, str2, false, null, false, false, "application/x-www-form-urlencoded");
        this.f = false;
    }

    public gh(String str, String str2, boolean z, hy hyVar, boolean z2, String str3) {
        this(str, str2, z, hyVar, false, z2, str3);
    }

    public gh(String str, String str2, boolean z, hy hyVar, boolean z2, boolean z3, String str3) {
        this.g = new HashMap();
        this.m = 60000;
        this.n = 60000;
        this.o = true;
        this.q = true;
        this.r = -1L;
        this.t = false;
        this.f = true;
        this.u = false;
        this.v = gu.f();
        this.w = true;
        this.k = str;
        this.b = str2;
        this.p = z;
        this.c = hyVar;
        this.g.put("User-Agent", gu.i());
        this.s = z2;
        this.t = z3;
        if ("GET".equals(str)) {
            this.h = new HashMap();
        } else if ("POST".equals(str)) {
            this.i = new HashMap();
            this.j = new JSONObject();
        }
        this.l = str3;
    }

    protected final fm c() {
        if (this.x == null) {
            this.x = (fm) fb.a("pk", this.v, null);
        }
        return this.x;
    }

    public final boolean d() {
        return this.r != -1;
    }

    public final void a(Map<String, String> map) {
        if (map != null) {
            this.g.putAll(map);
        }
    }

    public final void b(Map<String, String> map) {
        if (map != null) {
            this.h.putAll(map);
        }
    }

    public final void c(Map<String, String> map) {
        this.i.putAll(map);
    }

    public final Map<String, String> e() {
        hb.a(this.g);
        return this.g;
    }

    public final String f() {
        String strB;
        String str = this.b;
        if (this.h == null || (strB = b()) == null || strB.trim().length() == 0) {
            return str;
        }
        if (!str.contains("?")) {
            str = str + "?";
        }
        if (!str.endsWith(Constants.RequestParameters.AMPERSAND) && !str.endsWith("?")) {
            str = str + Constants.RequestParameters.AMPERSAND;
        }
        return str + strB;
    }

    public void a() {
        JSONObject jSONObjectB;
        hl.g();
        this.t = hl.a(this.t);
        if (this.q) {
            if ("GET".equals(this.k)) {
                e(this.h);
            } else if ("POST".equals(this.k)) {
                e(this.i);
            }
        }
        if (this.f && (jSONObjectB = hl.b()) != null) {
            if ("GET".equals(this.k)) {
                this.h.put("consentObject", jSONObjectB.toString());
            } else if ("POST".equals(this.k)) {
                this.i.put("consentObject", jSONObjectB.toString());
            }
        }
        if (this.w) {
            if ("GET".equals(this.k)) {
                this.h.put("u-appsecure", Byte.toString(hh.a().d));
            } else if ("POST".equals(this.k)) {
                this.i.put("u-appsecure", Byte.toString(hh.a().d));
            }
        }
    }

    private String b() {
        hb.a(this.h);
        return hb.a(this.h, Constants.RequestParameters.AMPERSAND);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    public final String g() {
        byte b;
        String str = this.l;
        int iHashCode = str.hashCode();
        if (iHashCode != -1485569826) {
            if (iHashCode == -43840953 && str.equals("application/json")) {
                b = 0;
            } else {
                b = -1;
            }
        } else if (str.equals("application/x-www-form-urlencoded")) {
            b = 1;
        } else {
            b = -1;
        }
        if (b == 0) {
            return this.j.toString();
        }
        if (b != 1) {
            return "";
        }
        hb.a(this.i);
        String strA = hb.a(this.i, Constants.RequestParameters.AMPERSAND);
        if (!this.p) {
            return strA;
        }
        this.d = hg.a(16);
        byte[] bArrA = hg.a();
        this.e = bArrA;
        byte[] bArr = this.d;
        fm fmVarC = c();
        byte[] bArrA2 = hg.a(8);
        HashMap map = new HashMap();
        map.put("sm", hg.a(strA, bArrA, bArr, bArrA2, fmVarC.m, fmVarC.e));
        map.put("sn", fmVarC.ver);
        return hb.a(map, Constants.RequestParameters.AMPERSAND);
    }

    public final void a(boolean z) {
        this.u = z;
    }

    private void e(Map<String, String> map) {
        map.putAll(hh.a().c);
        map.putAll(hi.a(this.u));
        map.putAll(hm.a());
        d(map);
    }

    protected final void d(Map<String, String> map) {
        hy hyVar = this.c;
        if (hyVar != null) {
            map.putAll(hyVar.a());
        }
    }

    public final byte[] a(byte[] bArr) {
        try {
            return hg.a(Base64.decode(bArr, 0), this.e, this.d);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final long h() {
        long length = 0;
        try {
            if ("GET".equals(this.k)) {
                length = 0 + ((long) b().length());
            } else if ("POST".equals(this.k)) {
                length = ((long) g().length()) + 0;
            }
        } catch (Exception unused) {
        }
        return length;
    }
}
