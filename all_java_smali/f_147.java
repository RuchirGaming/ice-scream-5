package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.y;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: compiled from: NativeVideoController.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class f implements c, d, ai.a {
    private WeakReference<c.InterfaceC0064c> E;
    private WeakReference<a> F;
    private int G;
    private int H;
    private long T;
    private int V;
    private h b;
    private final WeakReference<ViewGroup> c;
    private com.bytedance.sdk.openadsdk.core.video.d.d g;
    private c.a h;
    private long k;
    private List<Runnable> l;
    private boolean m;
    private final WeakReference<Context> n;
    private final boolean o;
    private final i r;
    private String u;
    private boolean v;
    private boolean w;
    private WeakReference<e> x;
    private final ai d = new ai(this);
    private long e = 0;
    private long f = 0;
    private long i = 0;
    private long j = 0;
    private boolean p = false;
    private boolean q = false;
    private boolean s = true;
    private boolean t = false;
    private long y = 0;
    private boolean z = false;
    private boolean A = false;
    private boolean B = false;
    private boolean C = false;
    private boolean D = true;
    private int I = 0;
    private boolean J = false;
    private boolean K = true;
    private final Runnable L = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.f.3
        @Override // java.lang.Runnable
        public void run() {
            if (f.this.g != null) {
                f.this.g.e();
            }
        }
    };
    private final Runnable M = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.f.4
        @Override // java.lang.Runnable
        public void run() {
            if (f.this.h != null) {
                f.this.h.a();
            }
        }
    };
    private final Runnable N = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.f.5
        @Override // java.lang.Runnable
        public void run() {
            if (f.this.g != null) {
                if (f.this.k <= 0) {
                    f.this.g.e();
                }
                f.this.g.f();
            }
            f.this.d.postDelayed(this, 200L);
        }
    };
    private int O = 0;
    private long P = 0;
    Runnable a = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.f.6
        @Override // java.lang.Runnable
        public void run() {
            if (f.this.b != null) {
                f.this.b.a(f.this.r, f.this.n, false);
                f.this.b.w();
                f.this.d(true);
                q.e("NativeVideoController", "Show result page after error.......showAdCard");
            }
        }
    };
    private long Q = 0;
    private long R = 0;
    private boolean S = false;
    private final BroadcastReceiver U = new BroadcastReceiver() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.f.7
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("android.intent.action.SCREEN_OFF".equals(action)) {
                f.this.i();
            } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                f.this.d(context);
            }
        }
    };
    private boolean W = false;

    /* JADX INFO: compiled from: NativeVideoController.java */
    public interface a {
        void a(int i);

        void f();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(b bVar, SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(Map<String, Object> map) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void f(b bVar, View view) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long q() {
        return 0L;
    }

    public void a(final NativeVideoTsView.b bVar) {
        h hVar;
        if (!this.s || (hVar = this.b) == null) {
            return;
        }
        hVar.a(new NativeVideoTsView.b() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.f.1
            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.b
            public void a(View view, int i) {
                NativeVideoTsView.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.a(view, i);
                }
            }
        });
    }

    public void a(TTDrawFeedAd.DrawVideoListener drawVideoListener) {
        h hVar = this.b;
        if (hVar != null) {
            hVar.a(drawVideoListener);
        }
    }

    public void a(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return;
        }
        this.G = i;
        this.H = i2;
        q.b("NativeVideoController", "width=" + i + "height=" + i2);
    }

    private boolean z() {
        q.b("NativeVideoController", "retryCount=" + this.I);
        int i = this.I;
        if (1 <= i) {
            h hVar = this.b;
            if (hVar != null) {
                hVar.w();
                this.b.a(this.r, this.n, false);
            }
            return false;
        }
        if (this.g == null) {
            return false;
        }
        this.I = i + 1;
        q.b("NativeVideoController", "isPlaying=" + this.g.g() + ",isPaused=" + this.g.i() + ",isPrepared=" + this.g.k() + ",isStarted=" + this.g.h());
        return (this.g.g() && this.g.i() && this.g.k() && this.g.h()) ? false : true;
    }

    private void b(Context context) {
        View viewInflate;
        EnumSet enumSetNoneOf = EnumSet.noneOf(b.a.class);
        enumSetNoneOf.add(b.a.hideCloseBtn);
        enumSetNoneOf.add(b.a.hideBackBtn);
        if (this.s) {
            viewInflate = c(context);
        } else {
            viewInflate = LayoutInflater.from(context.getApplicationContext()).inflate(y.f(context, "tt_video_detail_layout"), (ViewGroup) null, false);
        }
        View view = viewInflate;
        if (view == null) {
            return;
        }
        if (this.s) {
            this.b = new h(context, view, true, enumSetNoneOf, this.r, this, a());
        } else {
            this.b = new g(context, view, true, enumSetNoneOf, this.r, this, false);
        }
        this.b.a(this);
    }

    private View c(Context context) {
        Resources resources = context.getResources();
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setId(y.e(context, "tt_root_view"));
        relativeLayout.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        RelativeLayout relativeLayout2 = new RelativeLayout(context);
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        relativeLayout2.setId(y.e(context, "tt_video_loading_retry_layout"));
        relativeLayout2.setBackgroundColor(0);
        relativeLayout2.setGravity(17);
        relativeLayout2.setLayoutParams(layoutParams);
        relativeLayout.addView(relativeLayout2);
        ImageView imageView = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        imageView.setId(y.e(context, "tt_video_loading_cover_image"));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setLayoutParams(layoutParams2);
        relativeLayout2.addView(imageView);
        ProgressBar progressBar = new ProgressBar(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()));
        progressBar.setId(y.e(context, "tt_video_loading_progress"));
        layoutParams3.addRule(13, -1);
        progressBar.setLayoutParams(layoutParams3);
        progressBar.setIndeterminateDrawable(y.c(context, "tt_video_loading_progress_bar"));
        relativeLayout2.addView(progressBar);
        ImageView imageView2 = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        imageView2.setId(y.e(context, "tt_video_play"));
        layoutParams4.addRule(13, -1);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(y.d(context, "tt_play_movebar_textpage"));
        imageView2.setVisibility(8);
        imageView2.setLayoutParams(layoutParams4);
        relativeLayout.addView(imageView2);
        ProgressBar progressBar2 = new ProgressBar(context, null, y.g(context, "tt_Widget_ProgressBar_Horizontal"));
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 1.5f, resources.getDisplayMetrics()));
        progressBar2.setMax(100);
        progressBar2.setId(y.e(context, "tt_video_progress"));
        progressBar2.setBackgroundColor(0);
        progressBar2.setIndeterminateDrawable(null);
        progressBar2.setProgressDrawable(y.c(context, "tt_video_progress_drawable"));
        progressBar2.setVisibility(8);
        layoutParams5.addRule(12, -1);
        progressBar2.setLayoutParams(layoutParams5);
        relativeLayout.addView(progressBar2);
        ViewStub viewStub = new ViewStub(context);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -1);
        viewStub.setId(y.e(context, "tt_video_ad_cover"));
        viewStub.setLayoutParams(layoutParams6);
        viewStub.setLayoutResource(y.f(context, "tt_video_ad_cover_layout"));
        relativeLayout.addView(viewStub);
        ViewStub viewStub2 = new ViewStub(context);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(13, -1);
        viewStub2.setId(y.e(context, "tt_video_draw_layout_viewStub"));
        viewStub2.setLayoutParams(layoutParams7);
        viewStub2.setLayoutResource(y.f(context, "tt_video_draw_btn_layout"));
        relativeLayout.addView(viewStub2);
        return relativeLayout;
    }

    public f(Context context, ViewGroup viewGroup, i iVar, String str, boolean z, boolean z2, boolean z3) {
        this.u = "embeded_ad";
        this.v = false;
        this.w = true;
        this.G = 0;
        this.H = 0;
        this.V = 1;
        this.V = t.c(context);
        b(z);
        this.u = str;
        try {
            this.G = viewGroup.getWidth();
            this.H = viewGroup.getHeight();
        } catch (Throwable unused) {
        }
        this.c = new WeakReference<>(viewGroup);
        this.n = new WeakReference<>(context);
        this.r = iVar;
        b(context);
        this.o = Build.VERSION.SDK_INT >= 17;
        this.v = z2;
        this.w = z3;
    }

    public f(Context context, ViewGroup viewGroup, i iVar, String str, boolean z, boolean z2) {
        this.u = "embeded_ad";
        this.v = false;
        this.w = true;
        this.G = 0;
        this.H = 0;
        this.V = 1;
        this.V = t.c(context);
        try {
            this.G = viewGroup.getWidth();
            this.H = viewGroup.getHeight();
        } catch (Throwable unused) {
        }
        this.c = new WeakReference<>(viewGroup);
        this.u = str;
        this.n = new WeakReference<>(context);
        this.r = iVar;
        b(context);
        this.o = Build.VERSION.SDK_INT >= 17;
        this.v = z;
        this.w = z2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public h v() {
        return this.b;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(c.InterfaceC0064c interfaceC0064c) {
        this.E = new WeakReference<>(interfaceC0064c);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public boolean a(String str, String str2, int i, int i2, List<String> list, String str3, long j, boolean z) {
        q.b("tag_video_play", "[video] start NativeVideoController#playVideoUrl and video url is :\r\n" + str);
        if (TextUtils.isEmpty(str)) {
            q.e("tag_video_play", "[video] play video stop , because no video info");
            return false;
        }
        N();
        this.t = z;
        this.i = j;
        if (j <= 0) {
            this.q = false;
            this.p = false;
        }
        if (j > 0) {
            this.i = j;
            long j2 = this.j;
            if (j2 > j) {
                j = j2;
            }
            this.j = j;
        }
        h hVar = this.b;
        if (hVar != null) {
            hVar.e();
            if (this.O == 0) {
                this.b.d();
            }
            this.b.c(i, i2);
            this.b.c(this.c.get());
            this.b.a(i, i2);
        }
        if (this.g == null) {
            this.g = new com.bytedance.sdk.openadsdk.core.video.d.d(this.d);
        }
        q.b("tag_video_play", "[video] new MediaPlayer");
        this.f = 0L;
        try {
            a(str);
            return true;
        } catch (Exception e) {
            q.e("tag_video_play", "[video] invoke NativeVideoController#playVideo cause exception :" + e.toString());
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public com.bytedance.sdk.openadsdk.core.video.d.d u() {
        return this.g;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long n() {
        return this.i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(long j) {
        this.i = j;
        long j2 = this.j;
        if (j2 > j) {
            j = j2;
        }
        this.j = j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void b(boolean z) {
        this.s = z;
        h hVar = this.b;
        if (hVar != null) {
            hVar.c(z);
        }
    }

    public boolean a() {
        return this.s;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public boolean t() {
        return this.z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void b(long j) {
        this.y = j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long s() {
        return this.k;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void c(long j) {
        this.k = j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long p() {
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.g;
        if (dVar == null) {
            return 0L;
        }
        return dVar.o() + this.y;
    }

    public boolean b() {
        return this.t;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void c(boolean z) {
        this.t = z;
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.g;
        if (dVar != null) {
            dVar.a(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public boolean w() {
        return this.B;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public int r() {
        return com.bytedance.sdk.openadsdk.core.video.e.a.a(this.j, this.k);
    }

    private void a(String str) {
        q.b("tag_video_play", "[video] NativeVideoController#playVideo has invoke !");
        if (this.g != null) {
            com.bytedance.sdk.openadsdk.core.video.a.a aVar = new com.bytedance.sdk.openadsdk.core.video.a.a();
            aVar.a = str;
            i iVar = this.r;
            if (iVar != null) {
                if (iVar.B() != null) {
                    aVar.d = this.r.B().k();
                }
                aVar.b = String.valueOf(ag.d(this.r.S()));
            }
            aVar.c = 0;
            this.g.a(aVar);
            q.b("tag_video_play", "[video] MediaPlayerProxy has setDataSource !");
        }
        this.e = System.currentTimeMillis();
        if (!TextUtils.isEmpty(str)) {
            this.b.d(8);
            this.b.d(0);
            a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.f.2
                @Override // java.lang.Runnable
                public void run() {
                    f.this.e = System.currentTimeMillis();
                    f.this.b.c(0);
                    if (f.this.g == null || f.this.i != 0) {
                        if (f.this.g != null) {
                            f.this.g.a(true, f.this.i, !f.this.t);
                        }
                    } else {
                        f.this.g.a(true, 0L, !f.this.t);
                    }
                    if (f.this.d != null) {
                        f.this.d.postDelayed(f.this.L, 100L);
                    }
                    f.this.A();
                }
            });
        }
        if (this.s) {
            g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        B();
        this.d.postDelayed(this.N, 800L);
    }

    private void B() {
        this.d.removeCallbacks(this.N);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(e eVar) {
        this.x = new WeakReference<>(eVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long o() {
        if (u() == null) {
            return 0L;
        }
        return u().n();
    }

    private void b(int i) {
        h hVar;
        this.O++;
        if (C() && (hVar = this.b) != null) {
            hVar.w();
            c.a aVar = this.h;
            if (aVar != null) {
                aVar.a(this.f, com.bytedance.sdk.openadsdk.core.video.e.a.a(this.i, this.k));
            }
            this.f = System.currentTimeMillis() - this.e;
            if (!ag.b(this.r) || this.O >= 2) {
                this.b.a(this.r, this.n, true);
            }
            if (!this.q) {
                com.bytedance.sdk.openadsdk.d.e.a(this.n.get(), this.r, this.u, "feed_over", p(), 100, c());
                this.q = true;
                long j = this.k;
                a(j, j);
                long j2 = this.k;
                this.i = j2;
                this.j = j2;
            }
            if (!this.s && this.S) {
                e(this.b, null);
            }
            this.B = true;
            if (!ag.b(this.r) || this.O >= 2) {
                return;
            }
            h();
        }
    }

    private boolean C() {
        WeakReference<Context> weakReference = this.n;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    private void a(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (this.b.k() && this.m) {
            runnable.run();
        } else {
            b(runnable);
        }
    }

    private void b(Runnable runnable) {
        if (this.l == null) {
            this.l = Collections.synchronizedList(new ArrayList());
        }
        this.l.add(runnable);
    }

    private void D() {
        List<Runnable> list = this.l;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = new ArrayList(this.l).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.l.clear();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(c.a aVar) {
        this.h = aVar;
    }

    protected Map<String, Object> c() {
        return ag.a(this.r, o(), u());
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void i() {
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.g;
        if (dVar != null) {
            dVar.b();
        }
        if (this.q || !this.p) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            if (com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_single_app_data_class", "IsCanLoadPauseLog", true)) {
                com.bytedance.sdk.openadsdk.d.e.a(this.n.get(), this.r, this.u, "feed_pause", p(), r(), c());
            }
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_single_app_data_class", "IsCanLoadPauseLog", (Boolean) true);
        } else {
            if (com.bytedance.sdk.openadsdk.core.t.a().b()) {
                com.bytedance.sdk.openadsdk.d.e.a(this.n.get(), this.r, this.u, "feed_pause", p(), r(), c());
            }
            com.bytedance.sdk.openadsdk.core.t.a().a(true);
        }
    }

    public void d() {
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.g;
        if (dVar != null) {
            dVar.b();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void j() {
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.g;
        if (dVar != null) {
            dVar.d();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void k() {
        h hVar = this.b;
        if (hVar != null) {
            hVar.e();
        }
        h hVar2 = this.b;
        if (hVar2 != null) {
            hVar2.u();
        }
        E();
    }

    public void g(boolean z) {
        h hVar = this.b;
        if (hVar != null) {
            hVar.e();
        }
        h hVar2 = this.b;
        if (hVar2 != null && z) {
            hVar2.u();
        }
        E();
    }

    private void E() {
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.g;
        if (dVar != null) {
            dVar.a(false, this.i, !this.t);
            A();
        }
        if (this.p) {
            com.bytedance.sdk.openadsdk.d.e.a(this.n.get(), this.r, this.u, "feed_continue", p(), r(), c());
        }
    }

    public void d(long j) {
        this.i = j;
        long j2 = this.j;
        if (j2 > j) {
            j = j2;
        }
        this.j = j;
        h hVar = this.b;
        if (hVar != null) {
            hVar.e();
        }
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.g;
        if (dVar != null) {
            dVar.a(true, this.i, !this.t);
            A();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void l() {
        a(true);
    }

    public void e(long j) {
        this.P = j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(boolean z) {
        if (this.s) {
            this.P = p();
        }
        if (!this.q && this.p) {
            if (z) {
                com.bytedance.sdk.openadsdk.d.e.a(this.n.get(), this.r, this.u, "feed_break", this.P, r(), c());
                this.q = false;
            } else {
                com.bytedance.sdk.openadsdk.d.e.a(this.n.get(), this.r, this.u, "feed_pause", this.P, r(), c());
            }
        }
        m();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void m() {
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.g;
        if (dVar != null) {
            dVar.c();
            this.g = null;
        }
        if (!ag.b(this.r) || this.O == 2) {
            this.b.a(this.r, this.n, true);
        }
        ai aiVar = this.d;
        if (aiVar != null) {
            aiVar.removeCallbacks(this.N);
            this.d.removeCallbacks(this.M);
            this.d.removeCallbacks(this.L);
            this.d.removeCallbacksAndMessages(null);
        }
        B();
        List<Runnable> list = this.l;
        if (list != null) {
            list.clear();
        }
        if (this.s) {
            y();
        }
    }

    private void F() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.Q;
        this.R = jElapsedRealtime;
        if (this.p) {
            return;
        }
        Map<String, Object> mapA = ag.a(jElapsedRealtime, this.r, u());
        if (this.D) {
            com.bytedance.sdk.openadsdk.d.e.b(this.n.get(), this.r, this.u, "feed_auto_play", mapA);
        } else if (this.i <= 0) {
            com.bytedance.sdk.openadsdk.d.e.b(this.n.get(), this.r, this.u, "feed_play", mapA);
        }
        this.p = true;
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ai.a
    public void a(Message message) {
        WeakReference<Context> weakReference;
        WeakReference<a> weakReference2;
        if (this.b == null || message == null || (weakReference = this.n) == null || weakReference.get() == null) {
            return;
        }
        int i = message.what;
        if (i == 108) {
            if (!(message.obj instanceof Long) || ((Long) message.obj).longValue() <= 0) {
                return;
            }
            this.k = ((Long) message.obj).longValue();
            return;
        }
        if (i == 109) {
            if (message.obj instanceof Long) {
                long jLongValue = ((Long) message.obj).longValue();
                this.i = jLongValue;
                long j = this.j;
                if (j > jLongValue) {
                    jLongValue = j;
                }
                this.j = jLongValue;
                a(this.i, this.k);
                return;
            }
            return;
        }
        if (i == 308) {
            q.e("NativeVideoController", "Player status error, status is STAT_ERROR 200 、、、、、、、");
            G();
            b(StatusLine.HTTP_PERM_REDIRECT, 0);
            return;
        }
        if (i != 309) {
            switch (i) {
                case IronSourceConstants.OFFERWALL_AVAILABLE /* 302 */:
                    b(message.what);
                    break;
                case 303:
                    int i2 = message.arg1;
                    int i3 = message.arg2;
                    b(i2, i3);
                    q.e("NativeVideoController", "CALLBACK_ON_ERROR、、before isVideoPlaying、、、、、");
                    if (!f() || i3 == -1004) {
                        q.e("NativeVideoController", "The errorCode and extra: " + i2 + "," + i3);
                        if (c(i2, i3)) {
                            q.e("NativeVideoController", "Show result page after error.......");
                            this.b.a(this.r, this.n, false);
                            d(true);
                            m();
                        }
                        h hVar = this.b;
                        if (hVar != null) {
                            hVar.w();
                        }
                        c.a aVar = this.h;
                        if (aVar != null) {
                            aVar.b(this.f, com.bytedance.sdk.openadsdk.core.video.e.a.a(this.i, this.k));
                        }
                        WeakReference<c.InterfaceC0064c> weakReference3 = this.E;
                        if (weakReference3 != null && weakReference3.get() != null && !f()) {
                            this.E.get().a(i2, i3);
                            break;
                        }
                    }
                    break;
                case 304:
                    int i4 = message.arg1;
                    h hVar2 = this.b;
                    if (hVar2 != null) {
                        if (i4 == 3 || i4 == 702) {
                            this.b.w();
                            this.d.removeCallbacks(this.a);
                            this.J = false;
                        } else if (i4 == 701) {
                            hVar2.t();
                            this.d.postDelayed(this.a, 8000L);
                            this.J = true;
                        }
                    }
                    if (this.o && i4 == 3) {
                        if (this.s && (weakReference2 = this.F) != null && weakReference2.get() != null) {
                            this.F.get().f();
                        }
                        M();
                        this.d.removeCallbacks(this.a);
                    }
                    if (this.o && i4 == 3) {
                        F();
                        break;
                    }
                    break;
                case IronSourceConstants.OFFERWALL_OPENED /* 305 */:
                    WeakReference<c.InterfaceC0064c> weakReference4 = this.E;
                    if (weakReference4 != null && weakReference4.get() != null) {
                        this.E.get().h_();
                    }
                    ai aiVar = this.d;
                    if (aiVar != null) {
                        aiVar.removeCallbacks(this.M);
                    }
                    if (!this.o) {
                        F();
                    }
                    h hVar3 = this.b;
                    if (hVar3 != null) {
                        hVar3.w();
                    }
                    this.d.removeCallbacks(this.a);
                    break;
                case 306:
                    h hVar4 = this.b;
                    if (hVar4 != null) {
                        hVar4.w();
                    }
                    break;
                default:
                    switch (i) {
                        case 311:
                            I();
                            break;
                        case 312:
                            if (z()) {
                                q.e("NativeVideoController", "CALLBACK_ON_RETRY_VIDEO_TIME-....retry....");
                                m();
                                this.g = null;
                                a(this.r.B().h(), this.r.P(), this.G, this.H, null, this.r.S(), 0L, b());
                            } else {
                                q.c("NativeVideoController", "Conditions are not met, unable to retry");
                            }
                            break;
                        case 313:
                            H();
                            break;
                        case 314:
                            this.Q = SystemClock.elapsedRealtime();
                            break;
                    }
                    break;
            }
            return;
        }
        q.c("NativeVideoController", "SSMediaPlayerWrapper Released.....");
    }

    private void b(int i, int i2) {
        if (this.r == null) {
            return;
        }
        boolean zF = f();
        String str = zF ? "play_error" : "play_start_error";
        Map<String, Object> mapA = ag.a(this.r, i, i2, u());
        if (zF) {
            mapA.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(p()));
            mapA.put("percent", Integer.valueOf(r()));
            mapA.put("buffers_time", Long.valueOf(o()));
        }
        com.bytedance.sdk.openadsdk.d.e.c(this.n.get(), this.r, this.u, str, mapA);
    }

    private void G() {
        if (this.c.get() == null || x.a(this.c.get(), 20, 0)) {
            return;
        }
        q.e("NativeVideoController", "onStateError Show result page after error.......");
        this.b.a(this.r, this.n, false);
        d(true);
        m();
    }

    private void H() {
        q.b("NativeVideoController", "before auseWhenInvisible、、、、、、、");
        if (this.c.get() == null || x.a(this.c.get(), 20, 0)) {
            return;
        }
        q.b("NativeVideoController", "in pauseWhenInvisible、、、、、、、");
        d();
    }

    private void I() {
        int i;
        int i2;
        q.b("ChangeVideoSize", "[step-0]  TAG is 'ChangeVideoSize' ....... start  changeVideoSize >>>>>>>>>>>>>>>>>>>>>>>");
        try {
            if (this.n != null && this.n.get() != null && J() != null && this.g != null && this.g.a() != null && this.c != null && this.c.get() != null) {
                MediaPlayer mediaPlayerA = this.g.a();
                int videoWidth = mediaPlayerA.getVideoWidth();
                int videoHeight = mediaPlayerA.getVideoHeight();
                int width = this.c.get().getWidth();
                int height = this.c.get().getHeight();
                if (width <= 0 || height <= 0 || videoHeight <= 0 || videoWidth <= 0) {
                    q.b("ChangeVideoSize", " container or video exist size <= 0");
                    return;
                }
                if (videoWidth == videoHeight) {
                    i2 = width > height ? height : width;
                    i = i2;
                } else if (videoWidth > videoHeight) {
                    double d = width;
                    Double.isNaN(d);
                    double d2 = (videoWidth * 1.0f) / videoHeight;
                    Double.isNaN(d2);
                    i2 = (int) ((d * 1.0d) / d2);
                    i = width;
                } else {
                    double d3 = height;
                    Double.isNaN(d3);
                    double d4 = (videoHeight * 1.0f) / videoWidth;
                    Double.isNaN(d4);
                    i = (int) ((d3 * 1.0d) / d4);
                    i2 = height;
                }
                if (i2 <= height && i2 > 0) {
                    height = i2;
                }
                if (i <= width && i > 0) {
                    width = i;
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(width, height);
                layoutParams.addRule(13);
                if (J() instanceof TextureView) {
                    ((TextureView) J()).setLayoutParams(layoutParams);
                    q.b("ChangeVideoSize", "[step-9] >>>>> setLayoutParams to TextureView complete ! >>>>>>>");
                    return;
                } else {
                    if (J() instanceof SurfaceView) {
                        ((SurfaceView) J()).setLayoutParams(layoutParams);
                        q.b("ChangeVideoSize", "[step-9] >>>>> setLayoutParams to SurfaceView complete !>>>>>>>");
                        return;
                    }
                    return;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("[step-1] >>>>> mContextRef=");
            sb.append(this.n);
            sb.append(",mContextRef.get()=");
            sb.append(this.n != null ? this.n.get() : null);
            sb.append(",getIRenderView() =");
            sb.append(J());
            q.b("ChangeVideoSize", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[step-1] >>>>> mMediaPlayerProxy == null:");
            boolean z = true;
            sb2.append(this.g == null);
            sb2.append(",mMediaPlayerProxy.getMediaPlayer() == null:");
            if (this.g == null || this.g.a() != null) {
                z = false;
            }
            sb2.append(z);
            q.b("ChangeVideoSize", sb2.toString());
        } catch (Throwable th) {
            q.b("ChangeVideoSize", "[step-11] >>>>> changeVideoSize error !!!!! ：" + th.toString());
        }
    }

    private com.bytedance.sdk.openadsdk.core.video.renderview.b J() {
        h hVar;
        WeakReference<Context> weakReference = this.n;
        if (weakReference == null || weakReference.get() == null || this.n.get().getResources().getConfiguration().orientation != 1 || (hVar = this.b) == null) {
            return null;
        }
        return hVar.o();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(b bVar, View view) {
        if (this.g == null || !C()) {
            return;
        }
        if (this.g.g()) {
            i();
            this.b.b(true, false);
            this.b.c();
            return;
        }
        if (!this.g.i()) {
            h hVar = this.b;
            if (hVar != null) {
                hVar.c(this.c.get());
            }
            d(this.i);
            h hVar2 = this.b;
            if (hVar2 != null) {
                hVar2.b(false, false);
                return;
            }
            return;
        }
        g(false);
        h hVar3 = this.b;
        if (hVar3 != null) {
            hVar3.b(false, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(b bVar, int i) {
        if (this.g == null) {
            return;
        }
        A();
        a(this.T, c(i));
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void b(b bVar, int i) {
        if (this.g != null) {
            B();
        }
        h hVar = this.b;
        if (hVar != null) {
            hVar.c();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(b bVar, int i, boolean z) {
        if (C()) {
            long jL = (long) (((((long) i) * this.k) * 1.0f) / y.l(this.n.get(), "tt_video_progress_max"));
            if (this.k > 0) {
                this.T = (int) jL;
            } else {
                this.T = 0L;
            }
            h hVar = this.b;
            if (hVar != null) {
                hVar.a(this.T);
            }
        }
    }

    private void a(long j, long j2) {
        this.i = j;
        this.k = j2;
        this.b.a(j, j2);
        this.b.a(com.bytedance.sdk.openadsdk.core.video.e.a.a(j, j2));
        try {
            if (this.h != null) {
                this.h.a(j, j2);
            }
        } catch (Throwable th) {
            q.c("NativeVideoController", "onProgressUpdate error: ", th);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void b(b bVar, View view) {
        b(bVar, view, false, false);
    }

    public void b(b bVar, View view, boolean z, boolean z2) {
        if (C()) {
            h(!this.S);
            if (!(this.n.get() instanceof Activity)) {
                q.b("NativeVideoController", "context is not activity, not support this function.");
                return;
            }
            if (this.S) {
                a(z ? 8 : 0);
                h hVar = this.b;
                if (hVar != null) {
                    hVar.a(this.c.get());
                    this.b.b(false);
                }
            } else {
                a(1);
                h hVar2 = this.b;
                if (hVar2 != null) {
                    hVar2.b(this.c.get());
                    this.b.b(false);
                }
            }
            WeakReference<e> weakReference = this.x;
            e eVar = weakReference != null ? weakReference.get() : null;
            if (eVar != null) {
                eVar.a(this.S);
            }
        }
    }

    public void a(int i) {
        if (C()) {
            boolean z = i == 0 || i == 8;
            Context context = this.n.get();
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                try {
                    activity.setRequestedOrientation(i);
                } catch (Throwable unused) {
                }
                if (!z) {
                    activity.getWindow().setFlags(1024, 1024);
                } else {
                    activity.getWindow().clearFlags(1024);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void c(b bVar, View view) {
        h hVar = this.b;
        if (hVar != null) {
            hVar.g();
        }
        a(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(b bVar, View view, boolean z, boolean z2) {
        if (this.s) {
            i();
        }
        if (z && !this.s && !e()) {
            this.b.b(!f(), false);
            this.b.a(z2, true, false);
        }
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.g;
        if (dVar != null && dVar.g()) {
            this.b.c();
            this.b.b();
        } else {
            this.b.c();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void d(b bVar, View view) {
        if (this.S) {
            h(false);
            h hVar = this.b;
            if (hVar != null) {
                hVar.b(this.c.get());
            }
            a(1);
            return;
        }
        a(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void e(b bVar, View view) {
        a(bVar, view, false);
    }

    public void a(b bVar, View view, boolean z) {
        K();
    }

    private void K() {
        if (C()) {
            h(!this.S);
            if (!(this.n.get() instanceof Activity)) {
                q.b("NativeVideoController", "context is not activity, not support this function.");
                return;
            }
            h hVar = this.b;
            if (hVar != null) {
                hVar.b(this.c.get());
                this.b.b(false);
            }
            a(1);
            WeakReference<e> weakReference = this.x;
            e eVar = weakReference != null ? weakReference.get() : null;
            if (eVar != null) {
                eVar.a(this.S);
            }
        }
    }

    private void h(boolean z) {
        this.S = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(b bVar, SurfaceHolder surfaceHolder) {
        this.m = true;
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.g;
        if (dVar == null) {
            return;
        }
        dVar.a(surfaceHolder);
        D();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void b(b bVar, SurfaceHolder surfaceHolder) {
        this.m = false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(b bVar, SurfaceTexture surfaceTexture) {
        this.m = true;
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.g;
        if (dVar == null) {
            return;
        }
        dVar.a(surfaceTexture);
        D();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void b(b bVar, SurfaceTexture surfaceTexture) {
        this.m = false;
    }

    public boolean e() {
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.g;
        return dVar == null || dVar.l();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void h() {
        if (t.c(n.a()) == 0) {
            return;
        }
        m();
        a(this.r.B().h(), this.r.P(), this.G, this.H, null, this.r.S(), 0L, b());
        d(false);
    }

    public boolean f() {
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.g;
        return dVar != null && dVar.g();
    }

    private void a(long j, boolean z) {
        if (this.g == null) {
            return;
        }
        if (z) {
            L();
        }
        this.g.a(j);
    }

    private boolean c(int i) {
        return this.b.b(i);
    }

    private void L() {
        h hVar = this.b;
        if (hVar != null) {
            hVar.c(0);
            this.b.a(false, false);
            this.b.b(false);
            this.b.b();
            this.b.d();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.nativevideo.f$8, reason: invalid class name */
    /* JADX INFO: compiled from: NativeVideoController.java */
    static /* synthetic */ class AnonymousClass8 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.bytedance.sdk.openadsdk.core.widget.e.a.values().length];
            a = iArr;
            try {
                iArr[com.bytedance.sdk.openadsdk.core.widget.e.a.PAUSE_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[com.bytedance.sdk.openadsdk.core.widget.e.a.RELEASE_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[com.bytedance.sdk.openadsdk.core.widget.e.a.START_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.d
    public void a(com.bytedance.sdk.openadsdk.core.widget.e.a aVar, String str) {
        int i = AnonymousClass8.a[aVar.ordinal()];
        if (i == 1) {
            i();
            return;
        }
        if (i == 2) {
            a(true);
        } else {
            if (i != 3) {
                return;
            }
            k();
            this.z = false;
            this.A = true;
        }
    }

    private boolean d(int i) {
        i iVar;
        int iC = t.c(n.a());
        if (iC == 0) {
            i();
            this.z = true;
            h hVar = this.b;
            if (hVar != null) {
                hVar.a(this.r, this.n, false);
            }
        }
        if (iC != 4 && iC != 0) {
            h hVar2 = this.b;
            if (hVar2 != null) {
                hVar2.e();
            }
            i();
            this.z = true;
            this.A = false;
            h hVar3 = this.b;
            if (hVar3 != null && (iVar = this.r) != null) {
                return hVar3.a(i, iVar.B(), this.w);
            }
        } else if (iC == 4) {
            this.z = false;
            h hVar4 = this.b;
            if (hVar4 != null) {
                hVar4.q();
            }
        }
        return true;
    }

    private void a(Context context, int i) {
        if (!C() || context == null || this.V == i) {
            return;
        }
        this.V = i;
        if (i != 4 && i != 0) {
            this.A = false;
        }
        if (!this.A && !w() && this.v) {
            d(2);
        }
        WeakReference<a> weakReference = this.F;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.F.get().a(this.V);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Context context) {
        int iC = t.c(context);
        a(context, iC);
        if (iC == 4) {
            this.z = false;
        }
    }

    public void a(Context context) {
        int iC = t.c(context);
        a(context, iC);
        if (iC == 4) {
            this.z = false;
            k();
        }
    }

    public void g() {
        if (this.W || !this.K) {
            return;
        }
        Context applicationContext = n.a().getApplicationContext();
        this.W = true;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        try {
            applicationContext.registerReceiver(this.U, intentFilter);
        } catch (Exception unused) {
        }
    }

    public void y() {
        if (this.W && this.K) {
            Context applicationContext = n.a().getApplicationContext();
            this.W = false;
            try {
                applicationContext.unregisterReceiver(this.U);
            } catch (Exception unused) {
            }
        }
    }

    public void a(a aVar) {
        this.F = new WeakReference<>(aVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void d(boolean z) {
        this.B = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void e(boolean z) {
        this.D = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public boolean x() {
        return this.J;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void f(boolean z) {
        this.K = z;
    }

    private boolean c(int i, int i2) {
        q.b("TTVideoLandingPage", "OnError - Error code: " + i + " Extra code: " + i2);
        boolean z = i == -1010 || i == -1007 || i == -1004 || i == -110 || i == 100 || i == 200;
        if (i2 == 1 || i2 == 700 || i2 == 800) {
            return true;
        }
        return z;
    }

    private void M() {
        i iVar = this.r;
        if (iVar != null) {
            n.g().a(com.bytedance.sdk.openadsdk.m.e.a(iVar.L(), true, this.r));
        }
    }

    private void N() {
        com.bytedance.sdk.openadsdk.d.e.b(this.n.get(), this.r, this.u, "play_start", ag.a(this.R, this.r, u()));
    }
}
