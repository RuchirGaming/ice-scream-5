package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: ExpressAdLoadManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class b {
    private static Set<b> j = Collections.synchronizedSet(new HashSet());
    private AdSlot a;
    private Context c;
    private TTAdNative.NativeExpressAdListener d;
    private List<com.bytedance.sdk.openadsdk.core.e.i> f;
    private List<com.bytedance.sdk.openadsdk.core.e.i> g;
    private a h;
    private final AtomicBoolean e = new AtomicBoolean(false);
    private int i = 5;
    private ScheduledFuture<?> k = null;
    private ScheduledFuture<?> l = null;
    private ScheduledFuture<?> m = null;
    private final o b = com.bytedance.sdk.openadsdk.core.n.f();

    /* JADX INFO: compiled from: ExpressAdLoadManager.java */
    public interface a {
        void a();

        void a(List<com.bytedance.sdk.openadsdk.core.e.i> list);
    }

    private b(Context context) {
        if (context != null) {
            this.c = context.getApplicationContext();
        } else {
            this.c = com.bytedance.sdk.openadsdk.core.n.a();
        }
        j.add(this);
    }

    public static b a(Context context) {
        return new b(context);
    }

    public void a(AdSlot adSlot, int i, TTAdNative.NativeExpressAdListener nativeExpressAdListener, int i2) {
        a(adSlot, i, nativeExpressAdListener, null, i2);
    }

    public void a(AdSlot adSlot, int i, TTAdNative.NativeExpressAdListener nativeExpressAdListener, a aVar, int i2) {
        if (this.e.get()) {
            q.e("ExpressAdLoadManager", "express ad is loading...");
            return;
        }
        this.i = i;
        this.e.set(true);
        this.a = adSlot;
        this.d = nativeExpressAdListener;
        this.h = aVar;
        a(adSlot, nativeExpressAdListener);
    }

    private void a(AdSlot adSlot, TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
        if (adSlot == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.e.j jVar = new com.bytedance.sdk.openadsdk.core.e.j();
        jVar.e = 2;
        this.b.a(adSlot, jVar, this.i, new o.a() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.b.1
            @Override // com.bytedance.sdk.openadsdk.core.o.a
            public void a(int i, String str) {
                b.this.a(i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.a
            public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                if (aVar.b() == null || aVar.b().isEmpty()) {
                    b.this.a(-3, com.bytedance.sdk.openadsdk.core.f.a(-3));
                    return;
                }
                b.this.f = aVar.b();
                b.this.g = aVar.b();
                b.this.a();
                b.this.b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        List<com.bytedance.sdk.openadsdk.core.e.i> list = this.f;
        if (list == null) {
            return;
        }
        for (com.bytedance.sdk.openadsdk.core.e.i iVar : list) {
            if (iVar.af() && iVar.H() != null && !iVar.H().isEmpty()) {
                for (com.bytedance.sdk.openadsdk.core.e.h hVar : iVar.H()) {
                    if (!TextUtils.isEmpty(hVar.a())) {
                        com.bytedance.sdk.openadsdk.j.e.c().g().a(hVar.a(), com.bytedance.sdk.openadsdk.j.a.b.a(), hVar.b(), hVar.c());
                    }
                }
            }
            if (com.bytedance.sdk.openadsdk.core.e.i.e(iVar) && iVar.B() != null && iVar.B().h() != null) {
                if (com.bytedance.sdk.openadsdk.core.n.h().b(String.valueOf(ag.d(iVar.S()))) && com.bytedance.sdk.openadsdk.core.n.h().A()) {
                    com.bytedance.sdk.openadsdk.core.video.e.c.a(new com.bytedance.sdk.openadsdk.k.f.b().a(iVar.B().h()).a(204800).b(iVar.B().k()));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.e.getAndSet(false)) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.b.2
                @Override // java.lang.Runnable
                public void run() {
                    if (b.this.g == null || b.this.g.size() <= 0) {
                        if (b.this.d != null) {
                            b.this.d.onError(108, com.bytedance.sdk.openadsdk.core.f.a(108));
                            b.this.a(108);
                        }
                        if (b.this.h != null) {
                            b.this.h.a();
                        }
                    } else {
                        if (b.this.d != null) {
                            ArrayList arrayList = new ArrayList(b.this.g.size());
                            Iterator it = b.this.g.iterator();
                            while (it.hasNext()) {
                                arrayList.add(b.this.a((com.bytedance.sdk.openadsdk.core.e.i) it.next()));
                            }
                            if (!arrayList.isEmpty()) {
                                b.this.d.onNativeExpressAdLoad(arrayList);
                            } else {
                                b.this.d.onError(103, com.bytedance.sdk.openadsdk.core.f.a(103));
                                b.this.a(103);
                            }
                        }
                        if (b.this.h != null) {
                            b.this.h.a(b.this.g);
                        }
                    }
                    b.this.c();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        List<com.bytedance.sdk.openadsdk.core.e.i> list = this.f;
        com.bytedance.sdk.openadsdk.i.a.b bVarE = com.bytedance.sdk.openadsdk.i.a.b.b().a(this.i).c(this.a.getCodeId()).e((list == null || list.size() <= 0) ? "" : ag.h(this.f.get(0).S()));
        bVarE.b(i).f(com.bytedance.sdk.openadsdk.core.f.a(i));
        com.bytedance.sdk.openadsdk.i.a.a().b(bVarE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, String str) {
        if (this.e.getAndSet(false)) {
            TTAdNative.NativeExpressAdListener nativeExpressAdListener = this.d;
            if (nativeExpressAdListener != null) {
                nativeExpressAdListener.onError(i, str);
            }
            a aVar = this.h;
            if (aVar != null) {
                aVar.a();
            }
            c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TTNativeExpressAd a(com.bytedance.sdk.openadsdk.core.e.i iVar) {
        int i = this.i;
        if (i == 1) {
            if (iVar.B() != null) {
                return new com.bytedance.sdk.openadsdk.core.bannerexpress.c(this.c, iVar, this.a);
            }
            return new com.bytedance.sdk.openadsdk.core.bannerexpress.b(this.c, iVar, this.a);
        }
        if (i == 2) {
            if (iVar.B() != null) {
                return new com.bytedance.sdk.openadsdk.core.d.c(this.c, iVar, this.a);
            }
            return new com.bytedance.sdk.openadsdk.core.d.b(this.c, iVar, this.a);
        }
        if (i != 5) {
            if (i != 9) {
                return null;
            }
            return new m(this.c, iVar, this.a);
        }
        if (iVar.B() != null) {
            return new n(this.c, iVar, this.a);
        }
        return new k(this.c, iVar, this.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        List<com.bytedance.sdk.openadsdk.core.e.i> list = this.f;
        if (list != null) {
            list.clear();
        }
        List<com.bytedance.sdk.openadsdk.core.e.i> list2 = this.g;
        if (list2 != null) {
            list2.clear();
        }
        a(true);
        b(true);
        c(true);
        d();
    }

    private void a(boolean z) {
        try {
            if (this.l == null || this.l.isCancelled()) {
                return;
            }
            q.e("ExpressAdLoadManager", "CheckValidFutureTask-->cancel......success=" + this.l.cancel(z));
        } catch (Throwable unused) {
        }
    }

    private void b(boolean z) {
        try {
            if (this.m == null || this.m.isCancelled()) {
                return;
            }
            q.b("ExpressAdLoadManager", "CheckValidDoneFutureTask-->cancel.....success=" + this.m.cancel(z));
        } catch (Throwable unused) {
        }
    }

    private void c(boolean z) {
        try {
            if (this.k == null || this.k.isCancelled()) {
                return;
            }
            q.e("ExpressAdLoadManager", "TimeOutFutureTask-->cancel......success=" + this.k.cancel(z));
        } catch (Throwable unused) {
        }
    }

    private void d() {
        j.remove(this);
    }
}
