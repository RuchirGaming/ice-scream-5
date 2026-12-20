package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.yandex.mobile.ads.AdEventListener;
import com.yandex.mobile.ads.VideoController;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class a extends h {
    private final c j;
    private final VideoController k;
    private final ft l;
    private final agd m;
    private final abv n;
    private e o;
    private com.yandex.mobile.ads.mediation.banner.b p;
    private com.yandex.mobile.ads.mediation.banner.b q;
    private abb r;
    private final ViewTreeObserver.OnPreDrawListener s;

    @Override // com.yandex.mobile.ads.impl.h, com.yandex.mobile.ads.impl.aaw, com.yandex.mobile.ads.impl.ae, com.yandex.mobile.ads.impl.am.b
    public final /* bridge */ /* synthetic */ void a(Intent intent) {
        super.a(intent);
    }

    @Override // com.yandex.mobile.ads.impl.h, com.yandex.mobile.ads.impl.ae, com.yandex.mobile.ads.impl.gj
    public final /* bridge */ /* synthetic */ void a(u uVar) {
        super.a(uVar);
    }

    @Override // com.yandex.mobile.ads.impl.h, com.yandex.mobile.ads.impl.aaw
    public final /* bridge */ /* synthetic */ void b(int i) {
        super.b(i);
    }

    public a(Context context, e eVar, c cVar, ei eiVar) {
        super(context, new b(eVar), com.yandex.mobile.ads.b.BANNER, eiVar);
        this.s = new ViewTreeObserver.OnPreDrawListener() { // from class: com.yandex.mobile.ads.impl.a.3
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                a.this.I();
                a.this.a.postDelayed(new Runnable() { // from class: com.yandex.mobile.ads.impl.a.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.this.c(false);
                    }
                }, 50L);
                return true;
            }
        };
        this.j = cVar;
        eVar.setHorizontalScrollBarEnabled(false);
        eVar.setVerticalScrollBarEnabled(false);
        eVar.setVisibility(8);
        eVar.setBackgroundColor(0);
        this.o = eVar;
        ft ftVar = new ft();
        this.l = ftVar;
        this.k = new VideoController(ftVar);
        this.m = new agd();
        abv abvVar = new abv();
        this.n = abvVar;
        this.j.a(abvVar);
    }

    public final e a() {
        return this.o;
    }

    @Override // com.yandex.mobile.ads.impl.gj
    public final void a(WebView webView, Map<String, String> map) {
        if (webView != null) {
            final d dVar = (d) webView;
            if (this.o == null || !c(dVar.c())) {
                return;
            }
            this.o.setVisibility(0);
            this.a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    e eVarA = a.this.a();
                    if (eVarA == null || eVarA.indexOfChild(dVar) != -1) {
                        return;
                    }
                    RelativeLayout.LayoutParams layoutParamsA = aas.d.a(a.this.b, dVar.c());
                    a.a(a.this, eVarA, dVar);
                    eVarA.addView(dVar, layoutParamsA);
                    fo.a(dVar, a.this.s);
                }
            });
            a(map);
        }
    }

    private boolean c(ar arVar) {
        ar arVarB;
        if (arVar == null || (arVarB = this.e.b()) == null) {
            return false;
        }
        return a(arVar, arVarB);
    }

    @Override // com.yandex.mobile.ads.impl.aaw
    protected final boolean b() {
        e eVar = this.o;
        if (eVar != null) {
            return fo.b(eVar.findViewById(2));
        }
        return false;
    }

    @Override // com.yandex.mobile.ads.impl.aaw
    protected final boolean a(int i) {
        e eVar = this.o;
        if (eVar != null) {
            return fo.b(eVar.findViewById(2), i);
        }
        return false;
    }

    final boolean c() {
        aa<String> aaVarC = C();
        ar arVarE = aaVarC != null ? aaVarC.e() : null;
        return arVarE != null && c(arVarE);
    }

    @Override // com.yandex.mobile.ads.impl.h, com.yandex.mobile.ads.impl.aaw, com.yandex.mobile.ads.impl.ae
    public final void d() {
        super.d();
        this.j.a((AdEventListener) null);
        abb abbVar = this.r;
        if (abbVar != null) {
            abbVar.b();
        }
        this.r = null;
        if (this.o != null) {
            c(true);
            this.o.setVisibility(8);
            fo.a(this.o);
            this.o = null;
        }
    }

    @Override // com.yandex.mobile.ads.impl.aaw, com.yandex.mobile.ads.impl.ae
    public final void e() {
        a(this.b, this.q, this.p);
        super.e();
    }

    @Override // com.yandex.mobile.ads.impl.aau
    protected final boolean a(ar arVar) {
        return arVar.b(this.b) >= 0 && arVar.a(this.b) >= 0;
    }

    @Override // com.yandex.mobile.ads.impl.ae, com.yandex.mobile.ads.impl.gj
    public final void f() {
        super.f();
        if (this.q != this.p) {
            a(this.b, this.q);
            this.q = this.p;
        }
    }

    private static void a(Context context, com.yandex.mobile.ads.mediation.banner.b... bVarArr) {
        for (com.yandex.mobile.ads.mediation.banner.b bVar : new HashSet(Arrays.asList(bVarArr))) {
            if (bVar != null) {
                bVar.a(context);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.aaw, com.yandex.mobile.ads.impl.ae, com.yandex.mobile.ads.impl.aro.b
    public final void a(aa<String> aaVar) {
        super.a(aaVar);
        this.n.a(aaVar);
        com.yandex.mobile.ads.mediation.banner.b bVarA = agd.a(aaVar).a(this);
        this.p = bVarA;
        bVarA.a(this.b, aaVar);
    }

    @Override // com.yandex.mobile.ads.impl.az.a
    public final void g() {
        this.j.b();
    }

    @Override // com.yandex.mobile.ads.impl.az.a
    public final void h() {
        this.j.c();
    }

    public final VideoController i() {
        return this.k;
    }

    public final void a(AdEventListener adEventListener) {
        super.a((t) this.j);
        this.j.a(adEventListener);
    }

    public final AdEventListener j() {
        return this.j.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(boolean z) {
        int childCount;
        e eVar = this.o;
        if (eVar == null || eVar.getChildCount() <= 0 || (childCount = eVar.getChildCount() - (!z ? 1 : 0)) <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(childCount);
        for (int i = 0; i < childCount; i++) {
            View childAt = eVar.getChildAt(i);
            if (childAt instanceof af) {
                arrayList.add((af) childAt);
            }
        }
        eVar.removeViews(0, childCount);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((af) arrayList.get(i2)).g();
        }
        arrayList.clear();
    }

    @Override // com.yandex.mobile.ads.impl.aau
    protected final void a(String str, aa<String> aaVar, ar arVar) {
        d dVar = new d(this.b, aaVar, arVar);
        new abc();
        boolean zA = abc.a(str);
        abf.a();
        abb abbVarA = abf.a(zA).a(dVar, this, this.l, H());
        this.r = abbVarA;
        abbVarA.a(str);
    }

    static /* synthetic */ void a(a aVar, final e eVar, final d dVar) {
        ar arVarC = dVar.c();
        if (arVarC != null && arVarC.c() != ar.a.FIXED) {
            if (dVar.d != null) {
                eVar.setBackgroundColor(dVar.d.intValue());
                return;
            } else {
                aVar.a.postDelayed(new Runnable() { // from class: com.yandex.mobile.ads.impl.a.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        e eVar2 = eVar;
                        Bitmap bitmapC = fo.c(dVar);
                        Integer numValueOf = 0;
                        if (bitmapC != null) {
                            int width = bitmapC.getWidth();
                            int height = bitmapC.getHeight();
                            int i = width * height;
                            int[] iArr = new int[i];
                            bitmapC.getPixels(iArr, 0, width, 0, 0, width, height);
                            int i2 = 0;
                            for (int i3 = 0; i3 < height; i3++) {
                                for (int i4 = 0; i4 < width; i4++) {
                                    if (Color.alpha(iArr[(i3 * width) + i4]) != 255) {
                                        i2++;
                                    }
                                }
                            }
                            if (!(((float) i2) >= ((float) i) * 0.1f)) {
                                int[][][] iArr2 = (int[][][]) Array.newInstance((Class<?>) int.class, 16, 16, 16);
                                for (int i5 = 0; i5 < height; i5++) {
                                    for (int i6 = 0; i6 < width; i6++) {
                                        int i7 = iArr[(i5 * width) + i6];
                                        int iRed = Color.red(i7) / 16;
                                        int iGreen = Color.green(i7) / 16;
                                        int iBlue = Color.blue(i7) / 16;
                                        iArr2[iRed][iGreen][iBlue] = iArr2[iRed][iGreen][iBlue] + 1;
                                    }
                                }
                                int iRgb = 0;
                                int i8 = 0;
                                for (int i9 = 0; i9 < 16; i9++) {
                                    for (int i10 = 0; i10 < 16; i10++) {
                                        for (int i11 = 0; i11 < 16; i11++) {
                                            int i12 = iArr2[i11][i10][i9];
                                            if (i12 > i8) {
                                                iRgb = Color.rgb(i11 * 16, i10 * 16, i9 * 16);
                                                i8 = i12;
                                            }
                                        }
                                    }
                                }
                                numValueOf = Integer.valueOf(iRgb);
                            }
                        }
                        eVar2.setBackgroundColor(numValueOf.intValue());
                        dVar.setVisibility(0);
                    }
                }, 200L);
                return;
            }
        }
        dVar.setVisibility(0);
    }
}
