package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.controller.BannerJSAdapter;
import com.my.target.ads.Reward;
import com.yandex.mobile.ads.mediation.base.a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bk<T extends com.yandex.mobile.ads.mediation.base.a, L> {
    private final hg a;
    private final ei b;
    private final bm<T, L> c;
    private final bq d;
    private final bl<T> e;
    private final com.yandex.mobile.ads.mediation.base.b f = new com.yandex.mobile.ads.mediation.base.b();
    private final bp g;
    private bj<T> h;

    public bk(hg hgVar, ei eiVar, bm<T, L> bmVar, bq bqVar, bl<T> blVar, bp bpVar) {
        this.a = hgVar;
        this.b = eiVar;
        this.c = bmVar;
        this.g = bpVar;
        this.e = blVar;
        this.d = bqVar;
    }

    public final void a(Context context) {
        bj<T> bjVar = this.h;
        if (bjVar != null) {
            try {
                this.c.a((T) bjVar.a());
            } catch (Throwable th) {
                a(context, th, this.h.b());
            }
        }
    }

    public final bj a() {
        return this.h;
    }

    public final void a(Context context, L l) {
        while (true) {
            bj<T> bjVarA = this.e.a(context);
            this.h = bjVarA;
            if (bjVarA != null) {
                this.b.a(eh.ADAPTER_LOADING);
                bv bvVarB = this.h.b();
                this.d.a(context, bvVarB);
                try {
                    this.c.a(context, (T) this.h.a(), l, this.h.a(context), this.h.c());
                    return;
                } catch (Throwable th) {
                    a(context, th, bvVarB);
                    b();
                }
            } else {
                this.g.a();
                return;
            }
        }
    }

    public final void b(Context context) {
        a(context, (Map<String, Object>) new HashMap());
    }

    public final void a(Context context, Map<String, Object> map) {
        bj<T> bjVar = this.h;
        if (bjVar != null) {
            bv bvVarB = bjVar.b();
            List<String> listD = bvVarB.d();
            if (listD != null) {
                Iterator<String> it = listD.iterator();
                while (it.hasNext()) {
                    new en(context, this.a).a(it.next());
                }
            }
            HashMap map2 = new HashMap(map);
            map2.put("click_type", Reward.DEFAULT);
            this.d.a(context, bvVarB, map2);
        }
    }

    public final void b(Context context, Map<String, Object> map) {
        bj<T> bjVar = this.h;
        if (bjVar != null) {
            this.d.e(context, bjVar.b(), map);
        }
    }

    public final void c(Context context) {
        c(context, new HashMap());
    }

    public final void c(Context context, Map<String, Object> map) {
        bj<T> bjVar = this.h;
        if (bjVar != null) {
            bv bvVarB = bjVar.b();
            List<String> listC = bvVarB.c();
            if (listC != null) {
                Iterator<String> it = listC.iterator();
                while (it.hasNext()) {
                    new en(context, this.a).a(it.next());
                }
            }
            this.d.b(context, bvVarB, map);
        }
    }

    public final void a(Context context, u uVar, L l) {
        b();
        HashMap map = new HashMap();
        map.put("status", "error");
        map.put("error_code", Integer.valueOf(uVar.a()));
        map.put("error_description", uVar.b());
        e(context, map);
        b(context, l);
    }

    private void b(Context context, L l) {
        a(context);
        a(context, l);
    }

    public final void d(Context context) {
        if (this.h != null) {
            HashMap map = new HashMap();
            map.put("status", BannerJSAdapter.SUCCESS);
            this.d.c(context, this.h.b(), map);
        }
    }

    public final void e(Context context) {
        d(context, new HashMap());
    }

    public final void d(Context context, Map<String, Object> map) {
        bj<T> bjVar = this.h;
        if (bjVar != null) {
            List<String> listE = bjVar.b().e();
            en enVar = new en(context, this.a);
            if (listE != null) {
                Iterator<String> it = listE.iterator();
                while (it.hasNext()) {
                    enVar.a(it.next());
                }
            }
        }
        HashMap map2 = new HashMap();
        map2.putAll(map);
        map2.put("status", BannerJSAdapter.SUCCESS);
        e(context, map2);
    }

    private void e(Context context, Map<String, Object> map) {
        bj<T> bjVar = this.h;
        if (bjVar != null) {
            map.putAll(com.yandex.mobile.ads.mediation.base.b.a(bjVar.a()));
            this.d.d(context, this.h.b(), map);
        }
    }

    private void a(Context context, Throwable th, bv bvVar) {
        HashMap map = new HashMap();
        map.put("exception_in_adapter", th.toString());
        HashMap map2 = new HashMap();
        map2.put(IronSourceConstants.EVENTS_ERROR_REASON, map);
        this.d.f(context, bvVar, map2);
    }

    public final void a(Context context, aa<String> aaVar) {
        bj<T> bjVar = this.h;
        if (bjVar != null) {
            this.d.a(context, bjVar.b(), aaVar);
        }
    }

    private void b() {
        bj<T> bjVar = this.h;
        this.b.a(eh.ADAPTER_LOADING, new el(kc.c.ERROR, bjVar != null ? bjVar.b().a() : null));
    }

    public final void b(Context context, u uVar, L l) {
        if (this.h != null) {
            HashMap map = new HashMap();
            map.put("status", "error");
            map.put("error_code", Integer.valueOf(uVar.a()));
            this.d.c(context, this.h.b(), map);
        }
        b(context, l);
    }
}
