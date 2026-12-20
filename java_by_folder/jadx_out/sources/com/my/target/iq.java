package com.my.target;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.tapjoy.TJAdUnitConstants;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class iq {
    private b aK;
    private final ik j;
    private final boolean qj;
    private final float qk;
    private final long ql;
    private boolean qm;
    private boolean qn;
    private WeakReference<View> qp;
    private boolean qr;
    private final cz statHolder;
    private final a qi = new a();
    private long qo = 0;
    private boolean qq = false;

    class a implements Runnable {
        private a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            iq.this.fl();
        }
    }

    public static abstract class b {
        public void aa() {
        }

        public void g(boolean z) {
        }
    }

    private iq(bx bxVar, cz czVar, boolean z) {
        float fBF = bxVar.bF();
        this.qk = bxVar.bG() * 100.0f;
        this.ql = (long) (bxVar.bH() * 1000.0f);
        this.statHolder = czVar;
        this.qj = z;
        this.j = fBF == 1.0f ? ik.pR : ik.J((int) (fBF * 1000.0f));
    }

    private void S(boolean z) {
        if (this.qq != z) {
            this.qq = z;
            b bVar = this.aK;
            if (bVar != null) {
                bVar.g(z);
            }
        }
    }

    public static iq a(bx bxVar, cz czVar) {
        return new iq(bxVar, czVar, true);
    }

    public static iq a(bx bxVar, cz czVar, boolean z) {
        return new iq(bxVar, czVar, z);
    }

    public static double l(View view) {
        if (view == null || view.getVisibility() != 0 || view.getParent() == null || view.getAlpha() < 0.5f) {
            return 0.0d;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        if (height <= 0 || width <= 0) {
            return 0.0d;
        }
        Rect rect = new Rect();
        if (!view.getGlobalVisibleRect(rect)) {
            return 0.0d;
        }
        double dWidth = rect.width() * rect.height();
        double d = width * height;
        Double.isNaN(d);
        Double.isNaN(dWidth);
        return dWidth / (d / 100.0d);
    }

    private void t(Context context) {
        im.a(this.statHolder.K(TJAdUnitConstants.String.BEACON_SHOW_PATH), context);
        b bVar = this.aK;
        if (bVar != null) {
            bVar.aa();
        }
    }

    public void a(b bVar) {
        this.aK = bVar;
    }

    public void fk() {
        this.qq = false;
        this.qr = false;
        this.j.e(this.qi);
        this.qp = null;
    }

    void fl() {
        WeakReference<View> weakReference = this.qp;
        View view = weakReference != null ? weakReference.get() : null;
        if (view == null) {
            ae.a("ViewabilityTracker: tracking view disappeared");
            fk();
            return;
        }
        S(l(view) >= ((double) this.qk));
        if (this.qm) {
            return;
        }
        if (!this.qq) {
            this.qo = 0L;
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.qo == 0) {
            this.qo = jCurrentTimeMillis;
        }
        if (jCurrentTimeMillis - this.qo >= this.ql) {
            if (this.qj) {
                fk();
            }
            this.qm = true;
            t(view.getContext());
        }
    }

    public void m(View view) {
        if (this.qr) {
            return;
        }
        if (this.qm && this.qj) {
            return;
        }
        this.qr = true;
        this.qo = 0L;
        this.qp = new WeakReference<>(view);
        if (!this.qn) {
            im.a(this.statHolder.K("render"), view.getContext());
            this.qn = true;
        }
        fl();
        if (this.qm && this.qj) {
            return;
        }
        this.j.d(this.qi);
    }
}
