package com.yandex.mobile.ads.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.environment.TokenConstants;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class wm implements wd, wz {
    public static final Map<String, int[]> a;
    public static final long[] b;
    public static final long[] c;
    public static final long[] d;
    public static final long[] e;
    private static wm f;
    private final Context g;
    private final SparseArray<Long> h;
    private final yb<wd.a> i;
    private final yp j;
    private final xw k;
    private int l;
    private long m;
    private long n;
    private int o;
    private long p;
    private long q;
    private long r;
    private long s;
    private boolean t;
    private int u;

    @Override // com.yandex.mobile.ads.impl.wd
    public final wz a() {
        return this;
    }

    /* synthetic */ wm(Context context, SparseArray sparseArray, int i, xw xwVar, boolean z, byte b2) {
        this(context, sparseArray, i, xwVar, z);
    }

    public static final class a {
        private final Context a;
        private SparseArray<Long> b;
        private int c;
        private xw d;
        private boolean e;

        public a(Context context) {
            this.a = context == null ? null : context.getApplicationContext();
            int[] iArr = wm.a.get(yw.b(context));
            iArr = iArr == null ? new int[]{2, 2, 2, 2} : iArr;
            SparseArray<Long> sparseArray = new SparseArray<>(6);
            sparseArray.append(0, 1000000L);
            sparseArray.append(2, Long.valueOf(wm.b[iArr[0]]));
            sparseArray.append(3, Long.valueOf(wm.c[iArr[1]]));
            sparseArray.append(4, Long.valueOf(wm.d[iArr[2]]));
            sparseArray.append(5, Long.valueOf(wm.e[iArr[3]]));
            sparseArray.append(7, Long.valueOf(wm.b[iArr[0]]));
            sparseArray.append(9, Long.valueOf(wm.e[iArr[3]]));
            this.b = sparseArray;
            this.c = 2000;
            this.d = xw.a;
            this.e = true;
        }

        public final wm a() {
            return new wm(this.a, this.b, this.c, this.d, this.e, (byte) 0);
        }
    }

    public static synchronized wm a(Context context) {
        if (f == null) {
            f = new a(context).a();
        }
        return f;
    }

    @Deprecated
    public wm() {
        this(null, new SparseArray(), 2000, xw.a, false);
    }

    private wm(Context context, SparseArray<Long> sparseArray, int i, xw xwVar, boolean z) {
        this.g = context == null ? null : context.getApplicationContext();
        this.h = sparseArray;
        this.i = new yb<>();
        this.j = new yp(i);
        this.k = xwVar;
        int iA = context == null ? 0 : yw.a(context);
        this.o = iA;
        this.r = a(iA);
        if (context == null || !z) {
            return;
        }
        b.a(context).a(this);
    }

    @Override // com.yandex.mobile.ads.impl.wd
    public final void a(Handler handler, wd.a aVar) {
        this.i.a(handler, aVar);
    }

    @Override // com.yandex.mobile.ads.impl.wd
    public final void a(wd.a aVar) {
        this.i.a(aVar);
    }

    @Override // com.yandex.mobile.ads.impl.wz
    public final synchronized void a(boolean z) {
        if (z) {
            if (this.l == 0) {
                this.m = this.k.a();
            }
            this.l++;
        }
    }

    @Override // com.yandex.mobile.ads.impl.wz
    public final synchronized void a(boolean z, int i) {
        if (z) {
            this.n += (long) i;
        }
    }

    @Override // com.yandex.mobile.ads.impl.wz
    public final synchronized void b(boolean z) {
        if (z) {
            xu.b(this.l > 0);
            long jA = this.k.a();
            int i = (int) (jA - this.m);
            this.p += (long) i;
            this.q += this.n;
            if (i > 0) {
                this.j.a((int) Math.sqrt(this.n), (this.n * 8000.0f) / i);
                if (this.p >= 2000 || this.q >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                    this.r = (long) this.j.b();
                }
                a(i, this.n, this.r);
                this.m = jA;
                this.n = 0L;
            }
            this.l--;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b() {
        int iA;
        if (this.t) {
            iA = this.u;
        } else {
            iA = this.g == null ? 0 : yw.a(this.g);
        }
        if (this.o == iA) {
            return;
        }
        this.o = iA;
        if (iA != 1 && iA != 0 && iA != 8) {
            this.r = a(iA);
            long jA = this.k.a();
            a(this.l > 0 ? (int) (jA - this.m) : 0, this.n, this.r);
            this.m = jA;
            this.n = 0L;
            this.q = 0L;
            this.p = 0L;
            this.j.a();
        }
    }

    private void a(final int i, final long j, final long j2) {
        if (i == 0 && j == 0 && j2 == this.s) {
            return;
        }
        this.s = j2;
        this.i.a(new yb.a() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$wm$MDQTRhq18GVK--D6iOU-8ZZuUfA
            @Override // com.yandex.mobile.ads.impl.yb.a
            public final void sendTo(Object obj) {
                int i2 = i;
                long j3 = j;
                long j4 = j2;
                ((wd.a) obj).i();
            }
        });
    }

    private long a(int i) {
        Long l = this.h.get(i);
        if (l == null) {
            l = this.h.get(0);
        }
        if (l == null) {
            l = 1000000L;
        }
        return l.longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b extends BroadcastReceiver {
        private static b a;
        private final Handler b = new Handler(Looper.getMainLooper());
        private final ArrayList<WeakReference<wm>> c = new ArrayList<>();

        public static synchronized b a(Context context) {
            if (a == null) {
                a = new b();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(a, intentFilter);
            }
            return a;
        }

        private b() {
        }

        public final synchronized void a(final wm wmVar) {
            a();
            this.c.add(new WeakReference<>(wmVar));
            this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$wm$b$HwuHLLd5yM5F9yLjjzbEIQeU6dg
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b(wmVar);
                }
            });
        }

        @Override // android.content.BroadcastReceiver
        public final synchronized void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            a();
            for (int i = 0; i < this.c.size(); i++) {
                wm wmVar = this.c.get(i).get();
                if (wmVar != null) {
                    wmVar.b();
                }
            }
        }

        private void a() {
            for (int size = this.c.size() - 1; size >= 0; size--) {
                if (this.c.get(size).get() == null) {
                    this.c.remove(size);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(wm wmVar) {
            wmVar.b();
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("AD", new int[]{0, 2, 0, 0});
        map.put("AE", new int[]{2, 4, 4, 4});
        map.put("AF", new int[]{4, 4, 3, 3});
        map.put("AG", new int[]{4, 2, 2, 3});
        map.put("AI", new int[]{0, 3, 2, 4});
        map.put("AL", new int[]{1, 2, 0, 1});
        map.put("AM", new int[]{2, 2, 1, 2});
        map.put("AO", new int[]{3, 4, 3, 1});
        map.put("AQ", new int[]{4, 2, 2, 2});
        map.put("AR", new int[]{2, 3, 1, 2});
        map.put("AS", new int[]{2, 2, 4, 2});
        map.put("AT", new int[]{0, 3, 0, 0});
        map.put("AU", new int[]{0, 2, 0, 1});
        map.put("AW", new int[]{1, 1, 2, 4});
        map.put("AX", new int[]{0, 1, 0, 0});
        map.put("AZ", new int[]{3, 3, 3, 3});
        map.put("BA", new int[]{1, 1, 0, 1});
        map.put("BB", new int[]{0, 3, 0, 0});
        map.put("BD", new int[]{2, 0, 4, 3});
        map.put("BE", new int[]{0, 1, 2, 3});
        map.put("BF", new int[]{4, 4, 4, 1});
        map.put("BG", new int[]{0, 1, 0, 0});
        map.put("BH", new int[]{1, 0, 3, 4});
        map.put("BI", new int[]{4, 4, 4, 4});
        map.put("BJ", new int[]{4, 4, 3, 4});
        map.put("BL", new int[]{1, 0, 4, 3});
        map.put("BM", new int[]{0, 1, 0, 0});
        map.put("BN", new int[]{4, 0, 2, 4});
        map.put("BO", new int[]{1, 3, 3, 3});
        map.put("BQ", new int[]{1, 0, 1, 0});
        map.put("BR", new int[]{2, 4, 3, 1});
        map.put("BS", new int[]{3, 1, 1, 3});
        map.put("BT", new int[]{3, 0, 3, 1});
        map.put("BW", new int[]{3, 4, 3, 3});
        map.put("BY", new int[]{0, 1, 1, 1});
        map.put("BZ", new int[]{1, 3, 2, 1});
        map.put("CA", new int[]{0, 3, 2, 2});
        map.put("CD", new int[]{3, 4, 2, 2});
        map.put("CF", new int[]{4, 3, 2, 2});
        map.put("CG", new int[]{3, 4, 1, 1});
        map.put("CH", new int[]{0, 0, 0, 0});
        map.put("CI", new int[]{3, 4, 3, 3});
        map.put("CK", new int[]{2, 0, 1, 0});
        map.put("CL", new int[]{1, 2, 2, 3});
        map.put("CM", new int[]{3, 4, 3, 2});
        map.put("CN", new int[]{1, 0, 1, 1});
        map.put("CO", new int[]{2, 3, 3, 2});
        map.put("CR", new int[]{2, 2, 4, 4});
        map.put("CU", new int[]{4, 4, 2, 1});
        map.put("CV", new int[]{2, 3, 3, 2});
        map.put("CW", new int[]{1, 1, 0, 0});
        map.put("CY", new int[]{1, 1, 0, 0});
        map.put("CZ", new int[]{0, 1, 0, 0});
        map.put("DE", new int[]{0, 1, 2, 3});
        map.put("DJ", new int[]{4, 2, 4, 4});
        map.put("DK", new int[]{0, 0, 1, 0});
        map.put("DM", new int[]{1, 1, 0, 2});
        map.put("DO", new int[]{3, 3, 4, 4});
        map.put("DZ", new int[]{3, 3, 4, 4});
        map.put("EC", new int[]{2, 3, 4, 2});
        map.put("EE", new int[]{0, 0, 0, 0});
        map.put("EG", new int[]{3, 4, 2, 1});
        map.put("EH", new int[]{2, 0, 3, 1});
        map.put("ER", new int[]{4, 2, 4, 4});
        map.put("ES", new int[]{0, 1, 1, 1});
        map.put("ET", new int[]{4, 4, 4, 1});
        map.put("FI", new int[]{0, 0, 1, 0});
        map.put("FJ", new int[]{3, 0, 4, 4});
        map.put("FK", new int[]{2, 2, 2, 1});
        map.put("FM", new int[]{3, 2, 4, 1});
        map.put("FO", new int[]{1, 1, 0, 0});
        map.put("FR", new int[]{1, 1, 1, 1});
        map.put("GA", new int[]{3, 2, 2, 2});
        map.put("GB", new int[]{0, 1, 1, 1});
        map.put("GD", new int[]{1, 1, 3, 1});
        map.put("GE", new int[]{1, 0, 1, 4});
        map.put("GF", new int[]{2, 0, 1, 3});
        map.put("GG", new int[]{1, 0, 0, 0});
        map.put("GH", new int[]{3, 3, 3, 3});
        map.put("GI", new int[]{4, 4, 0, 0});
        map.put("GL", new int[]{2, 1, 1, 2});
        map.put("GM", new int[]{4, 3, 2, 4});
        map.put("GN", new int[]{3, 4, 4, 2});
        map.put("GP", new int[]{2, 1, 3, 4});
        map.put("GQ", new int[]{4, 4, 4, 0});
        map.put("GR", new int[]{1, 1, 0, 1});
        map.put("GT", new int[]{3, 2, 2, 2});
        map.put("GU", new int[]{1, 0, 2, 2});
        map.put("GW", new int[]{3, 4, 4, 3});
        map.put("GY", new int[]{3, 2, 1, 1});
        map.put("HK", new int[]{0, 2, 3, 4});
        map.put("HN", new int[]{3, 1, 3, 3});
        map.put("HR", new int[]{1, 1, 0, 1});
        map.put("HT", new int[]{4, 4, 4, 4});
        map.put("HU", new int[]{0, 1, 0, 0});
        map.put("ID", new int[]{2, 2, 2, 3});
        map.put("IE", new int[]{1, 0, 1, 1});
        map.put("IL", new int[]{1, 0, 2, 3});
        map.put("IM", new int[]{0, 0, 0, 1});
        map.put("IN", new int[]{2, 2, 4, 3});
        map.put("IO", new int[]{4, 4, 2, 3});
        map.put("IQ", new int[]{3, 3, 4, 2});
        map.put("IR", new int[]{3, 0, 2, 1});
        map.put(IronSourceConstants.INTERSTITIAL_EVENT_TYPE, new int[]{0, 1, 0, 0});
        map.put("IT", new int[]{1, 1, 1, 2});
        map.put("JE", new int[]{1, 0, 0, 1});
        map.put("JM", new int[]{3, 3, 3, 4});
        map.put("JO", new int[]{1, 2, 1, 1});
        map.put("JP", new int[]{0, 2, 0, 0});
        map.put("KE", new int[]{3, 4, 3, 3});
        map.put("KG", new int[]{2, 0, 2, 2});
        map.put("KH", new int[]{1, 0, 4, 3});
        map.put("KI", new int[]{4, 4, 4, 0});
        map.put("KM", new int[]{4, 3, 2, 4});
        map.put("KN", new int[]{1, 0, 2, 4});
        map.put("KP", new int[]{4, 2, 0, 2});
        map.put("KR", new int[]{0, 1, 0, 1});
        map.put("KW", new int[]{2, 3, 1, 2});
        map.put("KY", new int[]{3, 1, 2, 3});
        map.put("KZ", new int[]{1, 2, 2, 2});
        map.put("LA", new int[]{2, 2, 1, 1});
        map.put("LB", new int[]{3, 2, 0, 0});
        map.put("LC", new int[]{1, 1, 0, 0});
        map.put("LI", new int[]{0, 0, 1, 1});
        map.put("LK", new int[]{2, 0, 2, 3});
        map.put("LR", new int[]{3, 4, 4, 2});
        map.put("LS", new int[]{3, 3, 2, 2});
        map.put("LT", new int[]{0, 0, 0, 0});
        map.put("LU", new int[]{0, 0, 0, 0});
        map.put("LV", new int[]{0, 0, 0, 0});
        map.put("LY", new int[]{3, 3, 4, 3});
        map.put(RequestConfiguration.MAX_AD_CONTENT_RATING_MA, new int[]{3, 2, 3, 2});
        map.put("MC", new int[]{0, 4, 0, 0});
        map.put(TokenConstants.MINIMIZED_META_DATA, new int[]{1, 1, 0, 0});
        map.put("ME", new int[]{1, 3, 1, 2});
        map.put("MF", new int[]{2, 3, 1, 1});
        map.put("MG", new int[]{3, 4, 2, 3});
        map.put("MH", new int[]{4, 0, 2, 4});
        map.put("MK", new int[]{1, 0, 0, 0});
        map.put("ML", new int[]{4, 4, 2, 0});
        map.put("MM", new int[]{3, 3, 2, 2});
        map.put("MN", new int[]{2, 3, 1, 1});
        map.put("MO", new int[]{0, 0, 4, 4});
        map.put("MP", new int[]{0, 2, 1, 2});
        map.put("MQ", new int[]{2, 1, 1, 3});
        map.put("MR", new int[]{4, 2, 4, 4});
        map.put("MS", new int[]{1, 4, 3, 4});
        map.put("MT", new int[]{0, 0, 0, 0});
        map.put("MU", new int[]{2, 2, 4, 4});
        map.put("MV", new int[]{4, 3, 2, 4});
        map.put("MW", new int[]{3, 1, 1, 1});
        map.put("MX", new int[]{2, 4, 3, 3});
        map.put("MY", new int[]{2, 1, 3, 3});
        map.put("MZ", new int[]{3, 3, 3, 3});
        map.put("NA", new int[]{4, 3, 3, 3});
        map.put("NC", new int[]{2, 0, 4, 4});
        map.put("NE", new int[]{4, 4, 4, 4});
        map.put("NF", new int[]{1, 2, 2, 0});
        map.put("NG", new int[]{3, 3, 2, 2});
        map.put("NI", new int[]{3, 2, 4, 3});
        map.put("NL", new int[]{0, 2, 3, 2});
        map.put("NO", new int[]{0, 2, 1, 0});
        map.put("NP", new int[]{2, 2, 2, 2});
        map.put("NR", new int[]{4, 0, 3, 2});
        map.put("NZ", new int[]{0, 0, 1, 2});
        map.put("OM", new int[]{2, 3, 0, 2});
        map.put("PA", new int[]{1, 3, 3, 3});
        map.put("PE", new int[]{2, 4, 4, 4});
        map.put("PF", new int[]{2, 1, 1, 1});
        map.put(RequestConfiguration.MAX_AD_CONTENT_RATING_PG, new int[]{4, 3, 3, 2});
        map.put("PH", new int[]{3, 0, 3, 4});
        map.put("PK", new int[]{3, 2, 3, 2});
        map.put("PL", new int[]{1, 0, 1, 2});
        map.put("PM", new int[]{0, 2, 2, 0});
        map.put("PR", new int[]{2, 2, 2, 2});
        map.put("PS", new int[]{3, 3, 1, 4});
        map.put("PT", new int[]{1, 1, 0, 0});
        map.put("PW", new int[]{1, 1, 3, 0});
        map.put("PY", new int[]{2, 0, 3, 3});
        map.put("QA", new int[]{2, 3, 1, 1});
        map.put("RE", new int[]{1, 0, 2, 2});
        map.put("RO", new int[]{0, 1, 1, 2});
        map.put("RS", new int[]{1, 2, 0, 0});
        map.put("RU", new int[]{0, 1, 0, 1});
        map.put("RW", new int[]{4, 4, 4, 4});
        map.put("SA", new int[]{2, 2, 2, 1});
        map.put("SB", new int[]{4, 4, 4, 1});
        map.put("SC", new int[]{4, 2, 0, 1});
        map.put("SD", new int[]{4, 4, 4, 4});
        map.put("SE", new int[]{0, 1, 0, 0});
        map.put("SG", new int[]{1, 0, 3, 3});
        map.put("SH", new int[]{4, 2, 2, 2});
        map.put("SI", new int[]{0, 1, 0, 0});
        map.put("SJ", new int[]{2, 2, 2, 4});
        map.put("SK", new int[]{0, 1, 0, 0});
        map.put("SL", new int[]{4, 3, 3, 1});
        map.put("SM", new int[]{0, 0, 1, 2});
        map.put("SN", new int[]{4, 4, 4, 3});
        map.put("SO", new int[]{3, 4, 3, 4});
        map.put("SR", new int[]{2, 2, 2, 1});
        map.put("SS", new int[]{4, 4, 4, 4});
        map.put("ST", new int[]{2, 3, 1, 2});
        map.put("SV", new int[]{2, 2, 4, 4});
        map.put("SX", new int[]{2, 4, 1, 0});
        map.put("SY", new int[]{4, 3, 1, 1});
        map.put("SZ", new int[]{4, 4, 3, 4});
        map.put("TC", new int[]{1, 2, 1, 0});
        map.put("TD", new int[]{4, 4, 4, 3});
        map.put("TG", new int[]{3, 2, 1, 0});
        map.put("TH", new int[]{1, 3, 3, 3});
        map.put("TJ", new int[]{4, 4, 4, 4});
        map.put("TL", new int[]{4, 2, 4, 4});
        map.put("TM", new int[]{4, 2, 2, 2});
        map.put("TN", new int[]{2, 1, 1, 1});
        map.put("TO", new int[]{4, 3, 4, 4});
        map.put("TR", new int[]{1, 2, 1, 1});
        map.put("TT", new int[]{1, 3, 2, 4});
        map.put("TV", new int[]{4, 2, 3, 4});
        map.put("TW", new int[]{0, 0, 0, 0});
        map.put("TZ", new int[]{3, 4, 3, 3});
        map.put(TokenConstants.MINIMIZED_USER_AGENT, new int[]{0, 3, 1, 1});
        map.put("UG", new int[]{3, 2, 2, 3});
        map.put("US", new int[]{0, 1, 2, 2});
        map.put("UY", new int[]{2, 1, 2, 2});
        map.put("UZ", new int[]{2, 2, 3, 2});
        map.put("VA", new int[]{0, 2, 2, 2});
        map.put("VC", new int[]{2, 3, 0, 2});
        map.put("VE", new int[]{4, 4, 4, 4});
        map.put("VG", new int[]{3, 1, 2, 4});
        map.put("VI", new int[]{1, 4, 4, 3});
        map.put("VN", new int[]{0, 1, 3, 4});
        map.put("VU", new int[]{4, 0, 3, 3});
        map.put("WS", new int[]{3, 2, 4, 3});
        map.put("XK", new int[]{1, 2, 1, 0});
        map.put("YE", new int[]{4, 4, 4, 3});
        map.put("YT", new int[]{2, 2, 2, 3});
        map.put("ZA", new int[]{2, 3, 2, 2});
        map.put("ZM", new int[]{3, 2, 3, 3});
        map.put("ZW", new int[]{3, 3, 2, 3});
        a = Collections.unmodifiableMap(map);
        b = new long[]{5800000, 3500000, 1900000, 1000000, 520000};
        c = new long[]{204000, 154000, 139000, 122000, 102000};
        d = new long[]{2200000, 1150000, 810000, 640000, 450000};
        e = new long[]{4900000, 2300000, 1500000, 970000, 540000};
    }
}
