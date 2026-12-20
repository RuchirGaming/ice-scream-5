package com.inmobi.media;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.base.Ascii;
import com.iab.omid.library.inmobi.adsession.VerificationScriptResource;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.ironsource.environment.TokenConstants;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.my.target.common.NavigationType;
import com.squareup.picasso.Picasso;
import com.tapjoy.TJAdUnitConstants;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AdUnit.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class r extends p implements aq.a, bc, cq, cy, fb.c, i, w {
    private WeakReference<a> A;
    private HashMap<Integer, Set<db>> C;
    private boolean D;
    private n E;
    private cr F;
    byte b;
    ez c;
    long e;
    public k g;
    byte h;
    public Handler i;
    boolean j;
    boolean k;
    boolean m;
    bw n;
    ao o;
    ap p;
    private WeakReference<Context> x;
    private io y;
    private aq z;
    static final String a = r.class.getSimpleName();
    private static HashSet<Byte> G = new HashSet<>(Arrays.asList((byte) 5, (byte) 53, Byte.valueOf(Ascii.DLE), (byte) 39, Byte.valueOf(Ascii.NAK)));
    protected ArrayList<n> d = new ArrayList<>();
    long f = 0;
    private long B = 0;
    boolean l = false;
    boolean q = false;
    int r = 0;
    int s = 0;
    long t = 0;
    TreeSet<Integer> u = new TreeSet<>();
    boolean v = false;
    private String H = null;
    final gw w = gw.a();
    private p I = new p() { // from class: com.inmobi.media.r.3
        @Override // com.inmobi.media.p
        public final void c(n nVar) {
            if (2 == r.this.j()) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.inmobi.media.r.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        r.this.f((byte) 2);
                        r.f(r.this);
                        r.this.O();
                    }
                });
            }
        }

        @Override // com.inmobi.media.p
        public final void d(n nVar) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.inmobi.media.r.3.2
                @Override // java.lang.Runnable
                public final void run() {
                    r.this.f((byte) 2);
                    r.this.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), false, (byte) 43);
                }
            });
        }

        @Override // com.inmobi.media.p
        public final void e(n nVar) {
            if (2 == r.this.j()) {
                r.this.Q();
            }
        }

        @Override // com.inmobi.media.p
        public final void g(n nVar) {
            if (2 == r.this.j()) {
                r.this.f((byte) 2);
                r.this.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), false, (byte) 42);
            }
        }

        @Override // com.inmobi.media.p
        public final io c_() {
            return r.this.y;
        }
    };

    /* JADX INFO: compiled from: AdUnit.java */
    public static abstract class a {
        public void a() {
        }

        public void a(int i, int i2, n nVar) {
        }

        public void a(AdMetaInfo adMetaInfo) {
        }

        public void a(InMobiAdRequestStatus inMobiAdRequestStatus) {
        }

        public void a(ao aoVar, ap apVar) {
        }

        public void a(r rVar, InMobiAdRequestStatus inMobiAdRequestStatus) {
        }

        public void a(r rVar, boolean z, InMobiAdRequestStatus inMobiAdRequestStatus) {
        }

        public void a(Map<Object, Object> map) {
        }

        public void a(boolean z) {
        }

        public void a(byte[] bArr) {
        }

        public void b() {
        }

        public void b(AdMetaInfo adMetaInfo) {
        }

        public void b(InMobiAdRequestStatus inMobiAdRequestStatus) {
        }

        public void b(r rVar, InMobiAdRequestStatus inMobiAdRequestStatus) {
        }

        public void b(Map<Object, Object> map) {
        }

        public void c() {
        }

        public void c(AdMetaInfo adMetaInfo) {
        }

        public void d() {
        }

        public void e() {
        }

        public void f() {
        }

        public boolean g() {
            return true;
        }

        public void h() {
        }

        public void i() {
        }

        public void j() {
        }

        public void k() {
        }
    }

    void P() {
    }

    void Q() {
    }

    public abstract void S();

    protected void a(ao aoVar, boolean z) {
    }

    void f(a aVar) {
    }

    void g(a aVar) {
    }

    public abstract String k();

    protected abstract byte l();

    Integer w() {
        return null;
    }

    static /* synthetic */ Set b(r rVar) {
        return rVar.e(0);
    }

    static /* synthetic */ boolean e(r rVar) {
        return rVar.f(0);
    }

    static /* synthetic */ boolean f(r rVar) {
        rVar.D = true;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0072  */
    public r(Context context, ao aoVar, a aVar) {
        io ioVarF;
        this.x = new WeakReference<>(context);
        this.o = aoVar;
        this.A = new WeakReference<>(aVar);
        String strF = gu.f();
        this.c = (ez) fb.a("ads", strF, this);
        fb.a("pk", strF, null);
        if ("AerServ".equals(this.o.a())) {
            ik ikVarB = im.b();
            ioVarF = ikVarB != null ? ikVarB.f() : null;
            ioVarF = ioVarF == null ? this.c.timeouts : ioVarF;
        }
        this.y = ioVarF;
        this.b = (byte) 0;
        this.z = new aq(this, this, this.o);
        this.C = new HashMap<>();
        this.h = (byte) -1;
        this.i = new Handler(Looper.getMainLooper());
        this.j = false;
        this.F = new cr(this);
    }

    final void a(Context context, ao aoVar, a aVar) {
        a(context);
        a(aVar);
        this.o = aoVar;
    }

    @Override // com.inmobi.media.fb.c
    public void a(fa faVar) {
        if (faVar instanceof ez) {
            this.c = (ez) faVar;
        }
    }

    public final Context h() {
        WeakReference<Context> weakReference = this.x;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public void a(Context context) {
        this.x = new WeakReference<>(context);
    }

    public final ao i() {
        return this.o;
    }

    public final byte j() {
        return this.b;
    }

    private Set<db> e(int i) {
        return this.C.get(Integer.valueOf(i));
    }

    protected Map<String, String> m() {
        return new HashMap();
    }

    final String n() {
        ai aiVarU = u();
        return aiVarU == null ? "unknown" : aiVarU.i();
    }

    public final ez o() {
        return this.c;
    }

    final a p() {
        a aVar = this.A.get();
        if (aVar == null) {
            ha.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
        }
        return aVar;
    }

    public final void a(a aVar) {
        this.A = new WeakReference<>(aVar);
    }

    public final boolean q() {
        ai aiVarU = u();
        return aiVarU != null && aiVarU.a(this.c.a(k()).timeToLive);
    }

    public final aq r() {
        if (this.z == null) {
            this.z = new aq(this, this, i());
        }
        return this.z;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    public h s() {
        byte b2;
        byte bJ = j();
        String strN = n();
        int iHashCode = strN.hashCode();
        if (iHashCode != -1084172778) {
            if (iHashCode == 3213227 && strN.equals(TJAdUnitConstants.String.HTML)) {
                b2 = 1;
            } else {
                b2 = -1;
            }
        } else if (strN.equals("inmobiJson")) {
            b2 = 2;
        } else {
            b2 = -1;
        }
        if (b2 == 1) {
            if (bJ == 0 || 1 == bJ || 3 == bJ) {
                return null;
            }
            return t();
        }
        if (b2 != 2 || bJ == 0 || 1 == bJ || 3 == bJ || 2 == bJ) {
            return null;
        }
        return this.g;
    }

    public n t() {
        return this.d.get(this.s);
    }

    private boolean f(int i) {
        ai aiVarB = b(i);
        return aiVarB != null && aiVarB.e();
    }

    public ai u() {
        return b(0);
    }

    public ai b(int i) {
        if (i > 0) {
            ap apVar = this.p;
            if (apVar == null) {
                return null;
            }
            return apVar.b().get(i);
        }
        ap apVar2 = this.p;
        if (apVar2 == null) {
            return null;
        }
        return apVar2.l();
    }

    private AdMetaInfo Y() {
        ai aiVarU = u();
        if (aiVarU == null) {
            return null;
        }
        return aiVarU.g();
    }

    final void b(a aVar) {
        AdMetaInfo adMetaInfoY = Y();
        if (adMetaInfoY == null) {
            a((byte) 3);
            aVar.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        } else {
            aVar.a(adMetaInfoY);
        }
    }

    final void c(a aVar) {
        AdMetaInfo adMetaInfoY = Y();
        if (adMetaInfoY == null) {
            aVar.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        } else {
            aVar.b(adMetaInfoY);
        }
    }

    final void d(a aVar) {
        AdMetaInfo adMetaInfoY = Y();
        if (adMetaInfoY == null) {
            a(aVar, (byte) 85);
        } else {
            aVar.c(adMetaInfoY);
        }
    }

    final void a(a aVar, byte b2) {
        c((int) b2);
        aVar.a();
    }

    final boolean a(ai aiVar, int i) {
        boolean z;
        final Context contextC;
        Map<String, Object> mapA;
        Application applicationD;
        try {
            JSONObject jSONObjectB = aiVar.b();
            String strI = aiVar.i();
            if ("unknown".equals(strI)) {
                return false;
            }
            String strK = aiVar.k();
            if (strK.length() != 0) {
                aiVar.b(strK.replace("@__imm_aft@", String.valueOf(System.currentTimeMillis() - this.e)));
                z = true;
            } else {
                z = false;
            }
            if ("mediationJson".equals(strI) || (contextC = gu.c()) == null) {
                return z;
            }
            if (this.C.get(Integer.valueOf(i)) == null) {
                this.C.put(Integer.valueOf(i), new HashSet());
            }
            if (this.C.get(Integer.valueOf(i)).isEmpty()) {
                if (this.c.viewability.moatEnabled && jSONObjectB.has("viewability") && (mapA = b.a(jSONObjectB.getJSONArray("viewability"))) != null && ((Boolean) mapA.get("enabled")).booleanValue() && (applicationD = gu.d()) != null) {
                    dp.a(applicationD);
                    db dbVar = new db((byte) 1);
                    dbVar.b = mapA;
                    this.C.get(Integer.valueOf(i)).add(dbVar);
                }
                if (this.c.viewability.omidConfig.omidEnabled && jSONObjectB.has("metaInfo")) {
                    JSONObject jSONObject = jSONObjectB.getJSONObject("metaInfo");
                    if (jSONObject.has("omsdkInfo")) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("omsdkInfo");
                        if (jSONObject2.has("omidEnabled") && jSONObject2.getBoolean("omidEnabled")) {
                            String string = jSONObject.has("creativeType") ? jSONObject.getString("creativeType") : "unknown";
                            this.i.post(new Runnable() { // from class: com.inmobi.media.r.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    eb.a.a.a(contextC.getApplicationContext(), r.this.c);
                                }
                            });
                            db dbVar2 = new db((byte) 3);
                            dbVar2.b = c.a(string, jSONObject2.optString("customReferenceData"), jSONObject2.optBoolean("isolateVerificationScripts"), jSONObject2.optJSONObject("macros"));
                            this.C.get(Integer.valueOf(i)).add(dbVar2);
                        }
                    }
                }
                if (jSONObjectB.has("tracking") && NavigationType.WEB.equals(jSONObjectB.getString("tracking"))) {
                    try {
                        this.h = (byte) 0;
                    } catch (IllegalArgumentException e) {
                        e = e;
                    } catch (JSONException e2) {
                        e = e2;
                        fq.a().a(new gq(e));
                        HashMap map = new HashMap();
                        map.put(IronSourceConstants.EVENTS_ERROR_CODE, (byte) 1);
                        map.put(IronSourceConstants.EVENTS_ERROR_REASON, e.getMessage());
                        b((Map<String, Object>) map);
                        return false;
                    }
                }
            }
            return z;
        } catch (IllegalArgumentException e3) {
            e = e3;
        } catch (JSONException e4) {
            e = e4;
        }
        HashMap map2 = new HashMap();
        map2.put(IronSourceConstants.EVENTS_ERROR_CODE, (byte) 1);
        map2.put(IronSourceConstants.EVENTS_ERROR_REASON, e.getMessage());
        b((Map<String, Object>) map2);
        fq.a().a(new gq(e));
        return false;
    }

    protected void b(ap apVar) {
        if (j() == 1) {
            this.p = apVar;
            this.v = apVar.d();
            this.d = new ArrayList<>(this.p.b().size());
            for (int i = 0; i < this.p.b().size(); i++) {
                this.d.add(null);
            }
            ai aiVarL = apVar.l();
            if (aiVarL == null) {
                a(false, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            } else {
                this.w.a(hashCode(), new af(this, aiVarL, apVar, false, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR)));
            }
        }
    }

    public final void a(InMobiAdRequestStatus inMobiAdRequestStatus, boolean z, byte b2) {
        if (j() == 1 && z) {
            this.b = (byte) 3;
        }
        a aVarP = p();
        if (aVarP != null) {
            aVarP.a(this, inMobiAdRequestStatus);
        }
        if (G.contains(Byte.valueOf(b2))) {
            b(b2);
        } else if (b2 != 0) {
            a(b2);
        }
    }

    final void a(boolean z) {
        try {
            int i = this.r;
            Context contextH = h();
            if (contextH != null) {
                try {
                    if (this.d.get(i) == null || this.d.get(i).r.get()) {
                        n nVar = new n(contextH, l(), this.C.get(Integer.valueOf(i)), b(i) == null ? null : b(i).f());
                        this.d.set(i, nVar);
                        if (this.o.k().equals("banner")) {
                            nVar.setAdSize(this.o.l());
                        }
                        nVar.a((p) this, o(), U(), true);
                        nVar.setAdPodHandler(this);
                        nVar.setPlacementId(this.o.e());
                        nVar.setAllowAutoRedirection(f(i));
                        AdMetaInfo adMetaInfoY = Y();
                        if (adMetaInfoY != null) {
                            nVar.setCreativeId(adMetaInfoY.getCreativeID());
                        }
                        if (this.o.f()) {
                            nVar.a();
                        }
                    }
                } catch (Exception e) {
                    a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), false, (byte) 42);
                    fq.a().a(new gq(e));
                }
            }
            if (!z || e((byte) 2)) {
                this.p.b().get(this.r).f();
                n nVar2 = this.d.get(this.r);
                if (nVar2 != null) {
                    nVar2.b(a(this.r));
                }
                j(nVar2);
            }
        } catch (Exception e2) {
            f((byte) 2);
            ha.a((byte) 1, "InMobi", "Unable to load ad; SDK encountered an internal error");
            fq.a().a(new gq(e2));
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), false, (byte) 42);
        }
    }

    public void b(String str) {
        this.o.b(str);
    }

    public void a(Map<String, String> map) {
        this.o.b(map);
    }

    public Map<String, String> v() {
        return this.o.c();
    }

    boolean x() {
        try {
            RecyclerView.class.getName();
            Picasso.class.getName();
            CustomTabsClient.class.getName();
            return false;
        } catch (NoClassDefFoundError unused) {
            return true;
        }
    }

    public void a(final JSONObject jSONObject) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.inmobi.media.r.5
            @Override // java.lang.Runnable
            public final void run() {
                r.this.w.a(r.this.hashCode(), new s(r.this, jSONObject));
            }
        });
    }

    public void y() {
        this.f = SystemClock.elapsedRealtime();
        if (!hb.a()) {
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE), true, (byte) 5);
        } else {
            Z();
        }
    }

    public void a(byte[] bArr) {
        if (A()) {
            return;
        }
        if (bArr == null || bArr.length == 0) {
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INVALID_RESPONSE_IN_LOAD), true, (byte) 3);
            return;
        }
        if (this.n == null) {
            this.n = new bw(this);
        }
        this.b = (byte) 1;
        this.w.a(hashCode(), new ab(this, this.n, bArr, i().e()));
    }

    final void c(ap apVar) {
        a(apVar);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0032 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0033  */
    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    public void z() {
        boolean z;
        a aVarP = p();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.m) {
            ha.a((byte) 2, "InMobi", "getSignals() call is already in progress. Please wait for its execution to get complete");
        } else {
            if (x()) {
                if (aVarP != null) {
                    aVarP.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES));
                }
                a(39, jCurrentTimeMillis);
            } else {
                z = false;
            }
            if (z) {
                return;
            }
            this.m = true;
            if (this.n == null) {
                this.n = new bw(this);
            }
            this.w.a(hashCode(), new x(this, jCurrentTimeMillis));
        }
        z = true;
        if (z) {
            return;
        }
        this.m = true;
        if (this.n == null) {
            this.n = new bw(this);
        }
        this.w.a(hashCode(), new x(this, jCurrentTimeMillis));
    }

    protected final boolean A() {
        if (!hb.a()) {
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE), true, (byte) 5);
            return true;
        }
        if (!hl.h()) {
            D();
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED), false, Ascii.NAK);
            return true;
        }
        if (x()) {
            k();
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), true, (byte) 39);
            return true;
        }
        byte b2 = this.b;
        if (b2 == 1) {
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING), false, (byte) 53);
            return true;
        }
        if (b2 != 7) {
            return false;
        }
        a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE), false, Ascii.SI);
        return true;
    }

    final byte e(a aVar) throws Throwable {
        cz czVar;
        final WeakReference weakReference = new WeakReference(aVar);
        try {
            byte bL = l();
            JSONObject jSONObject = new JSONObject(a(0));
            ez ezVarO = o();
            HashMap<String, String> mapA = this.p == null ? null : hb.a(this.p.m());
            ai aiVarU = u();
            if (aiVarU == null) {
                throw new IllegalStateException("No ad");
            }
            if (aiVarU instanceof az) {
                az azVar = (az) aiVarU;
                as.a();
                aj ajVarB = as.b(azVar.a);
                if (ajVarB == null || !ajVarB.a()) {
                    throw new IllegalStateException("Asset not available in cache");
                }
                czVar = new cz(ajVarB.e, azVar.b, azVar.c, azVar.d, azVar.e, o().vastVideo);
            } else {
                czVar = null;
            }
            bl blVar = new bl(bL, jSONObject, ezVarO, mapA, czVar);
            ai aiVarU2 = u();
            if (!blVar.d() || h() == null || aiVarU2 == null) {
                return Ascii.DC4;
            }
            k kVarA = k.b.a(h(), l(), blVar, aiVarU2.f(), e(0), o(), this.o.e(), f(0), aiVarU2.u());
            kVarA.a(new k.c() { // from class: com.inmobi.media.r.6
                @Override // com.inmobi.media.k.c
                public final void a() {
                    if (r.this.l) {
                        return;
                    }
                    a aVar2 = (a) weakReference.get();
                    if (aVar2 != null) {
                        r.this.a(aVar2, (byte) 91);
                    } else {
                        ha.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
                    }
                }

                @Override // com.inmobi.media.k.c
                public final void b() {
                    r.this.f((byte) 4);
                    if (r.this.l) {
                        return;
                    }
                    r.this.i.post(new Runnable() { // from class: com.inmobi.media.r.6.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            r.this.f((a) weakReference.get());
                        }
                    });
                }

                @Override // com.inmobi.media.k.c
                public final void c() {
                    if (r.this.l) {
                        return;
                    }
                    a aVar2 = (a) weakReference.get();
                    if (aVar2 != null) {
                        aVar2.b();
                    } else {
                        ha.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
                    }
                }

                @Override // com.inmobi.media.k.c
                public final void d() {
                    ha.a((byte) 2, "InMobi", "Successfully impressed ad for placement id: " + r.this.o.toString());
                    if (r.this.l) {
                        return;
                    }
                    a aVar2 = (a) weakReference.get();
                    if (aVar2 != null) {
                        aVar2.e();
                    } else {
                        ha.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
                    }
                }

                @Override // com.inmobi.media.k.c
                public final void e() {
                    ha.a((byte) 2, "InMobi", "Ad interaction for placement id: " + r.this.o.toString());
                    if (r.this.l) {
                        return;
                    }
                    a aVar2 = (a) weakReference.get();
                    if (aVar2 != null) {
                        aVar2.a(new HashMap());
                    } else {
                        ha.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
                    }
                }

                @Override // com.inmobi.media.k.c
                public final void f() {
                    if (r.this.l) {
                        return;
                    }
                    ha.a((byte) 2, "InMobi", "Ad dismissed for placement id: " + r.this.o.toString());
                    r.this.i.post(new Runnable() { // from class: com.inmobi.media.r.6.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            r.this.g((a) weakReference.get());
                        }
                    });
                }

                @Override // com.inmobi.media.k.c
                public final void a(Map<String, String> map) {
                    if (r.this.l) {
                        return;
                    }
                    a aVar2 = (a) weakReference.get();
                    if (aVar2 != null) {
                        aVar2.b(new HashMap(map));
                    } else {
                        ha.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
                    }
                }

                @Override // com.inmobi.media.k.c
                public final void g() {
                    if (r.this.l) {
                        return;
                    }
                    a aVar2 = (a) weakReference.get();
                    if (aVar2 != null) {
                        aVar2.d();
                    } else {
                        ha.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
                    }
                }

                @Override // com.inmobi.media.k.c
                public final void h() {
                    if (r.this.l) {
                        return;
                    }
                    a aVar2 = (a) weakReference.get();
                    if (aVar2 != null) {
                        aVar2.f();
                    } else {
                        ha.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
                    }
                }

                @Override // com.inmobi.media.k.c
                public final void i() {
                    if (r.this.l) {
                        return;
                    }
                    a aVar2 = (a) weakReference.get();
                    if (aVar2 != null) {
                        aVar2.h();
                    } else {
                        ha.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
                    }
                }

                @Override // com.inmobi.media.k.c
                public final void a(boolean z) {
                    if (r.this.l) {
                        return;
                    }
                    a aVar2 = (a) weakReference.get();
                    if (aVar2 != null) {
                        aVar2.a(z);
                    } else {
                        ha.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
                    }
                }
            });
            this.g = kVarA;
            return (byte) 0;
        } catch (IllegalStateException unused) {
            return (byte) 83;
        } catch (JSONException e) {
            fq.a().a(new gq(e));
            return Ascii.CR;
        } catch (Exception e2) {
            fq.a().a(new gq(e2));
            return (byte) 88;
        }
    }

    final void B() {
        h hVarS = s();
        if (hVarS == null) {
            return;
        }
        hVarS.a((byte) 2, null);
    }

    public bz C() {
        String str = this.c.url;
        hy hyVar = new hy(this.c.f());
        as.a();
        bz bzVar = new bz(str, hyVar, as.e(), this.o);
        bzVar.c = this.o.d();
        bzVar.b = k();
        bzVar.a = "unifiedSdkJson";
        bzVar.d = m();
        bzVar.m = this.c.fetchTimeout * 1000;
        bzVar.n = this.c.fetchTimeout * 1000;
        bzVar.a(this.c.rendering.enablePubMuteControl && gu.e());
        bzVar.f = this.o.g();
        return bzVar;
    }

    public void D() {
        if (this.l) {
            return;
        }
        this.l = true;
        E();
        this.C.clear();
        F();
        this.b = (byte) 0;
        this.w.a(hashCode());
        this.D = false;
        this.E = null;
        this.j = false;
        this.k = false;
        this.m = false;
        this.p = null;
        this.v = false;
    }

    void F() {
        k kVar = this.g;
        if (kVar != null) {
            kVar.destroy();
            this.g = null;
        }
        int size = this.d.size();
        int i = this.s;
        if (size <= i || this.d.get(i) == null) {
            return;
        }
        d(this.s);
    }

    protected void h(n nVar) {
        this.d.indexOf(nVar);
    }

    protected void i(n nVar) {
        this.d.indexOf(nVar);
        a(Ascii.SYN);
    }

    @Override // com.inmobi.media.p
    public void e(n nVar) {
        this.d.indexOf(nVar);
    }

    @Override // com.inmobi.media.p
    public void f(n nVar) {
        this.d.indexOf(nVar);
    }

    protected void G() {
        if (2 == j()) {
            f((byte) 2);
            this.b = (byte) 3;
            a((byte) 42);
            if (p() != null) {
                p().a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
        }
    }

    void a(InMobiAdRequestStatus inMobiAdRequestStatus) {
        if (!H()) {
            return;
        }
        try {
            n nVarM = M();
            if (nVarM != null) {
                nVarM.stopLoading();
                return;
            }
            h hVarS = s();
            if (hVarS instanceof n) {
                ((n) hVarS).stopLoading();
            }
            this.b = (byte) 3;
            a((byte) 41);
            if (p() != null) {
                p().a(this, inMobiAdRequestStatus);
            }
        } catch (Exception e) {
            fq.a().a(new gq(e));
        }
    }

    protected boolean H() {
        return j() == 2;
    }

    final void I() {
        HashMap map = new HashMap();
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.f));
        c(map);
        c("AdLoadSuccessful", map);
    }

    private void c(Map<String, Object> map) {
        map.put("adType", k());
        map.put("networkType", hi.b());
        map.put("plId", Long.valueOf(this.o.e()));
        map.put(TokenConstants.MINIMIZED_SDK_PLUGIN_TYPE, this.o.o());
    }

    final void a(byte b2) {
        HashMap map = new HashMap();
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.f));
        map.put(IronSourceConstants.EVENTS_ERROR_CODE, Byte.valueOf(b2));
        c(map);
        d(map);
        c("AdLoadFailed", map);
    }

    final void J() {
        HashMap map = new HashMap();
        c(map);
        c("AdLoadCalled", map);
    }

    final void b(byte b2) {
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_ERROR_CODE, Byte.valueOf(b2));
        c(map);
        c("AdLoadDroppedAtSDK", map);
    }

    final void b(Map<String, Object> map) {
        if (this.z == null) {
            return;
        }
        if (map.get(IronSourceConstants.EVENTS_ERROR_REASON) == null) {
            map.put(IronSourceConstants.EVENTS_ERROR_REASON, "");
        }
        d(map);
        this.z.a(map);
    }

    final void a(int i, long j) {
        this.m = false;
        HashMap map = new HashMap();
        map.put("adType", k());
        map.put("latency", Long.valueOf(System.currentTimeMillis() - j));
        map.put("networkType", hi.b());
        map.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i));
        c("AdGetSignalsFailed", map);
    }

    public void K() {
        this.B = SystemClock.elapsedRealtime();
        HashMap map = new HashMap();
        c(map);
        c("AdShowCalled", map);
    }

    public void L() {
        HashMap map = new HashMap();
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.B));
        c(map);
        c("AdShowSuccessful", map);
    }

    final void c(int i) {
        HashMap map = new HashMap();
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.B));
        map.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i));
        c(map);
        d(map);
        c("AdShowFailed", map);
    }

    private void d(Map<String, Object> map) {
        ai aiVarU = u();
        if (aiVarU != null) {
            map.put("creativeId", "\"" + aiVarU.u() + "\"");
            map.put("impressionId", "\"" + aiVarU.f() + "\"");
        }
    }

    @Override // com.inmobi.media.p
    public void a(String str, Map<String, Object> map) {
        c(str, map);
    }

    @Override // com.inmobi.media.bc
    public final void b(String str, Map<String, Object> map) {
        c(str, map);
    }

    public void c(String str, Map<String, Object> map) {
        gr.a().a(str, map);
    }

    final void a(ai aiVar) {
        VerificationScriptResource verificationScriptResourceCreateVerificationScriptResourceWithoutParameters;
        Context contextH = h();
        if (o().viewability.omidConfig.omidEnabled && eb.a.a.a()) {
            boolean z = aiVar instanceof az;
            for (db dbVar : e(0)) {
                if (3 == dbVar.a) {
                    if ("video" == dbVar.b.get("creativeType") && z) {
                        az azVar = (az) aiVar;
                        try {
                            bl blVar = new bl(l(), new JSONObject(a(0)), o(), this.p == null ? null : hb.a(this.p.m()), new cz(azVar.a, azVar.b, azVar.c, azVar.d, azVar.e, o().vastVideo));
                            bu buVar = (bu) blVar.c("VIDEO").get(0);
                            if (contextH != null) {
                                ArrayList arrayList = new ArrayList();
                                for (bt btVar : buVar.u) {
                                    if ("OMID_VIEWABILITY".equals(btVar.d) && (btVar instanceof dw)) {
                                        dw dwVar = (dw) btVar;
                                        Map map = (Map) dbVar.a("macros", Map.class);
                                        String strD = d(dwVar.g, map);
                                        String str = dwVar.h;
                                        String strD2 = d(dwVar.b, map);
                                        if (!TextUtils.isEmpty(strD) && !TextUtils.isEmpty(str)) {
                                            verificationScriptResourceCreateVerificationScriptResourceWithoutParameters = VerificationScriptResource.createVerificationScriptResourceWithParameters(str, new URL(strD2), strD);
                                        } else if (!TextUtils.isEmpty(str)) {
                                            verificationScriptResourceCreateVerificationScriptResourceWithoutParameters = VerificationScriptResource.createVerificationScriptResourceWithoutParameters(str, new URL(strD2));
                                        } else {
                                            verificationScriptResourceCreateVerificationScriptResourceWithoutParameters = VerificationScriptResource.createVerificationScriptResourceWithoutParameters(new URL(strD2));
                                        }
                                        arrayList.add(verificationScriptResourceCreateVerificationScriptResourceWithoutParameters);
                                    }
                                }
                                if (arrayList.size() != 0) {
                                    bh bhVarA = a(blVar);
                                    if (bhVarA != null) {
                                        dbVar.b.put("videoSkippable", Boolean.TRUE);
                                        dbVar.b.put("videoSkipOffset", Integer.valueOf(bhVarA.o));
                                    } else {
                                        dbVar.b.put("videoSkippable", Boolean.FALSE);
                                        dbVar.b.put("videoSkipOffset", 0);
                                    }
                                    dbVar.b.put("videoAutoPlay", buVar.v.get("shouldAutoPlay"));
                                    dbVar.b.put("omidAdSession", ea.a(arrayList, (String) dbVar.b.get("creativeType")));
                                    dbVar.b.put("deferred", Boolean.TRUE);
                                }
                            }
                        } catch (Exception e) {
                            fq.a().a(new gq(e));
                        }
                    } else {
                        a(contextH, dbVar);
                    }
                }
            }
        }
    }

    private void a(Context context, db dbVar) {
        VerificationScriptResource verificationScriptResourceCreateVerificationScriptResourceWithoutParameters;
        try {
            bh bhVar = new bl(l(), new JSONObject(a(0)), o(), this.p == null ? null : hb.a(this.p.m()), (cz) null).c("CONTAINER").get(0);
            if (context != null) {
                ArrayList arrayList = new ArrayList();
                for (bt btVar : bhVar.u) {
                    if ("OMID_VIEWABILITY".equals(btVar.d) && (btVar instanceof dw)) {
                        dw dwVar = (dw) btVar;
                        Map map = (Map) dbVar.a("macros", Map.class);
                        String strD = d(dwVar.g, map);
                        String str = dwVar.h;
                        String strD2 = d(dwVar.b, map);
                        if (!TextUtils.isEmpty(strD) && !TextUtils.isEmpty(str)) {
                            verificationScriptResourceCreateVerificationScriptResourceWithoutParameters = VerificationScriptResource.createVerificationScriptResourceWithParameters(str, new URL(strD2), strD);
                        } else if (!TextUtils.isEmpty(str)) {
                            verificationScriptResourceCreateVerificationScriptResourceWithoutParameters = VerificationScriptResource.createVerificationScriptResourceWithoutParameters(str, new URL(strD2));
                        } else {
                            verificationScriptResourceCreateVerificationScriptResourceWithoutParameters = VerificationScriptResource.createVerificationScriptResourceWithoutParameters(new URL(strD2));
                        }
                        arrayList.add(verificationScriptResourceCreateVerificationScriptResourceWithoutParameters);
                    }
                }
                if (arrayList.size() == 0) {
                    return;
                }
                dbVar.b.put("omidAdSession", dz.a(arrayList, (String) dbVar.b.get("creativeType")));
                dbVar.b.put("deferred", Boolean.TRUE);
            }
        } catch (Exception e) {
            fq.a().a(new gq(e));
        }
    }

    private static bh a(bl blVar) {
        Iterator<String> it = blVar.e().iterator();
        while (it.hasNext()) {
            bh bhVar = blVar.c(it.next()).get(0);
            if (2 == bhVar.l) {
                return bhVar;
            }
        }
        return null;
    }

    final void j(n nVar) {
        if (o().viewability.omidConfig.omidEnabled && eb.a.a.a()) {
            for (db dbVar : e(this.d.indexOf(nVar))) {
                if (3 == dbVar.a) {
                    try {
                        du duVarA = dy.a((String) dbVar.a("creativeType", String.class), nVar, (String) dbVar.a("customReferenceData", String.class), ((Boolean) dbVar.a("isolateVerificationScripts", Boolean.class)).booleanValue());
                        if (duVarA != null) {
                            dbVar.b.put("omidAdSession", duVarA);
                            dbVar.b.put("deferred", Boolean.TRUE);
                        }
                    } catch (Exception e) {
                        fq.a().a(new gq(e));
                    }
                }
            }
        }
    }

    private static String d(String str, Map map) {
        if (map != null && str != null) {
            for (Object obj : map.keySet()) {
                str = str.replace(obj.toString(), map.get(obj).toString());
            }
        }
        return str;
    }

    /* JADX INFO: compiled from: AdUnit.java */
    public static class b {
        /* JADX WARN: Code duplicated, block: B:10:0x002d A[Catch: Exception -> 0x0029, TryCatch #0 {Exception -> 0x0029, blocks: (B:4:0x0008, B:6:0x000f, B:10:0x002d, B:12:0x0033, B:14:0x004f, B:15:0x0053, B:17:0x0059), top: B:21:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:12:0x0033 A[Catch: Exception -> 0x0029, LOOP:0: B:11:0x0031->B:12:0x0033, LOOP_END, TryCatch #0 {Exception -> 0x0029, blocks: (B:4:0x0008, B:6:0x000f, B:10:0x002d, B:12:0x0033, B:14:0x004f, B:15:0x0053, B:17:0x0059), top: B:21:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:14:0x004f A[Catch: Exception -> 0x0029, TryCatch #0 {Exception -> 0x0029, blocks: (B:4:0x0008, B:6:0x000f, B:10:0x002d, B:12:0x0033, B:14:0x004f, B:15:0x0053, B:17:0x0059), top: B:21:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:17:0x0059 A[Catch: Exception -> 0x0029, LOOP:1: B:15:0x0053->B:17:0x0059, LOOP_END, TRY_LEAVE, TryCatch #0 {Exception -> 0x0029, blocks: (B:4:0x0008, B:6:0x000f, B:10:0x002d, B:12:0x0033, B:14:0x004f, B:15:0x0053, B:17:0x0059), top: B:21:0x0008 }] */
        public static HashMap<String, String> a(String str, String str2, JSONArray jSONArray, JSONArray jSONArray2, JSONObject jSONObject) {
            Iterator<String> itKeys;
            int length;
            HashMap<String, String> map = new HashMap<>();
            int i = 0;
            if (jSONArray != null) {
                try {
                    int length2 = jSONArray.length();
                    int i2 = 0;
                    while (i2 < length2) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(str);
                        int i3 = i2 + 1;
                        sb.append(i3);
                        map.put(sb.toString(), jSONArray.getString(i2));
                        i2 = i3;
                    }
                    if (jSONArray2 != null) {
                        length = jSONArray2.length();
                        while (i < length) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(str2);
                            int i4 = i + 1;
                            sb2.append(i4);
                            map.put(sb2.toString(), jSONArray2.getString(i));
                            i = i4;
                        }
                    }
                    if (jSONObject != null) {
                        itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            map.put(next, jSONObject.optString(next));
                        }
                    }
                } catch (Exception e) {
                    String str3 = r.a;
                    fq.a().a(new gq(e));
                }
            } else {
                if (jSONArray2 != null) {
                    length = jSONArray2.length();
                    while (i < length) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(str2);
                        int i5 = i + 1;
                        sb3.append(i5);
                        map.put(sb3.toString(), jSONArray2.getString(i));
                        i = i5;
                    }
                }
                if (jSONObject != null) {
                    itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next2 = itKeys.next();
                        map.put(next2, jSONObject.optString(next2));
                    }
                }
            }
            return map;
        }

        static Map<String, Object> a(JSONArray jSONArray) {
            JSONObject jSONObject;
            try {
                int length = jSONArray.length();
                int i = 0;
                while (true) {
                    if (i >= length) {
                        jSONObject = null;
                        break;
                    }
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    if (jSONObject2.has("moat")) {
                        jSONObject = jSONObject2.getJSONObject("moat");
                        break;
                    }
                    i++;
                }
                if (jSONObject == null) {
                    return null;
                }
                HashMap map = new HashMap();
                map.put("enabled", Boolean.valueOf(jSONObject.getBoolean("enabled")));
                map.put("instrumentVideo", Boolean.valueOf(jSONObject.optBoolean("instrumentVideo", false)));
                map.put("partnerCode", jSONObject.optString("partnerCode", null));
                map.put("clientLevels", jSONObject.optJSONArray("clientLevels"));
                map.put("clientSlicers", jSONObject.optJSONArray("clientSlicers"));
                map.put("zMoatExtras", jSONObject.optJSONObject("zMoatExtras"));
                return map;
            } catch (JSONException e) {
                String str = r.a;
                fq.a().a(new gq(e));
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: AdUnit.java */
    public static class c {
        /* JADX WARN: Code duplicated, block: B:13:0x002a  */
        static Map<String, Object> a(String str, String str2, boolean z, JSONObject jSONObject) {
            byte b;
            HashMap map = new HashMap();
            int iHashCode = str.hashCode();
            String str3 = "nonvideo";
            if (iHashCode != 112202875) {
                if (iHashCode == 1425678798 && str.equals("nonvideo")) {
                    b = 1;
                } else {
                    b = -1;
                }
            } else if (str.equals("video")) {
                b = 2;
            } else {
                b = -1;
            }
            if (b != 1) {
                str3 = b != 2 ? "unknown" : "video";
            }
            map.put("creativeType", str3);
            map.put("customReferenceData", str2);
            HashMap map2 = new HashMap();
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map2.put(next, jSONObject.optString(next));
                }
            }
            map.put("macros", map2);
            map.put("isolateVerificationScripts", Boolean.valueOf(z));
            return map;
        }
    }

    public n M() {
        return this.E;
    }

    @Override // com.inmobi.media.w
    public void a(final String str, final String str2) {
        this.w.a(hashCode(), new t<r>(this) { // from class: com.inmobi.media.r.11
            @Override // com.inmobi.media.t
            public final void a() {
                r rVar = (r) this.f.get();
                if (rVar != null) {
                    ai aiVarU = rVar.u();
                    if (aiVarU != null && str != null && aiVarU.f().equals(str2)) {
                        r.a(rVar, aiVarU, str);
                        String str3 = r.a;
                    } else {
                        String str4 = r.a;
                    }
                }
            }
        });
    }

    @Override // com.inmobi.media.w
    public void a(final String str, final String str2, final j jVar, final String str3) {
        this.w.a(hashCode(), new t<r>(this) { // from class: com.inmobi.media.r.12
            @Override // com.inmobi.media.t
            public final void a() {
                r rVar = (r) this.f.get();
                if (rVar != null) {
                    try {
                        ai aiVarU = rVar.u();
                        if (aiVarU != null && aiVarU.f().equals(str3)) {
                            jVar.a(str, str2, aiVarU.c());
                            String str4 = r.a;
                        } else {
                            String str5 = r.a;
                            jVar.a(str, str2, "");
                        }
                    } catch (Exception e) {
                        String str6 = r.a;
                        fq.a().a(new gq(e));
                    }
                }
            }
        });
    }

    final void N() {
        this.w.a(hashCode(), new t<r>(this) { // from class: com.inmobi.media.r.2
            @Override // com.inmobi.media.t
            public final void a() {
                r rVar = (r) this.f.get();
                if (rVar != null) {
                    try {
                        final bl blVar = new bl(rVar.l(), new JSONObject(rVar.a(0)), rVar.o(), rVar.p == null ? null : hb.a(rVar.p.m()), (cz) null);
                        r.this.i.post(new Runnable() { // from class: com.inmobi.media.r.2.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    bv bvVar = blVar.k;
                                    ai aiVarU = r.this.u();
                                    if (bvVar == null || r.this.h() == null || aiVarU == null) {
                                        return;
                                    }
                                    r rVar2 = r.this;
                                    Context contextH = r.this.h();
                                    byte bL = r.this.l();
                                    Set setB = r.b(r.this);
                                    r rVar3 = r.this;
                                    rVar2.E = new n(contextH, bL, setB, rVar3.p == null ? null : rVar3.p.e());
                                    r.this.E.a(r.this.I, r.this.o(), r.this.U(), false);
                                    r.this.E.i = true;
                                    r.this.E.setBlobProvider(r.this);
                                    r.this.E.setIsPreload(true);
                                    r.this.E.setPlacementId(r.this.o.e());
                                    r.this.E.setCreativeId(aiVarU.u());
                                    r.this.E.setAllowAutoRedirection(r.e(r.this));
                                    r.this.E.setShouldFireRenderBeacon(false);
                                    if (r.this.h == 0) {
                                        r.this.j(r.this.E);
                                    }
                                    if (r.this.e((byte) 2)) {
                                        if ("URL".equals(bvVar.z)) {
                                            r.this.E.c((String) bvVar.e);
                                        } else {
                                            r.this.E.b((String) bvVar.e);
                                        }
                                    }
                                } catch (Exception e) {
                                    String str = r.a;
                                    r.this.b = (byte) 3;
                                    r.this.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), false, (byte) 76);
                                    fq.a().a(new gq(e));
                                }
                            }
                        });
                    } catch (Exception e) {
                        String str = r.a;
                        rVar.b = (byte) 3;
                        rVar.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), false, (byte) 76);
                        fq.a().a(new gq(e));
                    }
                }
            }

            @Override // com.inmobi.media.t
            public final void b() {
                super.b();
                r rVar = (r) this.f.get();
                if (rVar != null) {
                    rVar.b = (byte) 3;
                    rVar.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), false, (byte) 40);
                }
            }
        });
    }

    final void O() {
        if (this.j && this.k && this.D) {
            P();
        }
    }

    public void b(InMobiAdRequestStatus inMobiAdRequestStatus) {
        ap apVar = this.p;
        ai aiVarK = apVar == null ? null : apVar.k();
        if (aiVarK == null) {
            a aVarP = p();
            if (aVarP != null) {
                aVarP.a(this, false, inMobiAdRequestStatus);
                return;
            }
            return;
        }
        this.w.a(hashCode(), new af(this, aiVarK, this.p, true, inMobiAdRequestStatus));
    }

    final boolean R() {
        ai aiVarU = u();
        if (aiVarU != null && 4 == j() && !q()) {
            a aVarP = p();
            if (aVarP != null) {
                c(aVarP);
            }
            return true;
        }
        if (aiVarU != null && 2 == j() && !q()) {
            return false;
        }
        a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), true, (byte) 49);
        return true;
    }

    final void T() throws IllegalStateException {
        ai aiVarAa = aa();
        if (aiVarAa == null) {
            throw new IllegalStateException("Unable to get topAd");
        }
        String strI = aiVarAa.i();
        byte b2 = -1;
        int iHashCode = strI.hashCode();
        if (iHashCode != -1470802432) {
            if (iHashCode != -1084172778) {
                if (iHashCode == 3213227 && strI.equals(TJAdUnitConstants.String.HTML)) {
                    b2 = 2;
                }
            } else if (strI.equals("inmobiJson")) {
                b2 = 3;
            }
        } else if (strI.equals("mediationJson")) {
            b2 = 1;
        }
        if (b2 != 2) {
            if (b2 != 3) {
                aiVarAa.i();
                throw new IllegalStateException("Can not handle fallback for markup type: " + aiVarAa.i());
            }
            aiVarAa.f();
            ap apVar = this.p;
            if (apVar != null) {
                apVar.a(this.c, this);
            }
        }
        List<String> listV = aiVarAa.v();
        if (this.v) {
            for (int i = 1; i < this.p.b().size(); i++) {
                List<String> listV2 = this.p.b().get(i).v();
                if (listV2 != null) {
                    listV.addAll(listV2);
                }
            }
        }
        if (listV == null) {
            return;
        }
        Iterator<String> it = listV.iterator();
        while (it.hasNext()) {
            ay.a().a(it.next(), true);
        }
    }

    private ai aa() {
        ai aiVarU = u();
        if (aiVarU == null || q()) {
            return null;
        }
        return aiVarU;
    }

    public void a(ai aiVar, boolean z, byte b2) {
        ap apVar;
        ai aiVarAa = aa();
        if (aiVarAa == null) {
            return;
        }
        aiVarAa.f();
        String strI = aiVarAa.i();
        byte b3 = -1;
        int iHashCode = strI.hashCode();
        if (iHashCode != -1470802432) {
            if (iHashCode != -1084172778) {
                if (iHashCode == 3213227 && strI.equals(TJAdUnitConstants.String.HTML)) {
                    b3 = 2;
                }
            } else if (strI.equals("inmobiJson")) {
                b3 = 3;
            }
        } else if (strI.equals("mediationJson")) {
            b3 = 1;
        }
        if (b3 != 2) {
            if (b3 != 3) {
                aiVarAa.i();
                throw new IllegalStateException("Can not handle fallback for markup type: " + aiVarAa.i());
            }
            if (j() != 2 || (apVar = this.p) == null) {
                return;
            }
            apVar.a(aiVar);
            aq aqVarR = r();
            String strH = this.p.h();
            if (aiVar != null) {
                Set<bb> setH = aiVar.h();
                if (setH.size() == 0) {
                    aqVarR.a.a(aqVarR.b, true, (byte) 0);
                    return;
                }
                final ak akVar = new ak(UUID.randomUUID().toString(), strH, setH, aqVarR.d);
                final au auVarA = au.a();
                final String strA = aiVar.a();
                auVarA.a.execute(new Runnable() { // from class: com.inmobi.media.au.4
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        au.this.a(akVar);
                        String unused = au.b;
                        akVar.b.size();
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (bb bbVar : akVar.b) {
                            if (bbVar.b.trim().length() > 0 && bbVar.a == 2) {
                                arrayList.add(bbVar.b);
                            } else {
                                arrayList2.add(bbVar.b);
                            }
                        }
                        au.a(au.this, arrayList, strA);
                        au.this.f();
                        au.this.a(Ascii.SUB);
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            au.b(au.this, (String) it.next());
                        }
                    }
                });
            }
        }
    }

    protected final boolean U() {
        ai aiVarU = u();
        return aiVarU != null && aiVarU.s();
    }

    @Override // com.inmobi.media.p
    public void f() {
        f((byte) 4);
        a aVarP = p();
        if (aVarP != null) {
            aVarP.k();
            aVarP.e();
        }
    }

    @Override // com.inmobi.media.i
    public void b(int i, n nVar) {
        this.d.indexOf(nVar);
        if (i >= 0) {
            this.s = i;
        } else {
            this.s++;
        }
    }

    @Override // com.inmobi.media.i
    public JSONArray c() {
        JSONArray jSONArray = new JSONArray();
        Iterator<Integer> it = this.u.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().intValue());
        }
        return jSONArray;
    }

    @Override // com.inmobi.media.p
    public void g() {
        this.i.post(new Runnable() { // from class: com.inmobi.media.r.4
            @Override // java.lang.Runnable
            public final void run() {
                a aVarP;
                if ((r.this.j() == 6 || r.this.j() == 7) && (aVarP = r.this.p()) != null) {
                    aVarP.j();
                }
            }
        });
    }

    @Override // com.inmobi.media.cq
    public void c(byte b2) {
        a aVarP;
        if (b2 == 0) {
            a(this.o, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT), (byte) 7);
            return;
        }
        if (b2 != 1) {
            if (b2 == 2) {
                a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                return;
            } else {
                if (b2 == 4 && (aVarP = p()) != null) {
                    aVarP.i();
                    return;
                }
                return;
            }
        }
        if (2 == j()) {
            this.b = (byte) 3;
            a aVarP2 = p();
            if (aVarP2 != null) {
                aVarP2.b(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
            a((byte) 47);
        }
    }

    @Override // com.inmobi.media.cq
    public void d(byte b2) {
        a aVarP;
        if (b2 == 0) {
            a(this.o, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), (byte) 56);
            return;
        }
        if (b2 != 1) {
            if (b2 == 2) {
                a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
                return;
            } else {
                if (b2 == 4 && (aVarP = p()) != null) {
                    aVarP.i();
                    return;
                }
                return;
            }
        }
        if (2 == j()) {
            this.b = (byte) 3;
            a aVarP2 = p();
            if (aVarP2 != null) {
                aVarP2.b(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
            }
            a((byte) 40);
        }
    }

    final boolean e(byte b2) {
        int iC;
        if (b2 == 0) {
            iC = this.y.c();
        } else if (b2 == 1) {
            iC = this.y.f();
        } else if (b2 == 2) {
            iC = this.y.i();
        } else {
            if (b2 != 4) {
                return false;
            }
            iC = this.y.g();
        }
        long j = iC;
        cr crVar = this.F;
        return crVar != null && crVar.a(b2, j);
    }

    final void f(byte b2) {
        cr crVar = this.F;
        if (crVar != null) {
            crVar.a(b2);
        }
    }

    @Override // com.inmobi.media.p
    public io c_() {
        return this.y;
    }

    public boolean V() {
        return this.q;
    }

    public void W() {
        this.q = false;
    }

    final void X() {
        for (int i = 0; i < this.d.size(); i++) {
            d(i);
        }
    }

    final void d(int i) {
        if (this.d.size() <= i || this.d.get(i) == null) {
            return;
        }
        this.d.get(i).stopLoading();
        this.d.get(i).destroy();
        this.d.set(i, null);
    }

    public void a(int i, boolean z, int i2) {
        n nVar;
        if (i > 0 && this.d.size() > i && (nVar = this.d.get(i2)) != null) {
            nVar.d(z);
        }
        if (z) {
            return;
        }
        this.s = i2;
    }

    final String a(int i) {
        if (i > 0 && !this.v) {
            return "";
        }
        if (b(i) == null) {
            return null;
        }
        return b(i).k();
    }

    @Override // com.inmobi.media.aq.a
    public void a(ao aoVar, boolean z, byte b2) {
        if (this.l || h() == null) {
            return;
        }
        if (b2 != 0) {
            a(b2);
        }
        a(aoVar, z);
    }

    final void a(ap apVar) {
        if (this.l || h() == null) {
            return;
        }
        b(apVar);
    }

    void a(boolean z, InMobiAdRequestStatus inMobiAdRequestStatus) {
        if (!z) {
            a(inMobiAdRequestStatus, true, (byte) 0);
        } else {
            this.b = (byte) 2;
        }
    }

    public void a(ao aoVar, InMobiAdRequestStatus inMobiAdRequestStatus, byte b2) {
        if (this.l || h() == null) {
            return;
        }
        try {
            if (this.o.equals(aoVar) && j() == 1) {
                ha.a((byte) 2, "InMobi", "Failed to fetch ad for placement id: " + this.o.toString() + ", reason phrase available in onAdLoadFailed callback.");
                inMobiAdRequestStatus.getMessage();
                this.b = (byte) 3;
                if (b2 != 0) {
                    b(b2);
                }
                a aVarP = p();
                if (aVarP != null) {
                    aVarP.a(inMobiAdRequestStatus);
                }
            }
        } catch (Exception e) {
            ha.a((byte) 1, "InMobi", "Unable to load Ad; SDK encountered an unexpected error");
            fq.a().a(new gq(e));
        }
    }

    private int Z() {
        try {
            this.b = (byte) 1;
            hx.a().c();
            if (!e((byte) 0)) {
                return -2;
            }
            this.w.a(hashCode(), new q(this));
            return 0;
        } catch (Exception e) {
            ha.a((byte) 1, "InMobi", "Unable to load ad; SDK encountered an unexpected error");
            fq.a().a(new gq(e));
            return -2;
        }
    }

    final void a(WeakReference<a> weakReference, byte b2, InMobiAdRequestStatus inMobiAdRequestStatus) {
        this.b = (byte) 3;
        if (this.l) {
            return;
        }
        a aVar = weakReference.get();
        if (aVar != null) {
            if ("int".equals(k())) {
                a(aVar, b2);
                return;
            } else {
                a(b2);
                aVar.a(this, inMobiAdRequestStatus);
                return;
            }
        }
        ha.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
    }

    protected final void E() {
        if (this.v) {
            X();
            this.d.clear();
            this.r = 0;
            this.s = 0;
            this.u.clear();
        }
    }

    @Override // com.inmobi.media.p
    public final void c(final n nVar) {
        if (this.l || h() == null) {
            return;
        }
        this.i.post(new Runnable() { // from class: com.inmobi.media.r.7
            @Override // java.lang.Runnable
            public final void run() {
                r.this.h(nVar);
            }
        });
    }

    @Override // com.inmobi.media.p
    public final void d(final n nVar) {
        if (this.l || h() == null) {
            return;
        }
        this.i.post(new Runnable() { // from class: com.inmobi.media.r.8
            @Override // java.lang.Runnable
            public final void run() {
                r.this.i(nVar);
            }
        });
    }

    @Override // com.inmobi.media.i
    public void a(String str) {
        if (this.v) {
            this.H = str;
        }
    }

    @Override // com.inmobi.media.i
    public String e() {
        if (this.v) {
            return this.H;
        }
        return null;
    }

    @Override // com.inmobi.media.p
    public void a() {
        if (this.l || h() == null) {
            return;
        }
        this.i.post(new Runnable() { // from class: com.inmobi.media.r.9
            @Override // java.lang.Runnable
            public final void run() {
                if (6 == r.this.j()) {
                    r.this.b = (byte) 3;
                    if (r.this.p() != null) {
                        r rVar = r.this;
                        rVar.a(rVar.p(), (byte) 92);
                    }
                }
            }
        });
    }

    @Override // com.inmobi.media.p
    public void g(final n nVar) {
        if (this.l || h() == null) {
            return;
        }
        try {
            this.i.post(new Runnable() { // from class: com.inmobi.media.r.10
                @Override // java.lang.Runnable
                public final void run() {
                    r.this.G();
                }
            });
        } catch (Exception unused) {
            ha.a((byte) 1, "InMobi", "Unable to load ad; SDK encountered an internal error");
        }
    }

    @Override // com.inmobi.media.p
    public void b(HashMap<Object, Object> map) {
        if (this.l || h() == null || p() == null) {
            return;
        }
        p().b(map);
    }

    @Override // com.inmobi.media.p
    public void a(HashMap<Object, Object> map) {
        if (this.l || h() == null || p() == null) {
            return;
        }
        p().a(map);
    }

    @Override // com.inmobi.media.p
    public void a_() {
        if (this.l || h() == null || p() == null) {
            return;
        }
        p().d();
    }

    final void b(boolean z, InMobiAdRequestStatus inMobiAdRequestStatus) {
        if (z) {
            this.b = (byte) 2;
        }
        a aVarP = p();
        if (aVarP != null) {
            aVarP.a(this, z, inMobiAdRequestStatus);
        }
    }

    @Override // com.inmobi.media.i
    public int a(n nVar) {
        if (this.v) {
            return this.d.indexOf(nVar);
        }
        return -1;
    }

    @Override // com.inmobi.media.i
    public long b_() {
        if (this.v) {
            return System.currentTimeMillis() - this.t;
        }
        return -1L;
    }

    @Override // com.inmobi.media.i
    public long d() {
        if (this.v) {
            return this.t;
        }
        return -1L;
    }

    static /* synthetic */ void a(r rVar, ai aiVar, String str) {
        aiVar.a(str);
        ap apVar = rVar.p;
        if (apVar != null) {
            apVar.a(aiVar);
        }
    }
}
