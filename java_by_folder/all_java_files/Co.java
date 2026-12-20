package com.yandex.metrica.impl.ob;

import android.content.Context;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
@Deprecated
public class Co extends Bo {
    private static final Io g = new Io(IronSourceConstants.TYPE_UUID);
    private static final Io h = new Io("DEVICEID");
    private static final Io i = new Io("DEVICEID_2");
    private static final Io j = new Io("DEVICEID_3");
    private static final Io k = new Io("AD_URL_GET");
    private static final Io l = new Io("AD_URL_REPORT");
    private static final Io m = new Io("HOST_URL");
    private static final Io n = new Io("SERVER_TIME_OFFSET");
    private static final Io o = new Io("STARTUP_REQUEST_TIME");
    private static final Io p = new Io("CLIDS");
    private Io q;
    private Io r;
    private Io s;
    private Io t;
    private Io u;
    private Io v;
    private Io w;
    private Io x;
    private Io y;
    private Io z;

    public Co(Context context) {
        super(context, null);
        this.q = new Io(g.b());
        this.r = new Io(h.b());
        this.s = new Io(i.b());
        this.t = new Io(j.b());
        this.u = new Io(k.b());
        this.v = new Io(l.b());
        this.w = new Io(m.b());
        this.x = new Io(n.b());
        this.y = new Io(o.b());
        this.z = new Io(p.b());
    }

    public long a(long j2) {
        return this.d.getLong(this.x.b(), j2);
    }

    public String b(String str) {
        return this.d.getString(this.u.a(), str);
    }

    @Override // com.yandex.metrica.impl.ob.Bo
    protected String c() {
        return "_startupinfopreferences";
    }

    public String c(String str) {
        return this.d.getString(this.v.a(), str);
    }

    public String d(String str) {
        return this.d.getString(this.z.a(), str);
    }

    public String e(String str) {
        return this.d.getString(this.t.a(), str);
    }

    public String f(String str) {
        return this.d.getString(this.q.a(), str);
    }

    public String g() {
        return this.d.getString(this.s.a(), this.d.getString(this.r.a(), ""));
    }

    public long b(long j2) {
        return this.d.getLong(this.y.a(), j2);
    }

    public Co e() {
        return (Co) d();
    }

    public Map<String, ?> f() {
        return this.d.getAll();
    }
}
