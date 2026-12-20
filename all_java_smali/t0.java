package com.adcolony.sdk;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.controller.BannerJSAdapter;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import com.vungle.warren.model.AdvertisementDBAdapter;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class t0 extends TextureView implements MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnSeekCompleteListener, TextureView.SurfaceTextureListener {
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;
    private String F;
    private String G;
    private FileInputStream H;
    private c0 I;
    private com.adcolony.sdk.c J;
    private Surface K;
    private SurfaceTexture L;
    private RectF M;
    private j N;
    private ProgressBar O;
    private MediaPlayer P;
    private JSONObject Q;
    private ExecutorService R;
    private c0 S;
    private float a;
    private float b;
    private float c;
    private float d;
    private float e;
    private float f;
    private int g;
    private boolean h;
    private Paint i;
    private Paint j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private double s;
    private double t;
    private long u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private boolean z;

    class a implements e0 {
        a() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (t0.this.a(c0Var)) {
                t0.this.i();
            }
        }
    }

    class b implements e0 {
        b() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (t0.this.a(c0Var)) {
                t0.this.c(c0Var);
            }
        }
    }

    class c implements e0 {
        c() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (t0.this.a(c0Var)) {
                t0.this.d(c0Var);
            }
        }
    }

    class d implements e0 {
        d() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (t0.this.a(c0Var)) {
                t0.this.h();
            }
        }
    }

    class e implements e0 {
        e() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (t0.this.a(c0Var)) {
                t0.this.b(c0Var);
            }
        }
    }

    class f implements e0 {
        f() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (t0.this.a(c0Var)) {
                t0.this.e(c0Var);
            }
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Thread.sleep(150L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (t0.this.S != null) {
                JSONObject jSONObjectB = x.b();
                x.b(jSONObjectB, "id", t0.this.o);
                x.a(jSONObjectB, "ad_session_id", t0.this.G);
                x.b(jSONObjectB, BannerJSAdapter.SUCCESS, true);
                t0.this.S.a(jSONObjectB).d();
                t0.this.S = null;
            }
        }
    }

    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            t0.this.u = 0L;
            while (!t0.this.v && !t0.this.y && com.adcolony.sdk.a.d()) {
                Context contextB = com.adcolony.sdk.a.b();
                if (t0.this.v || t0.this.A || contextB == null || !(contextB instanceof Activity)) {
                    return;
                }
                if (t0.this.P.isPlaying()) {
                    if (t0.this.u == 0 && com.adcolony.sdk.a.d) {
                        t0.this.u = System.currentTimeMillis();
                    }
                    t0.this.x = true;
                    t0 t0Var = t0.this;
                    double currentPosition = t0Var.P.getCurrentPosition();
                    Double.isNaN(currentPosition);
                    t0Var.s = currentPosition / 1000.0d;
                    t0 t0Var2 = t0.this;
                    double duration = t0Var2.P.getDuration();
                    Double.isNaN(duration);
                    t0Var2.t = duration / 1000.0d;
                    if (System.currentTimeMillis() - t0.this.u > 1000 && !t0.this.D && com.adcolony.sdk.a.d) {
                        if (t0.this.s == 0.0d) {
                            new z.a().a("getCurrentPosition() not working, firing ").a("AdSession.on_error").a(z.j);
                            t0.this.g();
                        } else {
                            t0.this.D = true;
                        }
                    }
                    if (t0.this.C) {
                        t0.this.e();
                    }
                }
                if (t0.this.x && !t0.this.v && !t0.this.y) {
                    x.b(t0.this.Q, "id", t0.this.o);
                    x.b(t0.this.Q, "container_id", t0.this.J.c());
                    x.a(t0.this.Q, "ad_session_id", t0.this.G);
                    x.a(t0.this.Q, "elapsed", t0.this.s);
                    x.a(t0.this.Q, IronSourceConstants.EVENTS_DURATION, t0.this.t);
                    new c0("VideoView.on_progress", t0.this.J.k(), t0.this.Q).d();
                }
                if (t0.this.w || ((Activity) contextB).isFinishing()) {
                    t0.this.w = false;
                    t0.this.j();
                    return;
                } else {
                    try {
                        Thread.sleep(50L);
                    } catch (InterruptedException unused) {
                        t0.this.g();
                        new z.a().a("InterruptedException in ADCVideoView's update thread.").a(z.i);
                    }
                }
            }
            if (t0.this.w) {
                t0.this.j();
            }
        }
    }

    class i implements Runnable {
        final /* synthetic */ Context a;

        i(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            t0.this.N = t0.this.new j(this.a);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (t0.this.c * 4.0f), (int) (t0.this.c * 4.0f));
            layoutParams.setMargins(0, t0.this.J.b() - ((int) (t0.this.c * 4.0f)), 0, 0);
            layoutParams.gravity = 0;
            t0.this.J.addView(t0.this.N, layoutParams);
        }
    }

    private class j extends View {
        j(Context context) {
            super(context);
            setWillNotDraw(false);
            try {
                getClass().getMethod("setLayerType", Integer.TYPE, Paint.class).invoke(this, 1, null);
            } catch (Exception unused) {
            }
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            canvas.drawArc(t0.this.M, 270.0f, t0.this.d, false, t0.this.i);
            String str = "" + t0.this.g;
            float fCenterX = t0.this.M.centerX();
            double dCenterY = t0.this.M.centerY();
            double d = t0.this.j.getFontMetrics().bottom;
            Double.isNaN(d);
            Double.isNaN(dCenterY);
            canvas.drawText(str, fCenterX, (float) (dCenterY + (d * 1.35d)), t0.this.j);
            invalidate();
        }
    }

    private t0(Context context) {
        super(context);
        this.h = true;
        this.i = new Paint();
        this.j = new Paint(1);
        this.M = new RectF();
        this.Q = x.b();
        this.R = Executors.newSingleThreadExecutor();
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        this.v = true;
        this.s = this.t;
        x.b(this.Q, "id", this.o);
        x.b(this.Q, "container_id", this.J.c());
        x.a(this.Q, "ad_session_id", this.G);
        x.a(this.Q, "elapsed", this.s);
        x.a(this.Q, IronSourceConstants.EVENTS_DURATION, this.t);
        new c0("VideoView.on_progress", this.J.k(), this.Q).d();
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
        g();
        new z.a().a("MediaPlayer error: " + i2 + "," + i3).a(z.i);
        return true;
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        l();
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        this.z = true;
        if (this.E) {
            this.J.removeView(this.O);
        }
        if (this.B) {
            this.p = mediaPlayer.getVideoWidth();
            this.q = mediaPlayer.getVideoHeight();
            l();
            new z.a().a("MediaPlayer getVideoWidth = ").a(mediaPlayer.getVideoWidth()).a(z.f);
            new z.a().a("MediaPlayer getVideoHeight = ").a(mediaPlayer.getVideoHeight()).a(z.f);
        }
        JSONObject jSONObjectB = x.b();
        x.b(jSONObjectB, "id", this.o);
        x.b(jSONObjectB, "container_id", this.J.c());
        x.a(jSONObjectB, "ad_session_id", this.G);
        new c0("VideoView.on_ready", this.J.k(), jSONObjectB).d();
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(MediaPlayer mediaPlayer) {
        ExecutorService executorService = this.R;
        if (executorService == null || executorService.isShutdown()) {
            return;
        }
        try {
            this.R.submit(new g());
        } catch (RejectedExecutionException unused) {
            g();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
        if (surfaceTexture == null || this.A) {
            new z.a().a("Null texture provided by system's onSurfaceTextureAvailable or ").a("MediaPlayer has been destroyed.").a(z.j);
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        this.K = surface;
        try {
            this.P.setSurface(surface);
        } catch (IllegalStateException unused) {
            new z.a().a("IllegalStateException thrown when calling MediaPlayer.setSurface()").a(z.i);
            g();
        }
        this.L = surfaceTexture;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.L = surfaceTexture;
        if (!this.A) {
            return false;
        }
        surfaceTexture.release();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
        this.L = surfaceTexture;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.L = surfaceTexture;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        com.adcolony.sdk.i iVarC = com.adcolony.sdk.a.c();
        com.adcolony.sdk.d dVarB = iVarC.b();
        int action = motionEvent.getAction() & 255;
        if (action != 0 && action != 1 && action != 3 && action != 2 && action != 5 && action != 6) {
            return false;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        JSONObject jSONObjectB = x.b();
        x.b(jSONObjectB, "view_id", this.o);
        x.a(jSONObjectB, "ad_session_id", this.G);
        x.b(jSONObjectB, "container_x", this.k + x);
        x.b(jSONObjectB, "container_y", this.l + y);
        x.b(jSONObjectB, "view_x", x);
        x.b(jSONObjectB, "view_y", y);
        x.b(jSONObjectB, "id", this.J.c());
        if (action == 0) {
            new c0("AdContainer.on_touch_began", this.J.k(), jSONObjectB).d();
        } else if (action == 1) {
            if (!this.J.p()) {
                iVarC.a(dVarB.b().get(this.G));
            }
            new c0("AdContainer.on_touch_ended", this.J.k(), jSONObjectB).d();
        } else if (action == 2) {
            new c0("AdContainer.on_touch_moved", this.J.k(), jSONObjectB).d();
        } else if (action == 3) {
            new c0("AdContainer.on_touch_cancelled", this.J.k(), jSONObjectB).d();
        } else if (action == 5) {
            int action2 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
            x.b(jSONObjectB, "container_x", ((int) motionEvent.getX(action2)) + this.k);
            x.b(jSONObjectB, "container_y", ((int) motionEvent.getY(action2)) + this.l);
            x.b(jSONObjectB, "view_x", (int) motionEvent.getX(action2));
            x.b(jSONObjectB, "view_y", (int) motionEvent.getY(action2));
            new c0("AdContainer.on_touch_began", this.J.k(), jSONObjectB).d();
        } else if (action == 6) {
            int action3 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
            x.b(jSONObjectB, "container_x", ((int) motionEvent.getX(action3)) + this.k);
            x.b(jSONObjectB, "container_y", ((int) motionEvent.getY(action3)) + this.l);
            x.b(jSONObjectB, "view_x", (int) motionEvent.getX(action3));
            x.b(jSONObjectB, "view_y", (int) motionEvent.getY(action3));
            if (!this.J.p()) {
                iVarC.a(dVarB.b().get(this.G));
            }
            new c0("AdContainer.on_touch_ended", this.J.k(), jSONObjectB).d();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        JSONObject jSONObjectB = x.b();
        x.a(jSONObjectB, "id", this.G);
        new c0("AdSession.on_error", this.J.k(), jSONObjectB).d();
        this.v = true;
    }

    private void l() {
        double d2 = this.m;
        double d3 = this.p;
        Double.isNaN(d2);
        Double.isNaN(d3);
        double d4 = d2 / d3;
        double d5 = this.n;
        double d6 = this.q;
        Double.isNaN(d5);
        Double.isNaN(d6);
        double dMin = Math.min(d4, d5 / d6);
        double d7 = this.p;
        Double.isNaN(d7);
        int i2 = (int) (d7 * dMin);
        double d8 = this.q;
        Double.isNaN(d8);
        int i3 = (int) (d8 * dMin);
        new z.a().a("setMeasuredDimension to ").a(i2).a(" by ").a(i3).a(z.f);
        setMeasuredDimension(i2, i3);
        if (this.B) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
            layoutParams.width = i2;
            layoutParams.height = i3;
            layoutParams.gravity = 17;
            layoutParams.setMargins(0, 0, 0, 0);
            setLayoutParams(layoutParams);
        }
    }

    private void m() {
        try {
            this.R.submit(new h());
        } catch (RejectedExecutionException unused) {
            g();
        }
    }

    boolean h() {
        if (!this.z) {
            new z.a().a("ADCVideoView pause() called while MediaPlayer is not prepared.").a(z.h);
            return false;
        }
        if (!this.x) {
            return false;
        }
        this.r = this.P.getCurrentPosition();
        this.t = this.P.getDuration();
        this.P.pause();
        this.y = true;
        return true;
    }

    boolean i() {
        if (!this.z) {
            return false;
        }
        if (!this.y && com.adcolony.sdk.a.d) {
            this.P.start();
            m();
        } else if (!this.v && com.adcolony.sdk.a.d) {
            this.P.start();
            this.y = false;
            if (!this.R.isShutdown()) {
                m();
            }
            j jVar = this.N;
            if (jVar != null) {
                jVar.invalidate();
            }
        }
        setWillNotDraw(false);
        return true;
    }

    void j() {
        new z.a().a("MediaPlayer stopped and released.").a(z.f);
        try {
            if (!this.v && this.z && this.P.isPlaying()) {
                this.P.stop();
            }
        } catch (IllegalStateException unused) {
            new z.a().a("Caught IllegalStateException when calling stop on MediaPlayer").a(z.h);
        }
        ProgressBar progressBar = this.O;
        if (progressBar != null) {
            this.J.removeView(progressBar);
        }
        this.v = true;
        this.z = false;
        this.P.release();
    }

    void k() {
        this.w = true;
    }

    void d() {
        Context contextB;
        JSONObject jSONObjectB = this.I.b();
        this.G = x.i(jSONObjectB, "ad_session_id");
        this.k = x.e(jSONObjectB, "x");
        this.l = x.e(jSONObjectB, "y");
        this.m = x.e(jSONObjectB, "width");
        this.n = x.e(jSONObjectB, "height");
        this.C = x.c(jSONObjectB, "enable_timer");
        this.E = x.c(jSONObjectB, "enable_progress");
        this.F = x.i(jSONObjectB, "filepath");
        this.p = x.e(jSONObjectB, AdvertisementDBAdapter.AdvertisementColumns.COLUMN_VIDEO_WIDTH);
        this.q = x.e(jSONObjectB, AdvertisementDBAdapter.AdvertisementColumns.COLUMN_VIDEO_HEIGHT);
        this.f = com.adcolony.sdk.a.c().j().n();
        new z.a().a("Original video dimensions = ").a(this.p).a("x").a(this.q).a(z.d);
        setVisibility(4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.m, this.n);
        layoutParams.setMargins(this.k, this.l, 0, 0);
        layoutParams.gravity = 0;
        this.J.addView(this, layoutParams);
        if (this.E && (contextB = com.adcolony.sdk.a.b()) != null) {
            ProgressBar progressBar = new ProgressBar(contextB);
            this.O = progressBar;
            com.adcolony.sdk.c cVar = this.J;
            int i2 = (int) (this.f * 100.0f);
            cVar.addView(progressBar, new FrameLayout.LayoutParams(i2, i2, 17));
        }
        this.P = new MediaPlayer();
        this.z = false;
        try {
            if (!this.F.startsWith("http")) {
                FileInputStream fileInputStream = new FileInputStream(this.F);
                this.H = fileInputStream;
                this.P.setDataSource(fileInputStream.getFD());
            } else {
                this.B = true;
                this.P.setDataSource(this.F);
            }
            this.P.setOnErrorListener(this);
            this.P.setOnPreparedListener(this);
            this.P.setOnCompletionListener(this);
            this.P.prepareAsync();
        } catch (IOException e2) {
            new z.a().a("Failed to create/prepare MediaPlayer: ").a(e2.toString()).a(z.i);
            g();
        }
        this.J.i().add(com.adcolony.sdk.a.a("VideoView.play", (e0) new a(), true));
        this.J.i().add(com.adcolony.sdk.a.a("VideoView.set_bounds", (e0) new b(), true));
        this.J.i().add(com.adcolony.sdk.a.a("VideoView.set_visible", (e0) new c(), true));
        this.J.i().add(com.adcolony.sdk.a.a("VideoView.pause", (e0) new d(), true));
        this.J.i().add(com.adcolony.sdk.a.a("VideoView.seek_to_time", (e0) new e(), true));
        this.J.i().add(com.adcolony.sdk.a.a("VideoView.set_volume", (e0) new f(), true));
        this.J.j().add("VideoView.play");
        this.J.j().add("VideoView.set_bounds");
        this.J.j().add("VideoView.set_visible");
        this.J.j().add("VideoView.pause");
        this.J.j().add("VideoView.seek_to_time");
        this.J.j().add("VideoView.set_volume");
    }

    void e() {
        if (this.h) {
            this.e = (float) (360.0d / this.t);
            this.j.setColor(-3355444);
            this.j.setShadowLayer((int) (this.f * 2.0f), 0.0f, 0.0f, ViewCompat.MEASURED_STATE_MASK);
            this.j.setTextAlign(Paint.Align.CENTER);
            this.j.setLinearText(true);
            this.j.setTextSize(this.f * 12.0f);
            this.i.setStyle(Paint.Style.STROKE);
            float f2 = this.f * 2.0f;
            if (f2 > 6.0f) {
                f2 = 6.0f;
            }
            if (f2 < 4.0f) {
                f2 = 4.0f;
            }
            this.i.setStrokeWidth(f2);
            this.i.setShadowLayer((int) (this.f * 3.0f), 0.0f, 0.0f, ViewCompat.MEASURED_STATE_MASK);
            this.i.setColor(-3355444);
            Rect rect = new Rect();
            this.j.getTextBounds("0123456789", 0, 9, rect);
            this.c = rect.height();
            Context contextB = com.adcolony.sdk.a.b();
            if (contextB != null) {
                s0.a(new i(contextB));
            }
            this.h = false;
        }
        this.g = (int) (this.t - this.s);
        float f3 = this.c;
        float f4 = (int) f3;
        this.a = f4;
        float f5 = (int) (3.0f * f3);
        this.b = f5;
        float f6 = f3 / 2.0f;
        float f7 = f3 * 2.0f;
        this.M.set(f4 - f6, f5 - f7, f4 + f7, f5 + f6);
        double d2 = this.e;
        double d3 = this.t - this.s;
        Double.isNaN(d2);
        this.d = (float) (d2 * d3);
    }

    boolean f() {
        return this.v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        this.k = x.e(jSONObjectB, "x");
        this.l = x.e(jSONObjectB, "y");
        this.m = x.e(jSONObjectB, "width");
        this.n = x.e(jSONObjectB, "height");
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.setMargins(this.k, this.l, 0, 0);
        layoutParams.width = this.m;
        layoutParams.height = this.n;
        setLayoutParams(layoutParams);
        if (!this.C || this.N == null) {
            return;
        }
        int i2 = (int) (this.c * 4.0f);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i2, i2);
        layoutParams2.setMargins(0, this.J.b() - ((int) (this.c * 4.0f)), 0, 0);
        layoutParams2.gravity = 0;
        this.N.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(c0 c0Var) {
        if (!this.z) {
            return false;
        }
        if (this.v) {
            this.v = false;
        }
        this.S = c0Var;
        int iE = x.e(c0Var.b(), "time");
        int duration = this.P.getDuration() / 1000;
        this.P.setOnSeekCompleteListener(this);
        this.P.seekTo(iE * 1000);
        if (duration == iE) {
            this.v = true;
        }
        return true;
    }

    void a() {
        if (this.L != null) {
            this.A = true;
        }
        this.R.shutdown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        return x.e(jSONObjectB, "id") == this.o && x.e(jSONObjectB, "container_id") == this.J.c() && x.i(jSONObjectB, "ad_session_id").equals(this.J.a());
    }

    boolean c() {
        return this.P != null;
    }

    MediaPlayer b() {
        return this.P;
    }

    t0(Context context, c0 c0Var, int i2, com.adcolony.sdk.c cVar) {
        super(context);
        this.h = true;
        this.i = new Paint();
        this.j = new Paint(1);
        this.M = new RectF();
        this.Q = x.b();
        this.R = Executors.newSingleThreadExecutor();
        this.J = cVar;
        this.I = c0Var;
        this.o = i2;
        setSurfaceTextureListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e(c0 c0Var) {
        if (!this.z) {
            return false;
        }
        float fD = (float) x.d(c0Var.b(), TapjoyConstants.TJC_VOLUME);
        AdColonyInterstitial adColonyInterstitialF = com.adcolony.sdk.a.c().f();
        if (adColonyInterstitialF != null) {
            adColonyInterstitialF.b(((double) fD) <= 0.0d);
        }
        this.P.setVolume(fD, fD);
        JSONObject jSONObjectB = x.b();
        x.b(jSONObjectB, BannerJSAdapter.SUCCESS, true);
        c0Var.a(jSONObjectB).d();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(c0 c0Var) {
        j jVar;
        j jVar2;
        if (x.c(c0Var.b(), TJAdUnitConstants.String.VISIBLE)) {
            setVisibility(0);
            if (!this.C || (jVar2 = this.N) == null) {
                return;
            }
            jVar2.setVisibility(0);
            return;
        }
        setVisibility(4);
        if (!this.C || (jVar = this.N) == null) {
            return;
        }
        jVar.setVisibility(4);
    }
}
