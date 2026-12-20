package com.inmobi.media;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.GravityCompat;
import com.yandex.mobile.ads.video.tracking.Tracker;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: NativeLayoutInflater.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class el implements eo.a {
    private static final String d = el.class.getSimpleName();
    private static Handler m = new Handler(Looper.getMainLooper());
    eu c;
    private final WeakReference<Context> e;
    private final bl f;
    private final k g;
    private final ez h;
    private c i;
    private a j;
    private b k;
    private ep l;
    private n o;
    int a = 0;
    private boolean n = false;
    public final ee b = new ee();

    /* JADX INFO: compiled from: NativeLayoutInflater.java */
    interface a {
        void a(View view, bh bhVar);
    }

    /* JADX INFO: compiled from: NativeLayoutInflater.java */
    interface b {
        void a(br brVar);
    }

    /* JADX INFO: compiled from: NativeLayoutInflater.java */
    interface c {
        void a(int i, bh bhVar);
    }

    public el(Context context, ez ezVar, k kVar, bl blVar, c cVar, a aVar, b bVar) {
        this.e = new WeakReference<>(context);
        this.g = kVar;
        this.f = blVar;
        this.i = cVar;
        this.j = aVar;
        this.k = bVar;
        this.h = ezVar;
        this.c = eu.a(context);
    }

    private Context c() {
        return this.e.get();
    }

    public final en a(en enVar, ViewGroup viewGroup, n nVar) {
        this.o = nVar;
        en enVarA = a(enVar, viewGroup);
        if (!this.n) {
            b(enVarA, this.f.d);
        }
        return enVarA;
    }

    public final en b(en enVar, final ViewGroup viewGroup, n nVar) {
        this.o = nVar;
        final en enVarA = a(enVar, viewGroup);
        m.post(new Runnable() { // from class: com.inmobi.media.el.1
            @Override // java.lang.Runnable
            public final void run() {
                if (el.this.n) {
                    return;
                }
                el elVar = el.this;
                elVar.b(enVarA, elVar.f.d);
            }
        });
        return enVarA;
    }

    private en a(en enVar, ViewGroup viewGroup) {
        en enVar2 = enVar == null ? (en) this.c.a(c(), this.f.d, this.h) : enVar;
        if (enVar2 != null && enVar != null) {
            a(enVar2);
            this.c.a((ViewGroup) enVar2);
            eu.a(enVar2, this.f.d.c);
        }
        eu.b(this.f.d.c.a.x);
        enVar2.setLayoutParams(eu.a(this.f.d, viewGroup));
        return enVar2;
    }

    private static void a(en enVar) {
        ViewParent parent = enVar.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(enVar);
        }
    }

    public final ViewGroup a(ViewGroup viewGroup, bj bjVar) {
        ViewGroup viewGroup2 = (ViewGroup) this.c.a(c(), bjVar, this.h);
        if (viewGroup2 != null) {
            viewGroup2.setLayoutParams(eu.a(bjVar, viewGroup));
        }
        return viewGroup2;
    }

    @Override // com.inmobi.media.eo.a
    public final int a(int i) {
        this.a = i;
        this.i.a(i, this.f.a(i));
        return d();
    }

    private void a(final br brVar, bs bsVar) {
        bsVar.setTimerEventsListener(new bs.b() { // from class: com.inmobi.media.el.2
            @Override // com.inmobi.media.bs.b
            public final void a() {
                if (el.this.k != null) {
                    el.this.k.a(brVar);
                }
            }
        });
    }

    private void a(View view, final bh bhVar) {
        boolean z;
        final List<ee.a> listA = this.b.a(view, bhVar);
        if (listA == null) {
            Iterator<bt> it = bhVar.u.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                } else if (Tracker.Events.CREATIVE_VIEW.equals(it.next().d)) {
                    z = true;
                    break;
                }
            }
            if (!z) {
                return;
            }
        }
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.inmobi.media.el.3
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view2) {
                el.this.b.a(listA);
                k unused = el.this.g;
                bh bhVarA = k.a(el.this.g.k(), bhVar);
                bh bhVar2 = bhVar;
                k kVar = el.this.g;
                if (bhVarA == null) {
                    bhVarA = bhVar;
                }
                bhVar2.a(Tracker.Events.CREATIVE_VIEW, kVar.a(bhVarA));
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view2) {
                view2.removeOnAttachStateChangeListener(this);
                ee eeVar = el.this.b;
                List list = listA;
                if (list == null) {
                    return;
                }
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    ((ee.a) it2.next()).a.cancel();
                }
                eeVar.a.removeAll(list);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:45:0x0121  */
    /* JADX WARN: Code duplicated, block: B:48:0x013b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0151  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0007 A[SYNTHETIC] */
    public final ViewGroup b(ViewGroup viewGroup, bj bjVar) {
        View view;
        final WeakReference weakReference;
        a(bjVar, viewGroup);
        for (bh bhVar : bjVar) {
            if ("CONTAINER".equals(bhVar.b)) {
                if (bhVar.d.equalsIgnoreCase("card_scrollable")) {
                    eo eoVar = (eo) this.c.a(c(), bhVar, this.h);
                    if (eoVar != null) {
                        ep epVarA = eq.a(eoVar.getType(), this.f, this);
                        this.l = epVarA;
                        if (epVarA != null) {
                            eoVar.a((bj) bhVar, epVarA, this.a, d(), this);
                            eoVar.setLayoutParams(eu.a(bhVar, viewGroup));
                            a(eoVar, bhVar);
                            viewGroup.addView(eoVar);
                        }
                    }
                } else {
                    ViewGroup viewGroup2 = (ViewGroup) this.c.a(c(), bhVar, this.h);
                    if (viewGroup2 != null) {
                        ViewGroup viewGroupB = b(viewGroup2, (bj) bhVar);
                        viewGroupB.setLayoutParams(eu.a(bhVar, viewGroup));
                        a(viewGroupB, bhVar);
                        viewGroup.addView(viewGroupB);
                    }
                }
            } else {
                View viewA = null;
                if ("WEBVIEW".equals(bhVar.b)) {
                    bv bvVar = (bv) bhVar;
                    if (bvVar.A && (view = this.o) != null) {
                        if (view.getParent() != null) {
                            ((ViewGroup) view.getParent()).removeView(view);
                        }
                        this.o = null;
                        viewA = view;
                    } else if ("UNKNOWN".equals(bvVar.z)) {
                    }
                    if (viewA == null) {
                        viewA = this.c.a(c(), bhVar, this.h);
                    }
                    if (viewA != null) {
                        weakReference = new WeakReference(viewA);
                        if (bhVar.o != -1) {
                            viewA.setVisibility(4);
                            m.postDelayed(new Runnable() { // from class: com.inmobi.media.el.4
                                @Override // java.lang.Runnable
                                public final void run() {
                                    View view2 = (View) weakReference.get();
                                    if (view2 != null) {
                                        view2.setVisibility(0);
                                    }
                                }
                            }, bhVar.o * 1000);
                        } else if (bhVar.p != -1) {
                            m.postDelayed(new Runnable() { // from class: com.inmobi.media.el.5
                                @Override // java.lang.Runnable
                                public final void run() {
                                    View view2 = (View) weakReference.get();
                                    if (view2 != null) {
                                        view2.setVisibility(4);
                                    }
                                }
                            }, bhVar.p * 1000);
                        }
                        viewA.setLayoutParams(eu.a(bhVar, viewGroup));
                        a(viewA, bhVar);
                        viewGroup.addView(viewA);
                        if ("VIDEO".equals(bhVar.b)) {
                            a((bu) bhVar, ((et) viewA).getVideoView());
                        }
                        a(bhVar, viewA);
                        if ("TIMER".equals(bhVar.b)) {
                            viewA.setTag("timerView");
                            a((br) bhVar, (bs) viewA);
                        }
                        if ("VIDEO".equals(bhVar.b)) {
                            ((et) viewA).a();
                        }
                        if (!"WEBVIEW".equals(bhVar.b) && (viewA instanceof n)) {
                            n nVar = (n) viewA;
                            bv bvVar2 = (bv) bhVar;
                            nVar.setScrollable(bvVar2.B);
                            nVar.setReferenceContainer(this.g.l);
                            nVar.setRenderViewEventListener(this.g.x());
                            nVar.setPlacementId(this.g.d);
                            nVar.setAllowAutoRedirection(this.g.f);
                            nVar.setCreativeId(this.g.e);
                            nVar.setImpressionId(this.g.c);
                            if (!bvVar2.A) {
                                this.g.a(nVar);
                            }
                        }
                    }
                } else if (!"IMAGE".equals(bhVar.b) || bhVar.e != null) {
                    if (viewA == null) {
                        viewA = this.c.a(c(), bhVar, this.h);
                    }
                    if (viewA != null) {
                        weakReference = new WeakReference(viewA);
                        if (bhVar.o != -1) {
                            viewA.setVisibility(4);
                            m.postDelayed(new Runnable() { // from class: com.inmobi.media.el.4
                                @Override // java.lang.Runnable
                                public final void run() {
                                    View view2 = (View) weakReference.get();
                                    if (view2 != null) {
                                        view2.setVisibility(0);
                                    }
                                }
                            }, bhVar.o * 1000);
                        } else if (bhVar.p != -1) {
                            m.postDelayed(new Runnable() { // from class: com.inmobi.media.el.5
                                @Override // java.lang.Runnable
                                public final void run() {
                                    View view2 = (View) weakReference.get();
                                    if (view2 != null) {
                                        view2.setVisibility(4);
                                    }
                                }
                            }, bhVar.p * 1000);
                        }
                        viewA.setLayoutParams(eu.a(bhVar, viewGroup));
                        a(viewA, bhVar);
                        viewGroup.addView(viewA);
                        if ("VIDEO".equals(bhVar.b)) {
                            a((bu) bhVar, ((et) viewA).getVideoView());
                        }
                        a(bhVar, viewA);
                        if ("TIMER".equals(bhVar.b)) {
                            viewA.setTag("timerView");
                            a((br) bhVar, (bs) viewA);
                        }
                        if ("VIDEO".equals(bhVar.b)) {
                            ((et) viewA).a();
                        }
                        if (!"WEBVIEW".equals(bhVar.b)) {
                        }
                    }
                }
            }
        }
        return viewGroup;
    }

    private int d() {
        if (this.a == 0) {
            return GravityCompat.START;
        }
        if (this.f.c() - 1 == this.a) {
            return GravityCompat.END;
        }
        return 1;
    }

    public final void a() {
        this.n = true;
        this.e.clear();
        this.k = null;
        ep epVar = this.l;
        if (epVar != null) {
            epVar.destroy();
            this.l = null;
        }
    }

    private void a(final bh bhVar, View view) {
        if (bhVar.h) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.inmobi.media.el.6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    el.this.j.a(view2, bhVar);
                }
            });
        }
    }

    private void a(final bu buVar, es esVar) {
        bj bjVar = (bj) buVar.t;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (bjVar != null && 0 != bjVar.z) {
            jCurrentTimeMillis = bjVar.z;
        }
        if (bjVar != null) {
            bjVar.z = jCurrentTimeMillis;
        }
        esVar.setClickable(false);
        esVar.setId(Integer.MAX_VALUE);
        esVar.a(buVar);
        if (buVar.y != null) {
            buVar.a((bu) buVar.y);
        }
        esVar.setQuartileCompletedListener(new es.c() { // from class: com.inmobi.media.el.7
            @Override // com.inmobi.media.es.c
            public final void a(byte b2) {
                if (el.this.g.j || !(el.this.g instanceof l)) {
                    return;
                }
                ((l) el.this.g).a(buVar, b2);
                if (3 == b2) {
                    try {
                        l lVar = (l) el.this.g;
                        bu buVar2 = buVar;
                        if (!((Boolean) buVar2.v.get("didSignalVideoCompleted")).booleanValue()) {
                            lVar.r();
                            k.c cVarH = lVar.h();
                            if (cVarH != null) {
                                cVarH.h();
                            }
                        }
                        if (1 == lVar.getPlacementType()) {
                            lVar.c((bh) buVar2);
                        }
                    } catch (Exception unused) {
                        String unused2 = el.d;
                    }
                }
            }
        });
        esVar.setPlaybackEventListener(new es.b() { // from class: com.inmobi.media.el.8
            @Override // com.inmobi.media.es.b
            public final void a(byte b2) {
                if (el.this.g.j || !(el.this.g instanceof l)) {
                    return;
                }
                try {
                    if (b2 == 0) {
                        ((l) el.this.g).z();
                        return;
                    }
                    if (b2 == 1) {
                        ((l) el.this.g).b(buVar);
                        return;
                    }
                    if (b2 == 2) {
                        ((l) el.this.g).c(buVar);
                    } else if (b2 == 3) {
                        ((l) el.this.g).d(buVar);
                    } else {
                        if (b2 != 5) {
                            return;
                        }
                        ((l) el.this.g).g(buVar);
                    }
                } catch (Exception e) {
                    String unused = el.d;
                    fq.a().a(new gq(e));
                }
            }
        });
        esVar.setMediaErrorListener(new es.a() { // from class: com.inmobi.media.el.9
            @Override // com.inmobi.media.es.a
            public final void a() {
                if (el.this.g.j || !(el.this.g instanceof l)) {
                    return;
                }
                try {
                    ((l) el.this.g).a(buVar);
                } catch (Exception unused) {
                    String unused2 = el.d;
                }
            }
        });
        if (this.g.j) {
            return;
        }
        k kVar = this.g;
        if (kVar instanceof l) {
            try {
                ((l) kVar).a(esVar);
            } catch (Exception unused) {
            }
        }
    }
}
