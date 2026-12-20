package com.fyber.inneractive.sdk.i;

import android.graphics.Rect;
import android.widget.FrameLayout;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.j;
import com.fyber.inneractive.sdk.util.m;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class b {
    final com.fyber.inneractive.sdk.j.e b;
    private final FrameLayout i;
    private final a j;
    float c = 0.0f;
    int d = 1;
    float e = 0.0f;
    long f = 0;
    boolean g = false;
    boolean h = false;
    private final Runnable k = new Runnable() { // from class: com.fyber.inneractive.sdk.i.b.1
        @Override // java.lang.Runnable
        public final void run() {
            b.this.d();
        }
    };
    j<Rect> a = new j<>(4, new j.a<Rect>() { // from class: com.fyber.inneractive.sdk.i.b.2
        @Override // com.fyber.inneractive.sdk.util.j.a
        public final /* synthetic */ Rect a() {
            return new Rect();
        }
    });

    interface a {
        void a();
    }

    public b(com.fyber.inneractive.sdk.j.e eVar, FrameLayout frameLayout, a aVar) {
        this.b = eVar;
        this.i = frameLayout;
        this.j = aVar;
    }

    public final void a() {
        this.g = false;
        m.a().removeCallbacks(this.k);
    }

    public final void b() {
        if (this.g) {
            a();
        }
    }

    public final void c() {
        if (this.h || this.g || this.f == 0) {
            return;
        }
        this.f = 0L;
        this.g = true;
        d();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006f  */
    final void d() {
        boolean z;
        IAlog.b("IAVisibilityTracker: onCheckVisibility", new Object[0]);
        float f = this.d / 100.0f;
        Rect rectA = this.a.a();
        FrameLayout frameLayout = this.i;
        float fHeight = (frameLayout.getParent() != null && frameLayout.isShown() && frameLayout.hasWindowFocus() && frameLayout.getGlobalVisibleRect(rectA)) ? (rectA.height() * rectA.width()) / (frameLayout.getHeight() * frameLayout.getWidth()) : 0.0f;
        this.a.a(rectA);
        this.c = fHeight;
        if (fHeight >= f) {
            float f2 = this.e * 1000.0f;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.f;
            if (f2 >= jCurrentTimeMillis - j || j == 0) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        IAlog.b("BannerVisibilityTracker | visible = %s, minVis = %f", Boolean.valueOf(z), Float.valueOf(f));
        if (z && this.g) {
            if (this.j == null || this.h) {
                return;
            }
            this.h = true;
            IAlog.b("BannerVisibilityTracker | firing viewable", new Object[0]);
            this.j.a();
            return;
        }
        if (this.g) {
            float f3 = this.c;
            if (f3 < f) {
                this.f = 0L;
            } else if (f3 >= f && this.f == 0) {
                this.f = System.currentTimeMillis();
            }
            m.a().removeCallbacks(this.k);
            m.a().postDelayed(this.k, 50L);
        }
    }
}
