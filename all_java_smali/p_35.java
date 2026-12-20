package com.applovin.impl.adview;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.utils.AppKilledService;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.Utils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import com.tapjoy.TapjoyConstants;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class p extends Activity implements l, com.applovin.impl.sdk.f.a {
    public static volatile q lastKnownWrapper;
    private FrameLayout C;
    private j D;
    private View E;
    private j F;
    private View G;
    private h H;
    private ImageView I;
    private com.applovin.impl.sdk.b.b K;
    private v L;
    private ProgressBar M;
    private w.a N;
    private a O;
    private com.applovin.impl.sdk.utils.m P;
    private com.applovin.impl.sdk.utils.a Q;
    private AppLovinBroadcastManager.Receiver R;
    private o a;
    private q b;
    private com.applovin.impl.sdk.d.d c;
    protected k countdownManager;
    public volatile com.applovin.impl.sdk.a.g currentAd;
    public com.applovin.impl.sdk.r logger;
    public com.applovin.impl.sdk.k sdk;
    public AppLovinVideoView videoView;
    private boolean z;
    private volatile boolean d = false;
    private volatile boolean e = false;
    private volatile boolean f = false;
    private volatile boolean g = false;
    private volatile boolean h = false;
    private volatile boolean i = false;
    private volatile boolean j = false;
    protected volatile boolean postitialWasDisplayed = false;
    private boolean k = false;
    protected volatile boolean videoMuted = false;
    private volatile boolean l = false;
    private boolean m = true;
    private boolean n = false;
    protected int computedLengthSeconds = 0;
    private long o = 0;
    private long p = 0;
    private long q = 0;
    private long r = 0;
    private long s = -2;
    private int t = 0;
    private int u = Integer.MIN_VALUE;
    private AtomicBoolean v = new AtomicBoolean(false);
    private AtomicBoolean w = new AtomicBoolean(false);
    private AtomicBoolean x = new AtomicBoolean(false);
    private int y = com.applovin.impl.sdk.f.a;
    private final Handler A = new Handler(Looper.getMainLooper());
    private final Handler B = new Handler(Looper.getMainLooper());
    private WeakReference<MediaPlayer> J = new WeakReference<>(null);

    /* JADX INFO: renamed from: com.applovin.impl.adview.p$27, reason: invalid class name */
    class AnonymousClass27 implements MediaPlayer.OnPreparedListener {
        AnonymousClass27() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            p.this.J = new WeakReference(mediaPlayer);
            float f = !p.this.i() ? 1 : 0;
            mediaPlayer.setVolume(f, f);
            int videoWidth = mediaPlayer.getVideoWidth();
            int videoHeight = mediaPlayer.getVideoHeight();
            p.this.computedLengthSeconds = (int) TimeUnit.MILLISECONDS.toSeconds(mediaPlayer.getDuration());
            p.this.videoView.setVideoSize(videoWidth, videoHeight);
            SurfaceHolder holder = p.this.videoView.getHolder();
            if (holder.getSurface() != null) {
                mediaPlayer.setDisplay(holder);
            }
            mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.applovin.impl.adview.p.27.1
                @Override // android.media.MediaPlayer.OnErrorListener
                public boolean onError(MediaPlayer mediaPlayer2, final int i, final int i2) {
                    p.this.B.post(new Runnable() { // from class: com.applovin.impl.adview.p.27.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            p.this.handleMediaError("Media player error (" + i + "," + i2 + ")");
                        }
                    });
                    return true;
                }
            });
            mediaPlayer.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: com.applovin.impl.adview.p.27.2
                @Override // android.media.MediaPlayer.OnInfoListener
                public boolean onInfo(MediaPlayer mediaPlayer2, int i, int i2) {
                    if (i != 3) {
                        if (i == 701) {
                            p.this.y();
                            if (p.this.c == null) {
                                return false;
                            }
                            p.this.c.g();
                            return false;
                        }
                        if (i != 702) {
                            return false;
                        }
                    }
                    p.this.z();
                    return false;
                }
            });
            if (p.this.p == 0) {
                p.this.q();
                p.this.k();
                p.this.v();
                p.this.u();
                p.this.playVideo();
                p.this.I();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        if (!C()) {
            skipVideo();
            return;
        }
        M();
        pauseReportRewardTask();
        this.logger.b("InterActivity", "Prompting incentivized ad close warning");
        this.K.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        d dVarS;
        if (this.currentAd.U() && (dVarS = this.a.getAdViewController().s()) != null) {
            dVarS.a("javascript:al_onCloseButtonTapped();");
        }
        if (!D()) {
            dismiss();
        } else {
            this.logger.b("InterActivity", "Prompting incentivized non-video ad close warning");
            this.K.c();
        }
    }

    private boolean C() {
        return G() && !isFullyWatched() && ((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.bo)).booleanValue() && this.K != null;
    }

    private boolean D() {
        return H() && !F() && ((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.bt)).booleanValue() && this.K != null;
    }

    private int E() {
        if (!(this.currentAd instanceof com.applovin.impl.sdk.a.a)) {
            return 0;
        }
        float fL = ((com.applovin.impl.sdk.a.a) this.currentAd).l();
        if (fL <= 0.0f) {
            fL = this.currentAd.u();
        }
        double dMillisToSeconds = Utils.millisToSeconds(System.currentTimeMillis() - this.o);
        double d = fL;
        Double.isNaN(d);
        return (int) Math.min((dMillisToSeconds / d) * 100.0d, 100.0d);
    }

    private boolean F() {
        return E() >= this.currentAd.P();
    }

    private boolean G() {
        return AppLovinAdType.INCENTIVIZED.equals(this.currentAd.getType());
    }

    private boolean H() {
        return !this.currentAd.hasVideoUrl() && G();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x008a A[PHI: r1 r2
      0x008a: PHI (r1v6 int) = (r1v4 int), (r1v5 int), (r1v11 int) binds: [B:36:0x0088, B:39:0x0098, B:26:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x008a: PHI (r2v8 long) = (r2v1 long), (r2v1 long), (r2v11 long) binds: [B:36:0x0088, B:39:0x0098, B:26:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    public void I() {
        int iL;
        long jAc;
        if (this.currentAd != null) {
            long millis = 0;
            if ((this.currentAd.ac() >= 0 || this.currentAd.ad() >= 0) && this.P == null) {
                if (this.currentAd.ac() >= 0) {
                    jAc = this.currentAd.ac();
                } else {
                    if (isVastAd()) {
                        com.applovin.impl.a.a aVar = (com.applovin.impl.a.a) this.currentAd;
                        com.applovin.impl.a.j jVarL = aVar.l();
                        if (jVarL == null || jVarL.b() <= 0) {
                            int duration = this.videoView.getDuration();
                            if (duration > 0) {
                                millis = 0 + ((long) duration);
                            }
                        } else {
                            millis = 0 + TimeUnit.SECONDS.toMillis(jVarL.b());
                        }
                        if (aVar.ae() && (iL = (int) aVar.u()) > 0) {
                            millis += TimeUnit.SECONDS.toMillis(iL);
                        }
                    } else if (this.currentAd instanceof com.applovin.impl.sdk.a.a) {
                        com.applovin.impl.sdk.a.a aVar2 = (com.applovin.impl.sdk.a.a) this.currentAd;
                        int duration2 = this.videoView.getDuration();
                        millis = duration2 > 0 ? 0 + ((long) duration2) : 0L;
                        if (aVar2.ae() && ((iL = (int) aVar2.l()) > 0 || (iL = (int) aVar2.u()) > 0)) {
                            millis += TimeUnit.SECONDS.toMillis(iL);
                        }
                    }
                    double d = millis;
                    double dAd = this.currentAd.ad();
                    Double.isNaN(dAd);
                    Double.isNaN(d);
                    jAc = (long) (d * (dAd / 100.0d));
                }
                this.logger.b("InterActivity", "Scheduling report reward in " + TimeUnit.MILLISECONDS.toSeconds(jAc) + " seconds...");
                this.P = com.applovin.impl.sdk.utils.m.a(jAc, this.sdk, new Runnable() { // from class: com.applovin.impl.adview.p.17
                    @Override // java.lang.Runnable
                    public void run() {
                        if (p.this.currentAd == null || p.this.currentAd.af().getAndSet(true)) {
                            return;
                        }
                        p.this.sdk.Q().a(new com.applovin.impl.sdk.e.u(p.this.currentAd, p.this.sdk), com.applovin.impl.sdk.e.o.a.REWARD);
                    }
                });
            }
        }
    }

    private void J() {
        View view;
        com.applovin.impl.sdk.r rVar;
        StringBuilder sb;
        String str;
        o oVar = this.a;
        if (oVar == null) {
            exitWithError("AdView was null");
            return;
        }
        oVar.setAdDisplayListener(new AppLovinAdDisplayListener() { // from class: com.applovin.impl.adview.p.18
            @Override // com.applovin.sdk.AppLovinAdDisplayListener
            public void adDisplayed(AppLovinAd appLovinAd) {
                if (p.this.e) {
                    return;
                }
                p.this.a(appLovinAd);
            }

            @Override // com.applovin.sdk.AppLovinAdDisplayListener
            public void adHidden(AppLovinAd appLovinAd) {
                p.this.b(appLovinAd);
            }
        });
        this.a.setAdClickListener(new AppLovinAdClickListener() { // from class: com.applovin.impl.adview.p.19
            @Override // com.applovin.sdk.AppLovinAdClickListener
            public void adClicked(AppLovinAd appLovinAd) {
                com.applovin.impl.sdk.utils.i.a(p.this.b.e(), appLovinAd);
            }
        });
        this.currentAd = this.b.b();
        if (this.w.compareAndSet(false, true)) {
            this.sdk.t().trackImpression(this.currentAd);
            this.currentAd.setHasShown(true);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        FrameLayout frameLayout = new FrameLayout(this);
        this.C = frameLayout;
        frameLayout.setLayoutParams(layoutParams);
        this.C.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.countdownManager = new k(this.A, this.sdk);
        j();
        if (this.currentAd.isVideoAd()) {
            this.l = this.currentAd.f();
            if (this.l) {
                rVar = this.logger;
                sb = new StringBuilder();
                str = "Preparing stream for ";
            } else {
                rVar = this.logger;
                sb = new StringBuilder();
                str = "Preparing cached video playback for ";
            }
            sb.append(str);
            sb.append(this.currentAd.h());
            rVar.b("InterActivity", sb.toString());
            com.applovin.impl.sdk.d.d dVar = this.c;
            if (dVar != null) {
                dVar.b(this.l ? 1L : 0L);
            }
        }
        this.videoMuted = i();
        Uri uriH = this.currentAd.h();
        a(uriH);
        if (uriH == null) {
            I();
        }
        this.D.bringToFront();
        if (n() && (view = this.E) != null) {
            view.bringToFront();
        }
        j jVar = this.F;
        if (jVar != null) {
            jVar.bringToFront();
        }
        if (((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.eC)).booleanValue()) {
            this.C.addView(this.a);
            this.a.setVisibility(4);
        }
        this.a.renderAd(this.currentAd);
        if (this.currentAd.hasVideoUrl()) {
            return;
        }
        if (H()) {
            d(this.currentAd);
        }
        showPostitial();
    }

    private void K() {
        if (this.videoView != null) {
            boolean zAM = false;
            try {
                zAM = this.currentAd.aM();
            } catch (Throwable unused) {
            }
            this.t = getVideoPercentViewed();
            if (zAM) {
                this.videoView.pause();
            } else {
                this.videoView.stopPlayback();
            }
        }
    }

    private boolean L() {
        return this.videoMuted;
    }

    private void M() {
        AppLovinVideoView appLovinVideoView = this.videoView;
        this.sdk.a(com.applovin.impl.sdk.c.d.u, Integer.valueOf(appLovinVideoView != null ? appLovinVideoView.getCurrentPosition() : 0));
        this.sdk.a((com.applovin.impl.sdk.c.d<boolean>) com.applovin.impl.sdk.c.d.v, true);
        try {
            this.countdownManager.c();
        } catch (Throwable th) {
            this.logger.b("InterActivity", "Unable to pause countdown timers", th);
        }
        AppLovinVideoView appLovinVideoView2 = this.videoView;
        if (appLovinVideoView2 != null) {
            appLovinVideoView2.pause();
        }
    }

    private void N() {
        long jMax = Math.max(0L, ((Long) this.sdk.a(com.applovin.impl.sdk.c.b.cC)).longValue());
        if (jMax <= 0) {
            this.sdk.z().b("InterActivity", "Resuming video immediately");
            O();
            return;
        }
        this.sdk.z().b("InterActivity", "Resuming video with delay of " + jMax);
        this.B.postDelayed(new Runnable() { // from class: com.applovin.impl.adview.p.20
            @Override // java.lang.Runnable
            public void run() {
                p.this.O();
            }
        }, jMax);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        AppLovinVideoView appLovinVideoView;
        if (this.postitialWasDisplayed || (appLovinVideoView = this.videoView) == null || appLovinVideoView.isPlaying()) {
            return;
        }
        this.videoView.seekTo(((Integer) this.sdk.b(com.applovin.impl.sdk.c.d.u, Integer.valueOf(this.videoView.getDuration()))).intValue());
        this.videoView.start();
        this.countdownManager.a();
    }

    private void P() {
        if (this.h) {
            return;
        }
        boolean z = true;
        this.h = true;
        try {
            int videoPercentViewed = getVideoPercentViewed();
            if (this.currentAd.hasVideoUrl()) {
                a(this.currentAd, videoPercentViewed, isFullyWatched());
                if (this.c != null) {
                    this.c.c(videoPercentViewed);
                }
            } else if ((this.currentAd instanceof com.applovin.impl.sdk.a.a) && H()) {
                int iE = E();
                this.logger.b("InterActivity", "Rewarded playable engaged at " + iE + " percent");
                com.applovin.impl.sdk.a.g gVar = this.currentAd;
                double d = (double) iE;
                if (iE < this.currentAd.P()) {
                    z = false;
                }
                a(gVar, d, z);
            }
            this.sdk.t().trackVideoEnd(this.currentAd, TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - this.o), videoPercentViewed, this.l);
            this.sdk.t().trackFullScreenAdClosed(this.currentAd, SystemClock.elapsedRealtime() - this.q, this.s, this.z, this.y);
        } catch (Throwable th) {
            com.applovin.impl.sdk.r rVar = this.logger;
            if (rVar != null) {
                rVar.b("InterActivity", "Failed to notify end listener.", th);
            }
        }
    }

    private int a(int i) {
        return AppLovinSdkUtils.dpToPx(this, i);
    }

    private int a(int i, boolean z) {
        if (z) {
            if (i == 0) {
                return 0;
            }
            if (i == 1) {
                return 9;
            }
            if (i == 2) {
                return 8;
            }
            return i == 3 ? 1 : -1;
        }
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 9;
        }
        return i == 3 ? 8 : -1;
    }

    private void a(long j, final j jVar) {
        this.B.postDelayed(new Runnable() { // from class: com.applovin.impl.adview.p.10
            @Override // java.lang.Runnable
            public void run() {
                if (jVar.equals(p.this.D)) {
                    p.this.m();
                } else if (jVar.equals(p.this.F)) {
                    p.this.o();
                }
            }
        }, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(PointF pointF) {
        if (!this.currentAd.D() || this.currentAd.k() == null) {
            e();
            f();
        } else {
            this.sdk.z().b("InterActivity", "Clicking through video...");
            clickThroughFromVideo(pointF);
        }
    }

    private void a(Uri uri) {
        AppLovinVideoView appLovinVideoView = new AppLovinVideoView(this, this.sdk);
        this.videoView = appLovinVideoView;
        if (uri != null) {
            appLovinVideoView.setOnPreparedListener(new AnonymousClass27());
            this.videoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.applovin.impl.adview.p.28
                @Override // android.media.MediaPlayer.OnCompletionListener
                public void onCompletion(MediaPlayer mediaPlayer) {
                    p.this.h();
                }
            });
            this.videoView.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.applovin.impl.adview.p.29
                @Override // android.media.MediaPlayer.OnErrorListener
                public boolean onError(MediaPlayer mediaPlayer, final int i, final int i2) {
                    p.this.B.post(new Runnable() { // from class: com.applovin.impl.adview.p.29.1
                        @Override // java.lang.Runnable
                        public void run() {
                            p.this.handleMediaError("Video view error (" + i + "," + i2 + ")");
                        }
                    });
                    return true;
                }
            });
            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
            this.videoView.setVideoURI(uri);
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
        this.videoView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
        this.videoView.setOnTouchListener(new AppLovinTouchToClickListener(this.sdk, this, new AppLovinTouchToClickListener.OnClickListener() { // from class: com.applovin.impl.adview.p.2
            @Override // com.applovin.impl.adview.AppLovinTouchToClickListener.OnClickListener
            public void onClick(View view, PointF pointF) {
                p.this.a(pointF);
            }
        }));
        this.C.addView(this.videoView);
        setContentView(this.C);
        p();
        x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final View view, final boolean z, long j) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(z ? 0.0f : 1.0f, z ? 1.0f : 0.0f);
        alphaAnimation.setDuration(j);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.applovin.impl.adview.p.25
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (z) {
                    return;
                }
                view.setVisibility(4);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                view.setVisibility(0);
            }
        });
        view.startAnimation(alphaAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AppLovinAd appLovinAd) {
        com.applovin.impl.sdk.utils.i.a(this.b.d(), appLovinAd);
        this.e = true;
        this.sdk.ac().a(appLovinAd);
        this.sdk.ak().a(appLovinAd);
        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.adview.p.21
            @Override // java.lang.Runnable
            public void run() {
                p pVar = p.this;
                pVar.b(pVar.videoMuted);
            }
        }, ((Long) this.sdk.a(com.applovin.impl.sdk.c.b.cG)).longValue());
    }

    private void a(AppLovinAd appLovinAd, double d, boolean z) {
        com.applovin.impl.sdk.utils.i.a(this.b.c(), appLovinAd, d, z);
    }

    private void a(final String str) {
        q qVar = this.b;
        if (qVar != null) {
            final AppLovinAdDisplayListener appLovinAdDisplayListenerD = qVar.d();
            if ((appLovinAdDisplayListenerD instanceof com.applovin.impl.sdk.a.i) && this.x.compareAndSet(false, true)) {
                runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.p.26
                    @Override // java.lang.Runnable
                    public void run() {
                        ((com.applovin.impl.sdk.a.i) appLovinAdDisplayListenerD).onAdDisplayFailed(str);
                    }
                });
            }
        }
    }

    private void a(final String str, long j) {
        if (j >= 0) {
            this.B.postDelayed(new Runnable() { // from class: com.applovin.impl.adview.p.22
                @Override // java.lang.Runnable
                public void run() {
                    d dVarS = p.this.a.getAdViewController().s();
                    if (dVarS == null || !StringUtils.isValidString(str)) {
                        return;
                    }
                    dVarS.a(str);
                }
            }, j);
        }
    }

    private void a(boolean z) {
        if (!com.applovin.impl.sdk.utils.f.d()) {
            Uri uriAE = z ? this.currentAd.aE() : this.currentAd.aF();
            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
            this.I.setImageURI(uriAE);
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return;
        }
        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) getDrawable(z ? R.drawable.unmute_to_mute : R.drawable.mute_to_unmute);
        if (animatedVectorDrawable != null) {
            this.I.setScaleType(ImageView.ScaleType.FIT_XY);
            this.I.setImageDrawable(animatedVectorDrawable);
            animatedVectorDrawable.start();
        }
    }

    private boolean a() {
        int identifier = getResources().getIdentifier((String) this.sdk.a(com.applovin.impl.sdk.c.b.cn), "bool", TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE);
        return identifier > 0 && getResources().getBoolean(identifier);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        getWindow().getDecorView().setSystemUiVisibility(5894);
    }

    private void b(int i) {
        try {
            setRequestedOrientation(i);
        } catch (Throwable th) {
            this.sdk.z().b("InterActivity", "Failed to set requested orientation", th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
    
        if (r7 == 1) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b(int r7, boolean r8) {
        /*
            r6 = this;
            com.applovin.impl.sdk.k r0 = r6.sdk
            com.applovin.impl.sdk.c.b<java.lang.Boolean> r1 = com.applovin.impl.sdk.c.b.cl
            java.lang.Object r0 = r0.a(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            com.applovin.impl.adview.q r1 = r6.b
            com.applovin.impl.sdk.a.g$b r1 = r1.f()
            com.applovin.impl.sdk.a.g$b r2 = com.applovin.impl.sdk.a.g.b.ACTIVITY_PORTRAIT
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 != r2) goto L3c
            r1 = 9
            if (r8 == 0) goto L2c
            if (r7 == r5) goto L24
            if (r7 == r3) goto L24
            goto L30
        L24:
            if (r0 == 0) goto L64
            if (r7 != r5) goto L30
        L28:
            r6.b(r1)
            goto L64
        L2c:
            if (r7 == 0) goto L34
            if (r7 == r4) goto L34
        L30:
            r6.b(r5)
            goto L64
        L34:
            if (r0 == 0) goto L64
            if (r7 != 0) goto L39
            goto L30
        L39:
            r5 = 9
            goto L30
        L3c:
            com.applovin.impl.adview.q r1 = r6.b
            com.applovin.impl.sdk.a.g$b r1 = r1.f()
            com.applovin.impl.sdk.a.g$b r2 = com.applovin.impl.sdk.a.g.b.ACTIVITY_LANDSCAPE
            if (r1 != r2) goto L64
            r1 = 8
            r2 = 0
            if (r8 == 0) goto L57
            if (r7 == 0) goto L50
            if (r7 == r4) goto L50
            goto L5b
        L50:
            if (r0 == 0) goto L64
            if (r7 != r4) goto L55
            goto L28
        L55:
            r1 = 0
            goto L28
        L57:
            if (r7 == r5) goto L5f
            if (r7 == r3) goto L5f
        L5b:
            r6.b(r2)
            goto L64
        L5f:
            if (r0 == 0) goto L64
            if (r7 != r5) goto L28
            goto L55
        L64:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.adview.p.b(int, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(AppLovinAd appLovinAd) {
        dismiss();
        c(appLovinAd);
    }

    private void b(String str) {
        com.applovin.impl.sdk.a.g gVar = this.currentAd;
        if (gVar == null || !gVar.V()) {
            return;
        }
        a(str, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        d dVarS;
        if (!this.currentAd.T() || (dVarS = this.a.getAdViewController().s()) == null) {
            return;
        }
        try {
            dVarS.a(z ? "javascript:al_mute();" : "javascript:al_unmute();");
        } catch (Throwable th) {
            this.logger.b("InterActivity", "Unable to forward mute setting to template.", th);
        }
    }

    private void c(AppLovinAd appLovinAd) {
        if (this.f) {
            return;
        }
        this.f = true;
        q qVar = this.b;
        if (qVar != null) {
            com.applovin.impl.sdk.utils.i.b(qVar.d(), appLovinAd);
        }
        this.sdk.ac().b(appLovinAd);
        this.sdk.ak().a();
    }

    private void c(boolean z) {
        this.videoMuted = z;
        MediaPlayer mediaPlayer = this.J.get();
        if (mediaPlayer != null) {
            float f = z ? 0 : 1;
            try {
                mediaPlayer.setVolume(f, f);
            } catch (IllegalStateException e) {
                this.logger.b("InterActivity", "Failed to set MediaPlayer muted: " + z, e);
            }
        }
    }

    private boolean c() {
        com.applovin.impl.sdk.k kVar;
        if (this.b == null || (kVar = this.sdk) == null || ((Boolean) kVar.a(com.applovin.impl.sdk.c.b.ch)).booleanValue()) {
            return true;
        }
        if (((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.ci)).booleanValue() && this.i) {
            return true;
        }
        return ((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.cj)).booleanValue() && this.postitialWasDisplayed;
    }

    private void d() {
        int i;
        if (this.sdk == null || !isFinishing()) {
            if (this.currentAd != null && (i = this.u) != Integer.MIN_VALUE) {
                b(i);
            }
            finish();
        }
    }

    private void d(AppLovinAd appLovinAd) {
        if (this.g) {
            return;
        }
        this.g = true;
        com.applovin.impl.sdk.utils.i.a(this.b.c(), appLovinAd);
    }

    private void e() {
        h hVar;
        if (!((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.co)).booleanValue() || (hVar = this.H) == null || hVar.getVisibility() == 8) {
            return;
        }
        a(this.H, this.H.getVisibility() == 4, 750L);
    }

    private void f() {
        v vVar;
        u uVarC = this.currentAd.C();
        if (uVarC == null || !uVarC.e() || this.postitialWasDisplayed || (vVar = this.L) == null) {
            return;
        }
        a(this.L, vVar.getVisibility() == 4, uVarC.f());
    }

    private void g() {
        com.applovin.impl.sdk.k kVar = this.sdk;
        if (kVar != null) {
            kVar.a((com.applovin.impl.sdk.c.d<boolean>) com.applovin.impl.sdk.c.d.v, false);
            this.sdk.a((com.applovin.impl.sdk.c.d<int>) com.applovin.impl.sdk.c.d.u, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        this.d = true;
        showPostitial();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i() {
        if (((Integer) this.sdk.b((com.applovin.impl.sdk.c.d<int>) com.applovin.impl.sdk.c.d.u, 0)).intValue() > 0) {
            return this.videoMuted;
        }
        return ((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.cu)).booleanValue() ? this.sdk.p().isMuted() : ((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.cs)).booleanValue();
    }

    private void j() {
        j jVarA = j.a(this.currentAd.v(), this);
        this.D = jVarA;
        jVarA.setVisibility(8);
        this.D.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.adview.p.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                p.this.B();
            }
        });
        int iA = a(this.currentAd.X());
        int i = (this.currentAd.aa() ? 3 : 5) | 48;
        int i2 = (this.currentAd.ab() ? 3 : 5) | 48;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iA, iA, i | 48);
        this.D.a(iA);
        int iA2 = a(this.currentAd.Y());
        int iA3 = a(this.currentAd.Z());
        layoutParams.setMargins(iA3, iA2, iA3, iA2);
        this.C.addView(this.D, layoutParams);
        j jVarA2 = j.a(this.currentAd.w(), this);
        this.F = jVarA2;
        jVarA2.setVisibility(8);
        this.F.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.adview.p.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                p.this.A();
            }
        });
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iA, iA, i2);
        layoutParams2.setMargins(iA3, iA2, iA3, iA2);
        this.F.a(iA);
        this.C.addView(this.F, layoutParams2);
        this.F.bringToFront();
        if (n()) {
            int iA4 = a(((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.bz)).intValue());
            View view = new View(this);
            this.E = view;
            view.setBackgroundColor(0);
            this.E.setVisibility(8);
            View view2 = new View(this);
            this.G = view2;
            view2.setBackgroundColor(0);
            this.G.setVisibility(8);
            int i3 = iA + iA4;
            int iA5 = iA2 - a(5);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(i3, i3, i);
            layoutParams3.setMargins(iA5, iA5, iA5, iA5);
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(i3, i3, i2);
            layoutParams4.setMargins(iA5, iA5, iA5, iA5);
            this.E.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.adview.p.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    p.this.D.performClick();
                }
            });
            this.G.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.adview.p.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    p.this.F.performClick();
                }
            });
            this.C.addView(this.E, layoutParams3);
            this.E.bringToFront();
            this.C.addView(this.G, layoutParams4);
            this.G.bringToFront();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (this.I == null) {
            try {
                this.videoMuted = i();
                this.I = new ImageView(this);
                if (l()) {
                    this.sdk.z().b("InterActivity", "Mute button should be hidden");
                    return;
                }
                int iA = a(((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.cv)).intValue());
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iA, iA, ((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.cx)).intValue());
                this.I.setScaleType(ImageView.ScaleType.FIT_CENTER);
                int iA2 = a(((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.cw)).intValue());
                layoutParams.setMargins(iA2, iA2, iA2, iA2);
                if ((this.videoMuted ? this.currentAd.aE() : this.currentAd.aF()) == null) {
                    this.sdk.z().e("InterActivity", "Attempting to add mute button but could not find uri");
                    return;
                }
                this.sdk.z().b("InterActivity", "Added mute button with params: " + layoutParams);
                a(this.videoMuted);
                this.I.setClickable(true);
                this.I.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.adview.p.7
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        p.this.toggleMute();
                    }
                });
                this.C.addView(this.I, layoutParams);
                this.I.bringToFront();
            } catch (Exception e) {
                this.sdk.z().a("InterActivity", "Failed to attach mute button", e);
            }
        }
    }

    private boolean l() {
        if (!((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.cq)).booleanValue()) {
            return true;
        }
        if (!((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.cr)).booleanValue() || i()) {
            return false;
        }
        return !((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.ct)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.p.8
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (p.this.i) {
                        p.this.D.setVisibility(0);
                        return;
                    }
                    p.this.q = SystemClock.elapsedRealtime();
                    p.this.i = true;
                    if (p.this.n() && p.this.E != null) {
                        p.this.E.setVisibility(0);
                        p.this.E.bringToFront();
                    }
                    p.this.D.setVisibility(0);
                    p.this.D.bringToFront();
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                    alphaAnimation.setDuration(400L);
                    alphaAnimation.setRepeatCount(0);
                    p.this.D.startAnimation(alphaAnimation);
                } catch (Throwable unused) {
                    p.this.dismiss();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n() {
        return ((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.bz)).intValue() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.p.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (p.this.j || p.this.F == null) {
                        return;
                    }
                    p.this.s = -1L;
                    p.this.r = SystemClock.elapsedRealtime();
                    p.this.j = true;
                    p.this.F.setVisibility(0);
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                    alphaAnimation.setDuration(400L);
                    alphaAnimation.setRepeatCount(0);
                    p.this.F.startAnimation(alphaAnimation);
                    if (!p.this.n() || p.this.G == null) {
                        return;
                    }
                    p.this.G.setVisibility(0);
                    p.this.G.bringToFront();
                } catch (Throwable th) {
                    p.this.logger.d("InterActivity", "Unable to show skip button: " + th);
                }
            }
        });
    }

    private void p() {
        j jVar;
        if (this.currentAd.s() >= 0) {
            if (!this.k || (jVar = this.F) == null) {
                jVar = this.D;
            }
            a(Utils.secondsToMillisLong(this.currentAd.s()), jVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        boolean z = ((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.cg)).booleanValue() && t() > 0;
        if (this.H == null && z) {
            this.H = new h(this);
            int iG = this.currentAd.G();
            this.H.setTextColor(iG);
            this.H.setTextSize(((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.cf)).intValue());
            this.H.setFinishedStrokeColor(iG);
            this.H.setFinishedStrokeWidth(((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.ce)).intValue());
            this.H.setMax(t());
            this.H.setProgress(t());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a(((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.cd)).intValue()), a(((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.cd)).intValue()), ((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.cc)).intValue());
            int iA = a(((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.cb)).intValue());
            layoutParams.setMargins(iA, iA, iA, iA);
            this.C.addView(this.H, layoutParams);
            this.H.bringToFront();
            this.H.setVisibility(0);
            final long jS = s();
            this.countdownManager.a("COUNTDOWN_CLOCK", 1000L, new k.a() { // from class: com.applovin.impl.adview.p.11
                @Override // com.applovin.impl.adview.k.a
                public void a() {
                    if (p.this.H != null) {
                        long seconds = TimeUnit.MILLISECONDS.toSeconds(jS - ((long) p.this.videoView.getCurrentPosition()));
                        if (seconds <= 0) {
                            p.this.H.setVisibility(8);
                            p.this.n = true;
                        } else if (p.this.r()) {
                            p.this.H.setProgress((int) seconds);
                        }
                    }
                }

                @Override // com.applovin.impl.adview.k.a
                public boolean b() {
                    return p.this.r();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean r() {
        return (this.n || this.postitialWasDisplayed || !this.videoView.isPlaying()) ? false : true;
    }

    private long s() {
        return TimeUnit.SECONDS.toMillis(t());
    }

    private int t() {
        int iF = this.currentAd.F();
        return (iF <= 0 && ((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.cF)).booleanValue()) ? this.computedLengthSeconds + 1 : iF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        if (this.M == null && this.currentAd.N()) {
            this.logger.c("InterActivity", "Attaching video progress bar...");
            ProgressBar progressBar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
            this.M = progressBar;
            progressBar.setMax(((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.cA)).intValue());
            this.M.setPadding(0, 0, 0, 0);
            if (com.applovin.impl.sdk.utils.f.d()) {
                try {
                    this.M.setProgressTintList(ColorStateList.valueOf(this.currentAd.O()));
                } catch (Throwable th) {
                    this.logger.b("InterActivity", "Unable to update progress bar color.", th);
                }
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.videoView.getWidth(), 20, 80);
            layoutParams.setMargins(0, 0, 0, ((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.cB)).intValue());
            this.C.addView(this.M, layoutParams);
            this.M.bringToFront();
            this.countdownManager.a("PROGRESS_BAR", ((Long) this.sdk.a(com.applovin.impl.sdk.c.b.cz)).longValue(), new k.a() { // from class: com.applovin.impl.adview.p.13
                @Override // com.applovin.impl.adview.k.a
                public void a() {
                    if (p.this.M != null) {
                        if (!p.this.shouldContinueFullLengthVideoCountdown()) {
                            p.this.M.setVisibility(8);
                            return;
                        }
                        p.this.M.setProgress((int) ((p.this.videoView.getCurrentPosition() / p.this.videoView.getDuration()) * ((Integer) p.this.sdk.a(com.applovin.impl.sdk.c.b.cA)).intValue()));
                    }
                }

                @Override // com.applovin.impl.adview.k.a
                public boolean b() {
                    return p.this.shouldContinueFullLengthVideoCountdown();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        final u uVarC = this.currentAd.C();
        if (StringUtils.isValidString(this.currentAd.B()) && uVarC != null && this.L == null) {
            this.logger.c("InterActivity", "Attaching video button...");
            this.L = w();
            double dA = uVarC.a();
            Double.isNaN(dA);
            double dB = uVarC.b();
            Double.isNaN(dB);
            int width = this.videoView.getWidth();
            int height = this.videoView.getHeight();
            double d = width;
            Double.isNaN(d);
            double d2 = height;
            Double.isNaN(d2);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) ((dA / 100.0d) * d), (int) ((dB / 100.0d) * d2), uVarC.d());
            int iA = a(uVarC.c());
            layoutParams.setMargins(iA, iA, iA, iA);
            this.C.addView(this.L, layoutParams);
            this.L.bringToFront();
            if (uVarC.i() > 0.0f) {
                this.L.setVisibility(4);
                this.B.postDelayed(new Runnable() { // from class: com.applovin.impl.adview.p.14
                    @Override // java.lang.Runnable
                    public void run() {
                        long jG = uVarC.g();
                        p pVar = p.this;
                        pVar.a((View) pVar.L, true, jG);
                        p.this.L.bringToFront();
                    }
                }, Utils.secondsToMillisLong(uVarC.i()));
            }
            if (uVarC.j() > 0.0f) {
                this.B.postDelayed(new Runnable() { // from class: com.applovin.impl.adview.p.15
                    @Override // java.lang.Runnable
                    public void run() {
                        long jH = uVarC.h();
                        p pVar = p.this;
                        pVar.a((View) pVar.L, false, jH);
                    }
                }, Utils.secondsToMillisLong(uVarC.j()));
            }
        }
    }

    private v w() {
        this.logger.b("InterActivity", "Create video button with HTML = " + this.currentAd.B());
        w wVar = new w(this.sdk);
        this.N = new w.a() { // from class: com.applovin.impl.adview.p.16
            @Override // com.applovin.impl.adview.w.a
            public void a(v vVar) {
                p.this.logger.b("InterActivity", "Clicking through from video button...");
                p.this.clickThroughFromVideo(vVar.getAndClearLastClickLocation());
            }

            @Override // com.applovin.impl.adview.w.a
            public void b(v vVar) {
                p.this.logger.b("InterActivity", "Closing ad from video button...");
                p.this.dismiss();
            }

            @Override // com.applovin.impl.adview.w.a
            public void c(v vVar) {
                p.this.logger.b("InterActivity", "Skipping video from video button...");
                p.this.skipVideo();
            }
        };
        wVar.a(new WeakReference<>(this.N));
        v vVar = new v(wVar, getApplicationContext());
        vVar.a(this.currentAd.B());
        return vVar;
    }

    private void x() {
        if (this.l) {
            a aVar = new a(this, ((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.cE)).intValue(), android.R.attr.progressBarStyleLarge);
            this.O = aVar;
            aVar.setColor(Color.parseColor("#75FFFFFF"));
            this.O.setBackgroundColor(Color.parseColor("#00000000"));
            this.O.setVisibility(8);
            this.C.addView(this.O, new FrameLayout.LayoutParams(-1, -1, 17));
            this.C.bringChildToFront(this.O);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        a aVar = this.O;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        a aVar = this.O;
        if (aVar != null) {
            aVar.b();
        }
    }

    public void clickThroughFromVideo(PointF pointF) {
        try {
            this.sdk.t().trackAndLaunchVideoClick(this.currentAd, this.a, this.currentAd.k(), pointF);
            com.applovin.impl.sdk.utils.i.a(this.b.e(), this.currentAd);
            if (this.c != null) {
                this.c.b();
            }
        } catch (Throwable th) {
            this.sdk.z().b("InterActivity", "Encountered error while clicking through video.", th);
        }
    }

    public void continueVideo() {
        O();
    }

    @Override // com.applovin.impl.adview.l
    public void dismiss() {
        com.applovin.impl.sdk.r.f("InterActivity", "Dismissing ad after " + (System.currentTimeMillis() - this.o) + " milliseconds elapsed");
        com.applovin.impl.sdk.k kVar = this.sdk;
        if (kVar != null) {
            if (((Boolean) kVar.a(com.applovin.impl.sdk.c.b.cp)).booleanValue()) {
                stopService(new Intent(getBaseContext(), (Class<?>) AppKilledService.class));
                this.sdk.ai().unregisterReceiver(this.R);
            }
            this.sdk.ah().b(this);
        }
        g();
        P();
        if (this.b != null) {
            if (this.currentAd != null) {
                c(this.currentAd);
                com.applovin.impl.sdk.d.d dVar = this.c;
                if (dVar != null) {
                    dVar.c();
                    this.c = null;
                }
                a("javascript:al_onPoststitialDismiss();", this.currentAd.S());
            }
            this.b.g();
        }
        lastKnownWrapper = null;
        d();
    }

    public void exitWithError(String str) {
        a(str);
        try {
            com.applovin.impl.sdk.r.c("InterActivity", "Failed to properly render an Interstitial Activity, due to error: " + str, new Throwable("Initialized = " + q.b + "; CleanedUp = " + q.c));
            c(new com.applovin.impl.sdk.a.h(this.currentAd != null ? this.currentAd.getAdZone() : com.applovin.impl.sdk.a.d.a(str), this.sdk));
        } catch (Exception e) {
            com.applovin.impl.sdk.r.c("InterActivity", "Failed to show a video ad due to error:", e);
        }
        dismiss();
    }

    public boolean getPostitialWasDisplayed() {
        return this.postitialWasDisplayed;
    }

    public int getVideoPercentViewed() {
        if (this.d) {
            return 100;
        }
        AppLovinVideoView appLovinVideoView = this.videoView;
        if (appLovinVideoView == null) {
            this.logger.e("InterActivity", "No video view detected on video end");
            return 0;
        }
        int duration = appLovinVideoView.getDuration();
        if (duration <= 0) {
            return this.t;
        }
        double currentPosition = this.videoView.getCurrentPosition();
        double d = duration;
        Double.isNaN(currentPosition);
        Double.isNaN(d);
        return (int) ((currentPosition / d) * 100.0d);
    }

    public void handleMediaError(String str) {
        this.logger.e("InterActivity", str);
        if (this.v.compareAndSet(false, true)) {
            a(str);
            dismiss();
        }
    }

    protected boolean isFullyWatched() {
        return getVideoPercentViewed() >= this.currentAd.P();
    }

    protected boolean isVastAd() {
        return this.currentAd instanceof com.applovin.impl.a.a;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        j jVar;
        if (this.currentAd != null) {
            if (this.currentAd.aC() && !this.postitialWasDisplayed) {
                return;
            }
            if (this.currentAd.aD() && this.postitialWasDisplayed) {
                return;
            }
        }
        if (c()) {
            this.logger.b("InterActivity", "Back button was pressed; forwarding to Android for handling...");
        } else {
            try {
                if (this.postitialWasDisplayed || !this.k || this.F == null || this.F.getVisibility() != 0 || this.F.getAlpha() <= 0.0f) {
                    if (this.D == null || this.D.getVisibility() != 0 || this.D.getAlpha() <= 0.0f) {
                        this.logger.b("InterActivity", "Back button was pressed, but was not eligible for dismissal.");
                    } else {
                        this.logger.b("InterActivity", "Back button was pressed; forwarding as a click to close button.");
                        jVar = this.D;
                    }
                    b("javascript:al_onBackPressed();");
                    return;
                }
                this.logger.b("InterActivity", "Back button was pressed; forwarding as a click to skip button.");
                jVar = this.F;
                jVar.performClick();
                b("javascript:al_onBackPressed();");
                return;
            } catch (Exception unused) {
            }
        }
        super.onBackPressed();
    }

    /* JADX WARN: Code duplicated, block: B:63:0x01d2  */
    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        com.applovin.impl.sdk.d.d dVar;
        String str;
        ActivityManager activityManager;
        super.onCreate(bundle);
        if (bundle != null) {
            this.w.set(bundle.getBoolean("instance_impression_tracked"));
        }
        requestWindowFeature(1);
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            String stringExtra = getIntent().getStringExtra("com.applovin.interstitial.wrapper_id");
            if (stringExtra == null || stringExtra.isEmpty()) {
                str = "Wrapper ID is null";
            } else {
                q qVarA = q.a(stringExtra);
                this.b = qVarA;
                if (qVarA == null && lastKnownWrapper != null) {
                    this.b = lastKnownWrapper;
                }
                if (this.b != null) {
                    final com.applovin.impl.sdk.a.g gVarB = this.b.b();
                    this.sdk = this.b.a();
                    this.logger = this.b.a().z();
                    if (((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.cp)).booleanValue()) {
                        this.R = new AppLovinBroadcastManager.Receiver() { // from class: com.applovin.impl.adview.p.1
                            @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
                            public void onReceive(Context context, Intent intent, Map<String, Object> map) {
                                p.this.sdk.t().trackAppKilled(gVarB);
                                p.this.sdk.ai().unregisterReceiver(this);
                            }
                        };
                        this.sdk.ai().registerReceiver(this.R, new IntentFilter(AppKilledService.ACTION_APP_KILLED));
                    }
                    if (gVarB != null) {
                        int iIntValue = ((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.eL)).intValue();
                        if (iIntValue != -1 && (activityManager = (ActivityManager) getSystemService("activity")) != null) {
                            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                            activityManager.getMemoryInfo(memoryInfo);
                            if (memoryInfo.availMem < iIntValue) {
                                exitWithError("Not enough available memory");
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                return;
                            }
                        }
                        this.c = new com.applovin.impl.sdk.d.d(gVarB, this.sdk);
                        if (gVarB.ak()) {
                            this.sdk.ah().a(this);
                        }
                        View viewFindViewById = findViewById(android.R.id.content);
                        if (viewFindViewById != null) {
                            if (gVarB.hasVideoUrl()) {
                                viewFindViewById.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                            } else {
                                viewFindViewById.setBackgroundColor(gVarB.H());
                            }
                        }
                        this.o = System.currentTimeMillis();
                        getWindow().setFlags(16777216, 16777216);
                        int rotation = Utils.getRotation(this);
                        boolean zIsTablet = AppLovinSdkUtils.isTablet(this);
                        int iA = a(rotation, zIsTablet);
                        if (bundle == null) {
                            this.u = iA;
                        } else {
                            this.u = bundle.getInt("original_orientation", iA);
                        }
                        if (gVarB.E()) {
                            if (iA != -1) {
                                this.logger.b("InterActivity", "Locking activity orientation to current orientation: " + iA);
                                b(iA);
                            } else {
                                this.logger.e("InterActivity", "Unable to detect current orientation. Locking to targeted orientation...");
                            }
                            o oVar = new o(this.sdk.W(), AppLovinAdSize.INTERSTITIAL, this);
                            this.a = oVar;
                            oVar.getAdViewController().a(this.c);
                            this.b.a((l) this);
                            this.k = ((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.cD)).booleanValue();
                            com.applovin.impl.sdk.b.b bVar = new com.applovin.impl.sdk.b.b(this, this.sdk);
                            this.K = bVar;
                            bVar.a(new com.applovin.impl.sdk.b.b.a() { // from class: com.applovin.impl.adview.p.12
                                @Override // com.applovin.impl.sdk.b.b.a
                                public void a() {
                                    p.this.continueVideo();
                                    p.this.resumeReportRewardTask();
                                }

                                @Override // com.applovin.impl.sdk.b.b.a
                                public void b() {
                                    p.this.skipVideo();
                                    p.this.resumeReportRewardTask();
                                }
                            });
                            this.Q = new com.applovin.impl.sdk.utils.a() { // from class: com.applovin.impl.adview.p.23
                                @Override // com.applovin.impl.sdk.utils.a, android.app.Application.ActivityLifecycleCallbacks
                                public void onActivityCreated(Activity activity, Bundle bundle2) {
                                    if (p.this.sdk == null || !((Boolean) p.this.sdk.a(com.applovin.impl.sdk.c.b.eA)).booleanValue() || p.this.f) {
                                        return;
                                    }
                                    if (activity.getClass().getName().equals(Utils.retrieveLauncherActivityFullyQualifiedName(p.this.getApplicationContext()))) {
                                        p.this.sdk.Q().a(new com.applovin.impl.sdk.e.y(p.this.sdk, new Runnable() { // from class: com.applovin.impl.adview.p.23.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                com.applovin.impl.sdk.r.i("AppLovinInterstitialActivity", "Dismissing on-screen ad due to app relaunched via launcher.");
                                                p.this.dismiss();
                                            }
                                        }), com.applovin.impl.sdk.e.o.a.MAIN);
                                    }
                                }
                            };
                            this.sdk.ad().a(this.Q);
                        } else {
                            this.logger.b("InterActivity", "Locking activity orientation to targeted orientation...");
                        }
                        b(rotation, zIsTablet);
                        o oVar2 = new o(this.sdk.W(), AppLovinAdSize.INTERSTITIAL, this);
                        this.a = oVar2;
                        oVar2.getAdViewController().a(this.c);
                        this.b.a((l) this);
                        this.k = ((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.cD)).booleanValue();
                        com.applovin.impl.sdk.b.b bVar2 = new com.applovin.impl.sdk.b.b(this, this.sdk);
                        this.K = bVar2;
                        bVar2.a(new com.applovin.impl.sdk.b.b.a() { // from class: com.applovin.impl.adview.p.12
                            @Override // com.applovin.impl.sdk.b.b.a
                            public void a() {
                                p.this.continueVideo();
                                p.this.resumeReportRewardTask();
                            }

                            @Override // com.applovin.impl.sdk.b.b.a
                            public void b() {
                                p.this.skipVideo();
                                p.this.resumeReportRewardTask();
                            }
                        });
                        this.Q = new com.applovin.impl.sdk.utils.a() { // from class: com.applovin.impl.adview.p.23
                            @Override // com.applovin.impl.sdk.utils.a, android.app.Application.ActivityLifecycleCallbacks
                            public void onActivityCreated(Activity activity, Bundle bundle2) {
                                if (p.this.sdk == null || !((Boolean) p.this.sdk.a(com.applovin.impl.sdk.c.b.eA)).booleanValue() || p.this.f) {
                                    return;
                                }
                                if (activity.getClass().getName().equals(Utils.retrieveLauncherActivityFullyQualifiedName(p.this.getApplicationContext()))) {
                                    p.this.sdk.Q().a(new com.applovin.impl.sdk.e.y(p.this.sdk, new Runnable() { // from class: com.applovin.impl.adview.p.23.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            com.applovin.impl.sdk.r.i("AppLovinInterstitialActivity", "Dismissing on-screen ad due to app relaunched via launcher.");
                                            p.this.dismiss();
                                        }
                                    }), com.applovin.impl.sdk.e.o.a.MAIN);
                                }
                            }
                        };
                        this.sdk.ad().a(this.Q);
                    } else {
                        str = "No current ad found.";
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    g();
                    dVar = this.c;
                    if (dVar != null) {
                        dVar.a();
                    }
                    J();
                }
                str = "Wrapper is null; initialized state: " + q.b;
            }
            exitWithError(str);
        } catch (Throwable th) {
            try {
                if (this.logger != null) {
                    this.logger.b("InterActivity", "Encountered error during onCreate.", th);
                }
                exitWithError("An error was encountered during interstitial ad creation.");
            } catch (Throwable th2) {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                throw th2;
            }
        }
        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        g();
        dVar = this.c;
        if (dVar != null) {
            dVar.a();
        }
        J();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    @Override // android.app.Activity
    protected void onDestroy() {
        try {
            if (this.a != null) {
                ViewParent parent = this.a.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(this.a);
                }
                this.a.destroy();
                this.a = null;
            }
            if (this.videoView != null) {
                this.videoView.pause();
                this.videoView.stopPlayback();
            }
            if (this.sdk != null) {
                MediaPlayer mediaPlayer = this.J.get();
                if (mediaPlayer != null) {
                    mediaPlayer.release();
                }
                this.sdk.ad().b(this.Q);
            }
            if (this.countdownManager != null) {
                this.countdownManager.b();
            }
            if (this.B != null) {
                this.B.removeCallbacksAndMessages(null);
            }
            if (this.A != null) {
                this.A.removeCallbacksAndMessages(null);
            }
            if (this.currentAd != null) {
                P();
                c(this.currentAd);
            }
        } catch (Throwable th) {
            try {
                if (this.logger != null) {
                    this.logger.a("InterActivity", "Unable to destroy video view", th);
                }
                if (this.currentAd != null) {
                    P();
                    c(this.currentAd);
                }
            } catch (Throwable th2) {
                if (this.currentAd != null) {
                    P();
                    c(this.currentAd);
                }
                throw th2;
            }
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.logger.b("InterActivity", "App paused...");
        this.p = System.currentTimeMillis();
        if (this.postitialWasDisplayed) {
            M();
        }
        this.K.a();
        pauseReportRewardTask();
        b("javascript:al_onAppPaused();");
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0097 A[PHI: r0
      0x0097: PHI (r0v25 com.applovin.impl.adview.j) = (r0v21 com.applovin.impl.adview.j), (r0v36 com.applovin.impl.adview.j) binds: [B:38:0x0095, B:23:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.app.Activity
    protected void onResume() {
        j jVar;
        try {
            super.onResume();
            this.logger.b("InterActivity", "App resumed...");
            if (!this.m) {
                com.applovin.impl.sdk.d.d dVar = this.c;
                if (dVar != null) {
                    dVar.d(System.currentTimeMillis() - this.p);
                }
                boolean z = false;
                if (!((Boolean) this.sdk.b((com.applovin.impl.sdk.c.d<boolean>) com.applovin.impl.sdk.c.d.v, false)).booleanValue() || this.K.d() || this.postitialWasDisplayed) {
                    if ((this.currentAd instanceof com.applovin.impl.sdk.a.a) && ((com.applovin.impl.sdk.a.a) this.currentAd).m()) {
                        z = true;
                    }
                    if (this.currentAd != null && ((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.ca)).booleanValue() && this.postitialWasDisplayed && (jVar = this.D) != null && !z) {
                        a(0L, jVar);
                    }
                } else {
                    N();
                    y();
                    if (this.currentAd != null && ((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.ca)).booleanValue() && !this.postitialWasDisplayed && this.k && (jVar = this.F) != null) {
                        a(0L, jVar);
                    }
                }
                resumeReportRewardTask();
            } else if (!this.K.d() && !this.postitialWasDisplayed && this.currentAd != null) {
                y();
            }
            b("javascript:al_onAppResumed();");
        } catch (IllegalArgumentException unused) {
            exitWithError("Error was encountered in onResume().");
        }
    }

    @Override // com.applovin.impl.sdk.f.a
    public void onRingerModeChanged(int i) {
        String str;
        if (this.y != com.applovin.impl.sdk.f.a) {
            this.z = true;
        }
        d dVarS = this.a.getAdViewController().s();
        if (dVarS != null) {
            if (!com.applovin.impl.sdk.f.a(i) || com.applovin.impl.sdk.f.a(this.y)) {
                str = i == 2 ? "javascript:al_muteSwitchOff();" : "javascript:al_muteSwitchOn();";
            }
            dVarS.a(str);
        }
        this.y = i;
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("instance_impression_tracked", this.w.get());
        bundle.putInt("original_orientation", this.u);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        String str;
        super.onWindowFocusChanged(z);
        com.applovin.impl.sdk.k kVar = this.sdk;
        if (z) {
            if (kVar != null) {
                this.logger.b("InterActivity", "Window gained focus");
                try {
                    if (com.applovin.impl.sdk.utils.f.c() && ((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.cy)).booleanValue() && a()) {
                        b();
                        this.B.postDelayed(new Runnable() { // from class: com.applovin.impl.adview.p.24
                            @Override // java.lang.Runnable
                            public void run() {
                                p.this.b();
                            }
                        }, 2500L);
                    } else {
                        getWindow().setFlags(1024, 1024);
                    }
                    if (!this.postitialWasDisplayed) {
                        N();
                        resumeReportRewardTask();
                    }
                } catch (Throwable th) {
                    this.logger.b("InterActivity", "Setting window flags failed.", th);
                }
            } else {
                str = "Window gained focus. SDK is null.";
                com.applovin.impl.sdk.r.f("InterActivity", str);
            }
        } else if (kVar != null) {
            this.logger.b("InterActivity", "Window lost focus");
            if (!this.postitialWasDisplayed) {
                M();
                pauseReportRewardTask();
            }
        } else {
            str = "Window lost focus. SDK is null.";
            com.applovin.impl.sdk.r.f("InterActivity", str);
        }
        this.m = false;
        b("javascript:al_onWindowFocusChanged( " + z + " );");
    }

    public void pauseReportRewardTask() {
        com.applovin.impl.sdk.utils.m mVar = this.P;
        if (mVar != null) {
            mVar.b();
        }
    }

    protected void playVideo() {
        d(this.currentAd);
        this.videoView.start();
        this.countdownManager.a();
    }

    public void resumeReportRewardTask() {
        com.applovin.impl.sdk.utils.m mVar = this.P;
        if (mVar != null) {
            mVar.c();
        }
    }

    protected boolean shouldContinueFullLengthVideoCountdown() {
        return (this.d || this.postitialWasDisplayed) ? false : true;
    }

    public void showPostitial() {
        try {
            K();
            if (this.a != null) {
                ViewParent parent = this.a.getParent();
                if ((parent instanceof ViewGroup) && (!((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.eC)).booleanValue() || parent != this.C)) {
                    ((ViewGroup) parent).removeView(this.a);
                }
                FrameLayout frameLayout = ((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.eC)).booleanValue() ? this.C : new FrameLayout(this);
                frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout.setBackgroundColor(this.currentAd.H());
                if (((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.eC)).booleanValue()) {
                    this.a.setVisibility(0);
                } else {
                    frameLayout.addView(this.a);
                }
                if (this.C != null) {
                    if (((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.eC)).booleanValue()) {
                        com.applovin.impl.sdk.utils.b.a(this.C, this.a);
                    } else {
                        this.C.removeAllViewsInLayout();
                    }
                }
                if (n() && this.E != null) {
                    if (this.E.getParent() instanceof ViewGroup) {
                        ((ViewGroup) this.E.getParent()).removeView(this.E);
                    }
                    frameLayout.addView(this.E);
                    this.E.bringToFront();
                }
                if (this.D != null) {
                    ViewParent parent2 = this.D.getParent();
                    if (parent2 instanceof ViewGroup) {
                        ((ViewGroup) parent2).removeView(this.D);
                    }
                    frameLayout.addView(this.D);
                    this.D.bringToFront();
                }
                if (!((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.eC)).booleanValue()) {
                    setContentView(frameLayout);
                }
                if (((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.ez)).booleanValue()) {
                    this.a.setVisibility(4);
                    this.a.setVisibility(0);
                }
                a("javascript:al_onPoststitialShow();", this.currentAd.R());
            }
            if ((this.currentAd instanceof com.applovin.impl.sdk.a.a) && ((com.applovin.impl.sdk.a.a) this.currentAd).m()) {
                this.logger.b("InterActivity", "Skip showing of close button");
            } else if (this.currentAd.u() >= 0) {
                a(Utils.secondsToMillisLong(this.currentAd.u()), this.D);
            } else if (this.currentAd.u() == -2) {
                this.D.setVisibility(0);
            } else {
                a(0L, this.D);
            }
            this.postitialWasDisplayed = true;
        } catch (Throwable th) {
            this.logger.b("InterActivity", "Encountered error while showing postitial. Dismissing...", th);
            dismiss();
        }
    }

    public void skipVideo() {
        this.s = SystemClock.elapsedRealtime() - this.r;
        com.applovin.impl.sdk.d.d dVar = this.c;
        if (dVar != null) {
            dVar.f();
        }
        if (this.currentAd.x()) {
            dismiss();
        } else {
            showPostitial();
        }
    }

    public void toggleMute() {
        boolean z = !L();
        try {
            c(z);
            a(z);
            b(z);
        } catch (Throwable th) {
            this.logger.b("InterActivity", "Unable to set volume to " + z, th);
        }
    }
}
