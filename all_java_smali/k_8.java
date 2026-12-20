package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.tapjoy.TJAdUnitConstants;
import java.lang.ref.WeakReference;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeAdContainer.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class k implements Application.ActivityLifecycleCallbacks, h {
    private static final String w = k.class.getSimpleName();
    private el A;
    private k C;
    private n F;
    private k G;
    private p H;
    private gw J;
    protected bl a;
    ez b;
    public final String c;
    public final long d;
    public final String e;
    public final boolean f;
    protected Set<db> g;
    protected dd h;
    protected boolean i;
    public boolean j;
    protected boolean k;
    public k l;
    protected c m;
    WeakReference<Activity> o;
    public n t;
    public byte u;
    private byte x;
    private Set<Integer> y = new HashSet();
    private List<bh> z = new ArrayList();
    protected WeakReference<Context> n = new WeakReference<>(null);
    private int B = -1;
    boolean p = false;
    public int q = 0;
    public boolean r = false;
    private bh D = null;
    private String E = null;
    Intent s = null;
    private final h.a I = new h.a() { // from class: com.inmobi.media.k.1
        @Override // com.inmobi.media.h.a
        public final void a() {
            String unused = k.w;
            c cVarH = k.this.h();
            if (cVarH != null) {
                cVarH.a();
            }
        }

        @Override // com.inmobi.media.h.a
        public final void a(Object obj) {
            c cVarH;
            if (k.this.o() == null || (cVarH = k.this.h()) == null) {
                return;
            }
            cVarH.b();
        }

        @Override // com.inmobi.media.h.a
        public final void b(Object obj) {
            c cVarH = k.this.h();
            if (cVarH != null) {
                cVarH.f();
            }
        }
    };
    private t<k> K = new t<k>(this) { // from class: com.inmobi.media.k.2
        @Override // com.inmobi.media.t
        public final void a() {
            if (!k.this.j && k.this.getPlacementType() == 0 && k.this.a.c) {
                String unused = k.w;
                k.a(k.this);
            }
        }
    };
    public final dm.a v = new dm.a() { // from class: com.inmobi.media.k.4
        @Override // com.inmobi.media.dm.a
        public final void a(View view, boolean z) {
            k.this.a(z);
        }
    };

    /* JADX INFO: compiled from: NativeAdContainer.java */
    public interface c {
        void a();

        void a(Map<String, String> map);

        void a(boolean z);

        void b();

        void c();

        void d();

        void e();

        void f();

        void g();

        void h();

        void i();
    }

    @Override // com.inmobi.media.h
    public final void a() {
    }

    @Override // com.inmobi.media.h
    public String getMarkupType() {
        return "inmobiJson";
    }

    @Override // com.inmobi.media.h
    public View getVideoContainerView() {
        return null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    boolean q() {
        return false;
    }

    /* JADX INFO: compiled from: NativeAdContainer.java */
    public static final class b {
        public static k a(Context context, byte b, bl blVar, String str, Set<db> set, ez ezVar, long j, boolean z, String str2) {
            if (blVar.e().contains("VIDEO")) {
                return new l(context, b, blVar, str, set, ezVar, j, z, str2);
            }
            return new k(context, b, blVar, str, set, ezVar, j, z, str2);
        }
    }

    k(Context context, byte b2, bl blVar, String str, Set<db> set, ez ezVar, long j, boolean z, String str2) {
        this.x = b2;
        this.a = blVar;
        this.c = str;
        this.d = j;
        this.f = z;
        this.e = str2;
        a((h) this);
        this.i = false;
        this.j = false;
        this.b = ezVar;
        if (set != null) {
            this.g = new HashSet(set);
        }
        this.a.d.z = System.currentTimeMillis();
        a(context);
        this.u = (byte) -1;
        this.J = gw.a();
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.inmobi.media.k.3
            @Override // java.lang.Runnable
            public final void run() {
                k.this.J.a(k.this.hashCode(), k.this.K);
            }
        });
    }

    @Override // com.inmobi.media.h
    public final void d() {
        Activity activityO = o();
        if (activityO == null || this.j) {
            return;
        }
        byte b2 = this.a.a;
        if (b2 == 1) {
            activityO.setRequestedOrientation(1);
        } else if (b2 == 2) {
            activityO.setRequestedOrientation(0);
        } else {
            activityO.setRequestedOrientation(activityO.getRequestedOrientation());
        }
    }

    @Override // com.inmobi.media.h
    public h.a getFullScreenEventsListener() {
        return this.I;
    }

    @Override // com.inmobi.media.h
    public byte getPlacementType() {
        return this.x;
    }

    public final void a(Context context) {
        this.n = new WeakReference<>(context);
        gu.a(context, this);
    }

    public final Context g() {
        return this.n.get();
    }

    @Override // com.inmobi.media.h
    public final void a(String str) {
        Context context = this.n.get();
        if (context != null && gy.a(str)) {
            InMobiAdActivity.a((n) null);
            InMobiAdActivity.a(x());
            Intent intent = new Intent(context, (Class<?>) InMobiAdActivity.class);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 100);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.IN_APP_BROWSER_URL", str);
            intent.putExtra("placementId", this.d);
            intent.putExtra("creativeId", this.e);
            intent.putExtra("impressionId", this.c);
            intent.putExtra("allowAutoRedirection", this.f);
            gu.a(context, intent);
        }
    }

    public final void a(h hVar) {
        if (hVar instanceof k) {
            this.l = (k) hVar;
        }
    }

    public final c h() {
        return this.m;
    }

    public final void a(c cVar) {
        this.m = cVar;
    }

    public final View i() {
        dd ddVar = this.h;
        if (ddVar == null) {
            return null;
        }
        return ddVar.b();
    }

    @Override // com.inmobi.media.h
    public ez getAdConfig() {
        return this.b;
    }

    final void j() {
        Map<String, String> mapA = a(this.a.d);
        a((byte) 1, mapA);
        a((byte) 2, mapA);
    }

    @Override // com.inmobi.media.h
    public dd getViewableAd() {
        Context contextM = m();
        if (this.h == null && contextM != null) {
            j();
            this.h = new dk(contextM, this, new df(this, this.t));
            Set<db> set = this.g;
            if (set != null) {
                for (db dbVar : set) {
                    try {
                        byte b2 = dbVar.a;
                        if (b2 != 1) {
                            if (b2 == 3) {
                                du duVar = (du) dbVar.b.get("omidAdSession");
                                if (dbVar.b.containsKey("deferred")) {
                                    ((Boolean) dbVar.b.get("deferred")).booleanValue();
                                }
                                if (duVar != null) {
                                    if (this.u == 0) {
                                        this.h = new dy(this, this.h, duVar);
                                    } else {
                                        this.h = new dz(this, this.h, duVar);
                                    }
                                }
                            }
                        } else if (this.u == 0) {
                            this.h = new dq(this, contextM, this.h, dbVar.b);
                        } else {
                            dbVar.b.put("zMoatIID", UUID.randomUUID().toString());
                            this.h = new dr(contextM, this.h, this, dbVar.b);
                        }
                    } catch (Exception e) {
                        fq.a().a(new gq(e));
                    }
                }
            }
        }
        return this.h;
    }

    public final bl k() {
        return this.a;
    }

    @Override // com.inmobi.media.h
    public final boolean c() {
        return this.j;
    }

    @Override // com.inmobi.media.h
    public void destroy() {
        if (this.j) {
            return;
        }
        this.j = true;
        this.B = -1;
        k kVar = this.C;
        if (kVar != null) {
            kVar.b();
        }
        this.j = true;
        this.m = null;
        el elVarC = C();
        if (elVarC != null) {
            ee eeVar = elVarC.b;
            Iterator<ee.a> it = eeVar.a.iterator();
            while (it.hasNext()) {
                it.next().a.cancel();
            }
            eeVar.a.clear();
            elVarC.a();
        }
        this.A = null;
        this.z.clear();
        dd ddVar = this.h;
        if (ddVar != null) {
            ddVar.d();
            this.h.e();
        }
        D();
        this.n.clear();
        WeakReference<Activity> weakReference = this.o;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.a = null;
        this.t = null;
        k kVar2 = this.G;
        if (kVar2 != null) {
            kVar2.destroy();
            this.G = null;
        }
        this.J.a(hashCode());
    }

    boolean l() {
        return getPlacementType() == 0 && o() != null;
    }

    public final Context m() {
        return (1 == getPlacementType() || l()) ? o() : this.n.get();
    }

    protected final boolean n() {
        return this.i;
    }

    private bh a(bh bhVar, bl blVar, String str) {
        if (gy.a(this.n.get(), str)) {
            return bhVar;
        }
        String[] strArrSplit = str.split("\\|");
        bh bhVarB = blVar.b(strArrSplit[0]);
        if (bhVarB == null) {
            return b(blVar.f, bhVar);
        }
        if (bhVarB.equals(bhVar)) {
            return null;
        }
        if (1 == strArrSplit.length || 2 == strArrSplit.length) {
            bhVarB.m = (byte) 1;
            return bhVarB;
        }
        bhVarB.m = bl.a(strArrSplit[2]);
        return bhVarB;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x005d  */
    private static byte b(String str) {
        switch (str.toLowerCase(Locale.US).trim()) {
            case "skip":
                return (byte) 2;
            case "reload":
            case "replay":
                return (byte) 3;
            case "exit":
                return (byte) 1;
            case "fullscreen":
                return (byte) 4;
            case "play":
                return (byte) 5;
            case "":
            default:
                return (byte) 0;
        }
    }

    public final void a(bh bhVar, boolean z) {
        bh bhVarB;
        ct ctVarF;
        if (!this.a.j || this.j || (bhVarB = b(this.a, bhVar)) == null) {
            return;
        }
        Map<String, String> mapA = a(bhVarB);
        bhVarB.i = bhVar.i;
        if ("VIDEO".equals(bhVarB.b) || bhVarB.h) {
            byte b2 = bhVarB.i;
            dd ddVar = this.h;
            if (ddVar != null) {
                ddVar.a((byte) 4);
            }
            if (b2 == 0) {
                return;
            }
            String str = bhVarB.r;
            if (2 == bhVarB.m && (ctVarF = ((bu) bhVarB).b().f()) != null && ctVarF.e != null && !ctVarF.e.trim().isEmpty()) {
                str = ctVarF.e;
            }
            if (!gy.a(E(), str)) {
                str = bhVarB.s;
                if (!gy.a(E(), str)) {
                    return;
                }
            }
            String strA = hb.a(str, mapA);
            if (this.r && !z) {
                k kVarH = h(this);
                if (kVarH == null) {
                    return;
                }
                c cVar = kVarH.m;
                if (cVar != null) {
                    if (1 == b2 && gy.a(strA)) {
                        cVar.c();
                    } else {
                        cVar.g();
                    }
                }
                this.D = bhVarB;
                this.E = strA;
                return;
            }
            a(bhVarB, b2, strA);
        }
    }

    public final void a(int i, bh bhVar) {
        if (this.y.contains(Integer.valueOf(i)) || this.j) {
            return;
        }
        z();
        a(i, (bj) bhVar);
    }

    @Override // com.inmobi.media.h
    public void setFullScreenActivityContext(Activity activity) {
        this.o = new WeakReference<>(activity);
    }

    public final Activity o() {
        WeakReference<Activity> weakReference = this.o;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    private void z() {
        bj bjVarA = this.a.a(0);
        if (this.y.contains(0) || bjVarA == null) {
            return;
        }
        a(0, bjVarA);
    }

    public final Map<String, String> a(bh bhVar) {
        bl blVar;
        HashMap map = new HashMap(3);
        if (!this.j && (blVar = this.a) != null) {
            map.put("$LTS", String.valueOf(blVar.d.z));
            bj bjVarA = bl.a(bhVar);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (bjVarA != null && 0 != bjVarA.z) {
                jCurrentTimeMillis = bjVarA.z;
            }
            map.put("$STS", String.valueOf(jCurrentTimeMillis));
            map.put("$TS", String.valueOf(System.currentTimeMillis()));
            map.putAll(this.a.a());
        }
        return map;
    }

    private static void b(bh bhVar, Map<String, String> map) {
        if (bhVar == null) {
            return;
        }
        bhVar.a("page_view", map);
    }

    final void a(boolean z) {
        if (z) {
            A();
        } else {
            B();
        }
    }

    static bs b(View view) {
        if (view != null) {
            return (bs) view.findViewWithTag("timerView");
        }
        return null;
    }

    protected static void c(View view) {
        bs bsVarB = b(view);
        if (bsVarB != null) {
            bsVarB.b();
        }
    }

    protected static void d(View view) {
        bs bsVarB = b(view);
        if (bsVarB == null || bsVarB.c == null || bsVarB.c.isRunning()) {
            return;
        }
        bsVarB.c.setCurrentPlayTime(bsVarB.b);
        bsVarB.c.start();
    }

    private void A() {
        el elVarC = C();
        if (elVarC != null) {
            elVarC.b.a();
        }
    }

    private void B() {
        el elVarC = C();
        if (elVarC != null) {
            elVarC.b.b();
        }
    }

    final void p() {
        final k kVarH = h(this);
        if (kVarH == null) {
            return;
        }
        c cVar = kVarH.m;
        if (cVar != null) {
            cVar.c();
        }
        this.J.a(hashCode(), new t<k>(this) { // from class: com.inmobi.media.k.6
            @Override // com.inmobi.media.t
            public final void a() {
                if (k.this.C == null) {
                    k.a(k.this);
                }
                int iA = InMobiAdActivity.a((h) k.this.C);
                Intent intent = new Intent(k.this.n.get(), (Class<?>) InMobiAdActivity.class);
                intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX", iA);
                intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 102);
                intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_IS_FULL_SCREEN", true);
                intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_TYPE", 201);
                if (!k.this.r) {
                    gu.a(k.this.n.get(), intent);
                } else {
                    k.this.s = intent;
                }
            }

            @Override // com.inmobi.media.t
            public final void b() {
                super.b();
                c cVarH = kVarH.h();
                if (cVarH != null) {
                    cVarH.a();
                }
            }
        });
    }

    public final void r() {
        if (q()) {
            this.p = true;
            c cVar = this.m;
            if (cVar == null || this.a.g == null) {
                return;
            }
            cVar.a(this.a.g);
        }
    }

    private void a(bu buVar) {
        ct ctVarF = buVar.b().f();
        if (ctVarF == null || !ctVarF.g) {
            return;
        }
        Iterator<bt> it = ctVarF.a("closeEndCard").iterator();
        while (it.hasNext()) {
            bu.a(it.next(), a((bh) buVar));
        }
        ctVarF.g = false;
    }

    private static k h(k kVar) {
        k kVar2;
        while (kVar != null) {
            if (kVar.o() != null || kVar == (kVar2 = kVar.l)) {
                return kVar;
            }
            kVar = kVar2;
        }
        return null;
    }

    private el C() {
        dd ddVar = this.h;
        ek ekVar = ddVar == null ? null : (ek) ddVar.a();
        if (ekVar != null) {
            this.A = ekVar.b;
        }
        return this.A;
    }

    private void a(bh bhVar, byte b2, String str) {
        if (1 == b2) {
            c(str);
        } else {
            a(str, bhVar.s, bhVar);
        }
    }

    private void a(String str, String str2, bh bhVar) {
        String strA;
        k kVarH;
        if (this.n.get() == null || (strA = gy.a(this.n.get(), str, str2)) == null || (kVarH = h(this)) == null) {
            return;
        }
        c cVar = kVarH.m;
        if (cVar != null && !this.r) {
            cVar.g();
        }
        if (strA.equals(str2)) {
            bhVar.a("TRACKER_EVENT_TYPE_FALLBACK_URL", a(bhVar));
        }
    }

    private void c(String str) {
        c cVar;
        Context context = this.n.get();
        if (context == null) {
            return;
        }
        if (o() == null && (cVar = this.m) != null) {
            cVar.c();
        }
        String strA = g.a(context);
        try {
            try {
                boolean z = getAdConfig().cctEnabled;
                if (strA != null && z) {
                    new cb(str, context, this).b();
                    return;
                }
                a(str);
            } catch (URISyntaxException unused) {
            }
        } catch (Exception unused2) {
            gy.b(context, str);
        }
    }

    private void D() {
        Context context = this.n.get();
        if (context instanceof Activity) {
            ((Activity) context).getApplication().unregisterActivityLifecycleCallbacks(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Context contextE = E();
        if (contextE == null || !contextE.equals(activity)) {
            return;
        }
        s();
    }

    public final void s() {
        this.k = false;
        d(i());
        A();
        dd ddVar = this.h;
        if (ddVar != null) {
            ddVar.a(E(), (byte) 0);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Context contextE = E();
        if (contextE == null || !contextE.equals(activity)) {
            return;
        }
        t();
    }

    private Context E() {
        Activity activityO = o();
        return activityO == null ? this.n.get() : activityO;
    }

    public void t() {
        this.k = true;
        c(i());
        B();
        dd ddVar = this.h;
        if (ddVar != null) {
            ddVar.a(E(), (byte) 1);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        dd ddVar = this.h;
        if (ddVar != null) {
            ddVar.a(activity, (byte) 2);
        }
        D();
    }

    public final void u() {
        bh bhVar = this.D;
        if (bhVar != null && this.E != null) {
            a(bhVar, bhVar.i, this.E);
        } else {
            if (this.s == null || this.n.get() == null) {
                return;
            }
            gu.a(this.n.get(), this.s);
        }
    }

    public final n v() {
        n nVar = this.t;
        return nVar == null ? this.F : nVar;
    }

    public final void w() {
        new a(this).start();
    }

    /* JADX INFO: compiled from: NativeAdContainer.java */
    final class a extends Thread {
        private WeakReference<k> b;

        a(k kVar) {
            this.b = new WeakReference<>(kVar);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            if (k.this.o() == null) {
                String unused = k.w;
                return;
            }
            k kVar = this.b.get();
            if (kVar == null || kVar.j) {
                return;
            }
            try {
                bl blVarK = kVar.k();
                if (k.this.o() != null && blVarK.e.length() != 0) {
                    String unused2 = k.w;
                    JSONObject jSONObjectB = blVarK.b();
                    if (jSONObjectB == null) {
                        return;
                    }
                    bl blVar = new bl(k.this.getPlacementType(), jSONObjectB, blVarK, k.this.getPlacementType() == 0, k.this.getAdConfig());
                    if (!blVar.d()) {
                        String unused3 = k.w;
                        return;
                    }
                    k kVarA = b.a(k.this.o(), (byte) 0, blVar, k.this.c, null, k.this.b, k.this.d, k.this.f, k.this.e);
                    String unused4 = k.w;
                    kVarA.a((h) kVar);
                    kVarA.t = kVar.t;
                    kVar.G = kVarA;
                    return;
                }
                String unused5 = k.w;
            } catch (Exception e) {
                String unused6 = k.w;
                fq.a().a(new gq(e));
            }
        }
    }

    public final p x() {
        if (this.H == null) {
            this.H = new p() { // from class: com.inmobi.media.k.9
                @Override // com.inmobi.media.p
                public final void a() {
                    c cVarH = k.this.h();
                    if (cVarH != null) {
                        cVarH.a();
                    }
                }

                @Override // com.inmobi.media.p
                public final void a_(n nVar) {
                    c cVarH = k.this.h();
                    if (cVarH != null) {
                        cVarH.b();
                    }
                }

                @Override // com.inmobi.media.p
                public final void b_(n nVar) {
                    c cVarH = k.this.h();
                    if (cVarH != null) {
                        cVarH.f();
                    }
                }

                @Override // com.inmobi.media.p
                public final void a(HashMap<Object, Object> map) {
                    c cVarH = k.this.h();
                    if (cVarH != null) {
                        cVarH.e();
                    }
                }

                @Override // com.inmobi.media.p
                public final void a_() {
                    c cVarH = k.this.h();
                    if (cVarH != null) {
                        cVarH.g();
                    }
                }

                @Override // com.inmobi.media.p
                public final void d_() {
                    c cVarH = k.this.h();
                    if (cVarH == null || k.this.getPlacementType() != 0) {
                        return;
                    }
                    cVarH.c();
                }

                @Override // com.inmobi.media.p
                public final io c_() {
                    return io.a();
                }
            };
        }
        return this.H;
    }

    @Override // com.inmobi.media.h
    public final void a(byte b2, Map<String, String> map) {
        if (this.j) {
            return;
        }
        if (b2 == 1) {
            this.a.d.a("load", map);
        } else {
            if (b2 != 2) {
                return;
            }
            this.a.d.a("client_fill", map);
        }
    }

    @Override // com.inmobi.media.h
    public final void e() {
        c cVar = this.m;
        if (cVar != null) {
            cVar.b();
        }
    }

    @Override // com.inmobi.media.h
    public final void f() {
        c cVar = this.m;
        if (cVar != null) {
            cVar.f();
        }
    }

    private void a(int i, bj bjVar) {
        if (this.j) {
            return;
        }
        this.y.add(Integer.valueOf(i));
        bjVar.z = System.currentTimeMillis();
        if (this.i) {
            b(bjVar, a(bjVar));
        } else {
            this.z.add(bjVar);
        }
    }

    private bh b(bl blVar, bh bhVar) {
        if (blVar == null) {
            return null;
        }
        String str = bhVar.r;
        String str2 = bhVar.s;
        bh bhVarA = str != null ? a(bhVar, blVar, str) : null;
        return (bhVarA != null || str2 == null) ? bhVarA : a(bhVar, blVar, str2);
    }

    public static bh a(bl blVar, bh bhVar) {
        while (blVar != null) {
            String str = bhVar.j;
            if (str != null && str.length() != 0) {
                String[] strArrSplit = str.split("\\|");
                if (1 != strArrSplit.length) {
                    bh bhVarB = blVar.b(strArrSplit[0]);
                    if (bhVarB != null) {
                        if (bhVarB.equals(bhVar)) {
                            return null;
                        }
                        bhVarB.l = b(strArrSplit[1]);
                        return bhVarB;
                    }
                    blVar = blVar.f;
                } else {
                    bhVar.l = b(strArrSplit[0]);
                    return bhVar;
                }
            } else {
                bhVar.l = (byte) 0;
                return bhVar;
            }
        }
        return null;
    }

    public final void a(View view, bh bhVar) {
        c cVar;
        if (this.j) {
            return;
        }
        z();
        bh bhVarB = b(this.a, bhVar);
        if (bhVarB != null) {
            Map<String, String> mapA = a(bhVarB);
            a(bhVarB, mapA);
            if (!bhVarB.equals(bhVar)) {
                a(bhVar, mapA);
            }
        } else {
            a(bhVar, a(bhVar));
        }
        k kVarH = h(this);
        if (kVarH == null) {
            return;
        }
        if (!bhVar.r.trim().isEmpty() && (cVar = kVarH.m) != null) {
            cVar.e();
        }
        bh bhVarA = a(this.a, bhVar);
        if (bhVarA != null) {
            if (view != null && "VIDEO".equals(bhVarA.b) && 5 == bhVarA.l) {
                view.setVisibility(4);
                bhVar.x = 4;
            }
            b(bhVarA);
        }
    }

    public void a(View view) {
        c cVar;
        if (this.i || this.j) {
            return;
        }
        this.i = true;
        this.a.d.a("Impression", a(this.a.d));
        z();
        for (bh bhVar : this.z) {
            b(bhVar, a(bhVar));
        }
        this.z.clear();
        this.h.a((byte) 0);
        k kVarH = h(this);
        if (kVarH == null || (cVar = kVarH.m) == null) {
            return;
        }
        cVar.d();
    }

    private static void a(bh bhVar, Map<String, String> map) {
        if (2 == bhVar.m) {
            ct ctVarF = ((bu) bhVar).b().f();
            if (ctVarF != null && (ctVarF.e != null || bhVar.r == null)) {
                if (ctVarF.d.size() > 0) {
                    Iterator<bt> it = ctVarF.a(TJAdUnitConstants.String.CLICK).iterator();
                    while (it.hasNext()) {
                        bh.a(it.next(), map);
                    }
                    return;
                }
                return;
            }
            bhVar.a(TJAdUnitConstants.String.CLICK, map);
            return;
        }
        bhVar.a(TJAdUnitConstants.String.CLICK, map);
    }

    protected void b(bh bhVar) {
        et etVar;
        byte b2 = bhVar.l;
        if (b2 != 0) {
            if (b2 == 1) {
                try {
                    if (this.t != null) {
                        this.t.e("window.imraid.broadcastEvent('close');");
                    }
                    b();
                    return;
                } catch (Exception e) {
                    ha.a((byte) 2, "InMobi", "SDK encountered unexpected error in exiting video");
                    fq.a().a(new gq(e));
                    return;
                }
            }
            if (b2 != 3) {
                if (b2 == 4) {
                    try {
                        if (getPlacementType() == 0) {
                            p();
                            return;
                        }
                        return;
                    } catch (Exception e2) {
                        ha.a((byte) 2, "InMobi", "SDK encountered unexpected error in launching fullscreen ad");
                        fq.a().a(new gq(e2));
                        return;
                    }
                }
                if (b2 != 5) {
                    this.p = true;
                    n nVar = this.t;
                    if (nVar != null && nVar != null) {
                        nVar.e("window.imraid.broadcastEvent('skip');");
                    }
                    c(i());
                    c(bhVar);
                    return;
                }
                return;
            }
            try {
                if (this.t != null) {
                    this.t.e("window.imraid.broadcastEvent('replay');");
                }
                if (i() != null) {
                    View viewI = i();
                    ViewGroup viewGroup = (ViewGroup) viewI.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(viewI);
                    }
                }
                k kVar = this.l;
                bs bsVarB = b(kVar.i());
                if (bsVarB != null && bsVarB.c != null && bsVarB.c.isRunning()) {
                    bsVarB.c.setCurrentPlayTime(bsVarB.a * 1000);
                    bsVarB.a(1.0f);
                }
                if ("VIDEO".equals(bhVar.b) && (kVar instanceof l) && (etVar = (et) kVar.getVideoContainerView()) != null) {
                    es videoView = etVar.getVideoView();
                    bu buVar = (bu) videoView.getTag();
                    if (buVar != null) {
                        if (buVar.a()) {
                            videoView.e();
                        } else {
                            videoView.d();
                        }
                    } else if (1 == getPlacementType()) {
                        videoView.e();
                    } else {
                        videoView.d();
                    }
                    a(buVar);
                    videoView.start();
                }
            } catch (Exception e3) {
                ha.a((byte) 2, "InMobi", "SDK encountered unexpected error in replaying video");
                fq.a().a(new gq(e3));
            }
        }
    }

    @Override // com.inmobi.media.h
    public final void b() {
        k kVarH;
        et etVar;
        try {
            if (this.j || (kVarH = h(this)) == null) {
                return;
            }
            kVarH.r();
            InMobiAdActivity.a((Object) kVarH);
            if ((kVarH instanceof l) && (etVar = (et) ((l) kVarH).getVideoContainerView()) != null) {
                es videoView = etVar.getVideoView();
                bu buVar = (bu) videoView.getTag();
                buVar.v.put("seekPosition", Integer.valueOf(videoView.getCurrentPosition()));
                buVar.v.put("lastMediaVolume", Integer.valueOf(videoView.getVolume()));
                if (buVar.y != null) {
                    ((bu) buVar.y).a(buVar);
                }
                a(buVar);
            }
            Activity activity = kVarH.o == null ? null : kVarH.o.get();
            if (activity instanceof InMobiAdActivity) {
                ((InMobiAdActivity) activity).a = true;
                activity.finish();
                if (this.B != -1) {
                    activity.overridePendingTransition(0, this.B);
                }
            }
            this.l.C = null;
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.inmobi.media.k.7
                @Override // java.lang.Runnable
                public final void run() {
                    k.this.l.J.a(k.this.l.hashCode(), k.this.l.K);
                }
            });
        } catch (Exception e) {
            ha.a((byte) 2, "InMobi", "SDK encountered unexpected error in exiting video");
            fq.a().a(new gq(e));
        }
    }

    public final void a(n nVar) {
        if (this.u == 0 && this.F == null && this.t == null) {
            this.F = nVar;
        }
    }

    public final void c(bh bhVar) {
        ct ctVarF;
        k kVar = this.G;
        if (kVar != null && i() != null) {
            try {
                ViewGroup viewGroup = (ViewGroup) i();
                View viewA = kVar.getViewableAd().a(null, viewGroup, false);
                if (viewA != null) {
                    viewGroup.addView(viewA);
                    viewA.setClickable(true);
                    kVar.A();
                    if (!(bhVar instanceof bu) || (ctVarF = ((bu) bhVar).b().f()) == null) {
                        return;
                    }
                    ctVarF.g = true;
                    return;
                }
                b();
                return;
            } catch (Exception e) {
                b();
                fq.a().a(new gq(e));
                return;
            }
        }
        ha.a((byte) 2, "InMobi", "Failed to show end card");
        b();
    }

    @Override // com.inmobi.media.h
    public /* bridge */ /* synthetic */ Object getDataModel() {
        return this.a;
    }

    static /* synthetic */ void a(k kVar) {
        JSONObject jSONObjectB;
        bl blVar = kVar.a;
        if (blVar.e.length() == 0 || (jSONObjectB = blVar.b()) == null) {
            return;
        }
        bl blVar2 = new bl(kVar.getPlacementType(), jSONObjectB, blVar, kVar.getPlacementType() == 0, kVar.getAdConfig());
        blVar2.c = blVar.c;
        blVar2.j = blVar.j;
        Context context = kVar.n.get();
        if (!blVar2.d() || context == null) {
            return;
        }
        k kVarA = b.a(context, (byte) 0, blVar2, kVar.c, kVar.g, kVar.b, kVar.d, kVar.f, kVar.e);
        kVar.C = kVarA;
        kVarA.a((h) kVar);
        c cVar = kVar.m;
        if (cVar != null) {
            kVar.C.m = cVar;
        }
        if (blVar.c) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.inmobi.media.k.5
                @Override // java.lang.Runnable
                public final void run() {
                    k.this.C.getViewableAd().a(null, new RelativeLayout(k.this.m()), false);
                }
            });
        }
    }
}
