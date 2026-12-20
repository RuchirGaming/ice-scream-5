package com.bytedance.sdk.openadsdk.core.b;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.core.e.g;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.y;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.tapjoy.TJAdUnitConstants;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: ClickListener.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class b extends c {
    private String a;
    protected Context b;
    protected final i c;
    protected final String d;
    protected final int e;
    protected WeakReference<View> f;
    protected WeakReference<View> g;
    protected com.bytedance.sdk.openadsdk.core.e.d h;
    protected a i;
    protected TTNativeAd j;
    protected com.bytedance.sdk.openadsdk.core.video.nativevideo.c k;
    protected boolean l = false;
    protected com.a.a.a.a.a.c m;
    protected Map<String, Object> n;
    protected TTNativeExpressAd o;
    protected com.bytedance.sdk.openadsdk.core.nativeexpress.a p;

    /* JADX INFO: compiled from: ClickListener.java */
    public interface a {
        void a(View view, int i);
    }

    public void a(com.a.a.a.a.a.c cVar) {
        this.m = cVar;
    }

    public void a(com.bytedance.sdk.openadsdk.core.nativeexpress.a aVar) {
        this.p = aVar;
    }

    public void a(TTNativeAd tTNativeAd) {
        this.j = tTNativeAd;
    }

    public void a(TTNativeExpressAd tTNativeExpressAd) {
        this.o = tTNativeExpressAd;
    }

    public void d(boolean z) {
        this.l = z;
    }

    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar) {
        this.k = cVar;
    }

    public b(Context context, i iVar, String str, int i) {
        this.b = context;
        this.c = iVar;
        this.d = str;
        this.e = i;
    }

    public void a(a aVar) {
        this.i = aVar;
    }

    public void a(View view) {
        this.f = new WeakReference<>(view);
    }

    public void b(View view) {
        this.g = new WeakReference<>(view);
    }

    public void a(Map<String, Object> map) {
        this.n = map;
    }

    @Override // com.bytedance.sdk.openadsdk.core.b.c
    public void a(View view, int i, int i2, int i3, int i4) {
        i iVar;
        if (a(1)) {
            return;
        }
        if (this.b == null) {
            this.b = n.a();
        }
        if (this.b == null) {
            return;
        }
        long j = this.u;
        long j2 = this.v;
        WeakReference<View> weakReference = this.f;
        View view2 = weakReference == null ? null : weakReference.get();
        WeakReference<View> weakReference2 = this.g;
        this.h = a(i, i2, i3, i4, j, j2, view2, weakReference2 == null ? null : weakReference2.get(), d());
        a aVar = this.i;
        if (aVar != null) {
            aVar.a(view, -1);
        }
        boolean zW = this.c.w();
        String strA = zW ? this.d : ag.a(this.e);
        y.a(true);
        boolean zA = y.a(this.b, this.c, this.e, this.j, this.o, strA, this.m, zW);
        if (zA || (iVar = this.c) == null || iVar.R() == null || this.c.R().c() != 2) {
            if (!zA && TextUtils.isEmpty(this.c.G()) && com.bytedance.sdk.openadsdk.d.b.a(this.d)) {
                com.a.a.a.a.a.d.a(this.b, this.c, this.d).d();
            }
            com.bytedance.sdk.openadsdk.d.e.a(this.b, TJAdUnitConstants.String.CLICK, this.c, this.h, this.d, zA, this.n);
        }
    }

    protected com.bytedance.sdk.openadsdk.core.e.d a(int i, int i2, int i3, int i4, long j, long j2, View view, View view2, String str) {
        return new com.bytedance.sdk.openadsdk.core.e.d.a().d(i).c(i2).b(i3).a(i4).b(j).a(j2).b(ah.a(view)).a(ah.a(view2)).c(ah.c(view)).d(ah.c(view2)).e(this.w).f(this.x).g(this.y).a(str).a();
    }

    protected boolean a(int i) {
        if (this.p == null) {
            return false;
        }
        int[] iArrA = new int[2];
        int[] iArrC = new int[2];
        WeakReference<View> weakReference = this.g;
        if (weakReference != null) {
            iArrA = ah.a(weakReference.get());
            iArrC = ah.c(this.g.get());
        }
        this.p.a(i, new g.a().d(this.q).c(this.r).b(this.s).a(this.t).b(this.u).a(this.v).e(iArrA[0]).f(iArrA[1]).g(iArrC[0]).h(iArrC[1]).a());
        return true;
    }

    public String d() {
        return this.a;
    }

    public void a(String str) {
        this.a = str;
    }
}
