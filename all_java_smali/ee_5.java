package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.GravityCompat;
import com.my.target.common.models.ImageData;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ee implements er, fr.a {
    private cc by;
    private final fr fA;
    private final fx fB;
    private final FrameLayout fC;
    private c fD;
    private b fE;
    private er.a fF;
    private long fG;
    private long fH;
    private long fI;
    private long fJ;
    private final Handler handler = new Handler(Looper.getMainLooper());

    static class a implements View.OnClickListener {
        private final ee fK;

        a(ee eeVar) {
            this.fK = eeVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            er.a aVarCY = this.fK.cY();
            if (aVarCY != null) {
                aVarCY.p();
            }
        }
    }

    static class b implements Runnable {
        private final ee fK;

        b(ee eeVar) {
            this.fK = eeVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            er.a aVarCY = this.fK.cY();
            if (aVarCY != null) {
                aVarCY.p(this.fK.fC.getContext());
            }
        }
    }

    static class c implements Runnable {
        private final fx fB;

        c(fx fxVar) {
            this.fB = fxVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            ae.a("banner became just closeable");
            this.fB.setVisibility(0);
        }
    }

    private ee(Context context) {
        this.fA = new fr(context);
        this.fB = new fx(context);
        this.fC = new FrameLayout(context);
        this.fB.setContentDescription("Close");
        io.a(this.fB, "close_button");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = GravityCompat.END;
        this.fB.setVisibility(8);
        this.fB.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 1;
        this.fA.setLayoutParams(layoutParams2);
        this.fC.addView(this.fA);
        if (this.fB.getParent() == null) {
            this.fC.addView(this.fB);
        }
        Bitmap bitmapZ = fh.z(io.ae(context).L(28));
        if (bitmapZ != null) {
            this.fB.a(bitmapZ, false);
        }
    }

    private void U(String str) {
        er.a aVar = this.fF;
        if (aVar != null) {
            aVar.onNoAd(str);
        }
    }

    private void a(long j) {
        c cVar = this.fD;
        if (cVar == null) {
            return;
        }
        this.handler.removeCallbacks(cVar);
        this.fG = System.currentTimeMillis();
        this.handler.postDelayed(this.fD, j);
    }

    private void b(long j) {
        b bVar = this.fE;
        if (bVar == null) {
            return;
        }
        this.handler.removeCallbacks(bVar);
        this.fI = System.currentTimeMillis();
        this.handler.postDelayed(this.fE, j);
    }

    public static ee x(Context context) {
        return new ee(context);
    }

    @Override // com.my.target.er
    public void a(cq cqVar, cc ccVar) {
        this.by = ccVar;
        this.fA.setBannerWebViewListener(this);
        String source = ccVar.getSource();
        if (source == null) {
            U("failed to load, null source");
            return;
        }
        this.fA.setData(source);
        ImageData closeIcon = ccVar.getCloseIcon();
        if (closeIcon != null) {
            this.fB.a(closeIcon.getBitmap(), false);
        }
        this.fB.setOnClickListener(new a(this));
        if (ccVar.getAllowCloseDelay() > 0.0f) {
            ae.a("banner will be allowed to close in " + ccVar.getAllowCloseDelay() + " seconds");
            this.fD = new c(this.fB);
            long allowCloseDelay = (long) (ccVar.getAllowCloseDelay() * 1000.0f);
            this.fH = allowCloseDelay;
            a(allowCloseDelay);
        } else {
            ae.a("banner is allowed to close");
            this.fB.setVisibility(0);
        }
        if (ccVar.getTimeToReward() > 0.0f) {
            this.fE = new b(this);
            long timeToReward = ((long) ccVar.getTimeToReward()) * 1000;
            this.fJ = timeToReward;
            b(timeToReward);
        }
        er.a aVar = this.fF;
        if (aVar != null) {
            aVar.a(ccVar, cZ());
        }
    }

    @Override // com.my.target.er
    public void a(er.a aVar) {
        this.fF = aVar;
    }

    er.a cY() {
        return this.fF;
    }

    @Override // com.my.target.ej
    public View cZ() {
        return this.fC;
    }

    @Override // com.my.target.fr.a
    public void d(String str) {
        er.a aVar = this.fF;
        if (aVar != null) {
            aVar.b(this.by, str, cZ().getContext());
        }
    }

    @Override // com.my.target.ej
    public void destroy() {
        this.fC.removeView(this.fA);
        this.fA.destroy();
    }

    @Override // com.my.target.fr.a
    public void onError(String str) {
        U(str);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003a  */
    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    @Override // com.my.target.ej
    public void pause() {
        if (this.fG > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.fG;
            if (jCurrentTimeMillis > 0) {
                long j = this.fH;
                if (jCurrentTimeMillis < j) {
                    this.fH = j - jCurrentTimeMillis;
                } else {
                    this.fH = 0L;
                }
            } else {
                this.fH = 0L;
            }
        }
        if (this.fI > 0) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - this.fI;
            if (jCurrentTimeMillis2 > 0) {
                long j2 = this.fJ;
                if (jCurrentTimeMillis2 < j2) {
                    this.fJ = j2 - jCurrentTimeMillis2;
                } else {
                    this.fJ = 0L;
                }
            } else {
                this.fJ = 0L;
            }
        }
        b bVar = this.fE;
        if (bVar != null) {
            this.handler.removeCallbacks(bVar);
        }
        c cVar = this.fD;
        if (cVar != null) {
            this.handler.removeCallbacks(cVar);
        }
    }

    @Override // com.my.target.ej
    public void resume() {
        long j = this.fH;
        if (j > 0) {
            a(j);
        }
        long j2 = this.fJ;
        if (j2 > 0) {
            b(j2);
        }
    }

    @Override // com.my.target.ej
    public void stop() {
    }
}
