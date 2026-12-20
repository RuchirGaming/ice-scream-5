package com.bytedance.sdk.openadsdk.core.video.c;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.c;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.d;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.e;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.h;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.y;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: compiled from: BaseVideoController.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class a implements c, d, ai.a {
    private WeakReference<e> D;
    private int E;
    private long L;
    private int N;
    public final WeakReference<Context> a;
    public final i b;
    public long c;
    public long i;
    private h j;
    private final ViewGroup k;
    private com.bytedance.sdk.openadsdk.core.video.d.d o;
    private c.a p;
    private ArrayList<Runnable> s;
    private boolean t;
    private final boolean u;
    private final ai l = new ai(this);
    private long m = 0;
    private long n = 0;
    private long q = 0;
    private long r = 0;
    private boolean v = false;
    private boolean w = false;
    private boolean x = true;
    private boolean y = false;
    private long z = 0;
    private boolean A = false;
    private boolean B = false;
    private boolean C = false;
    protected Map<String, Object> d = null;
    protected long e = 0;
    protected long f = 0;
    protected boolean g = false;
    protected boolean h = false;
    private boolean F = false;
    private boolean G = true;
    private final Runnable H = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.2
        @Override // java.lang.Runnable
        public void run() {
            if (a.this.o != null) {
                a.this.o.e();
            }
        }
    };
    private final Runnable I = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.3
        @Override // java.lang.Runnable
        public void run() {
            if (a.this.p != null) {
                a.this.p.a();
            }
        }
    };
    private final Runnable J = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.4
        @Override // java.lang.Runnable
        public void run() {
            if (a.this.o != null) {
                if (a.this.c <= 0) {
                    a.this.o.e();
                }
                a.this.o.f();
            }
            a.this.l.postDelayed(this, 200L);
        }
    };
    private boolean K = false;
    private final BroadcastReceiver M = new BroadcastReceiver() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.5
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("android.intent.action.SCREEN_OFF".equals(action)) {
                a.this.i();
            } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                a.this.b(context);
            }
        }
    };
    private boolean O = false;

    protected abstract int a();

    protected abstract void a(int i, int i2);

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view, boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(c.InterfaceC0064c interfaceC0064c) {
    }

    protected abstract void b();

    protected abstract void c();

    protected abstract void d();

    protected abstract void e();

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void e(boolean z) {
    }

    protected abstract void f();

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void f(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view) {
    }

    protected abstract void g();

    private void a(Context context) {
        EnumSet enumSetNoneOf = EnumSet.noneOf(com.bytedance.sdk.openadsdk.core.video.nativevideo.b.a.class);
        enumSetNoneOf.add(com.bytedance.sdk.openadsdk.core.video.nativevideo.b.a.hideCloseBtn);
        enumSetNoneOf.add(com.bytedance.sdk.openadsdk.core.video.nativevideo.b.a.hideBackBtn);
        h hVar = new h(context.getApplicationContext(), LayoutInflater.from(context.getApplicationContext()).inflate(y.f(context, "tt_video_play_layout_for_live"), (ViewGroup) null, false), true, enumSetNoneOf, this.b, this);
        this.j = hVar;
        hVar.a(this);
    }

    protected a(Context context, ViewGroup viewGroup, i iVar) {
        this.N = 1;
        this.N = t.c(context);
        this.k = viewGroup;
        this.a = new WeakReference<>(context);
        this.b = iVar;
        a(context);
        this.E = ag.d(this.b.S());
        this.u = Build.VERSION.SDK_INT >= 17;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public boolean a(String str, String str2, int i, int i2, List<String> list, String str3, long j, boolean z) {
        q.b("BaseVideoController", "video local url " + str);
        if (TextUtils.isEmpty(str)) {
            q.e("BaseVideoController", "No video info");
            return false;
        }
        f();
        this.g = !str.startsWith("http");
        this.y = z;
        if (j > 0) {
            this.q = j;
            long j2 = this.r;
            if (j2 > j) {
                j = j2;
            }
            this.r = j;
        }
        h hVar = this.j;
        if (hVar != null) {
            hVar.e();
            this.j.d();
            this.j.c(i, i2);
            this.j.c(this.k);
        }
        if (this.o == null) {
            this.o = new com.bytedance.sdk.openadsdk.core.video.d.d(this.l);
        }
        this.n = 0L;
        try {
            a(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public com.bytedance.sdk.openadsdk.core.video.d.d u() {
        return this.o;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public h v() {
        return this.j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long n() {
        return this.q;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(long j) {
        this.q = j;
        long j2 = this.r;
        if (j2 > j) {
            j = j2;
        }
        this.r = j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void b(boolean z) {
        this.x = z;
        this.j.c(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public boolean t() {
        return this.A;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void b(long j) {
        this.z = j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long s() {
        return this.c;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void c(long j) {
        this.c = j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long o() {
        if (u() == null) {
            return 0L;
        }
        return u().n();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long p() {
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.o;
        if (dVar == null) {
            return 0L;
        }
        return dVar.o() + this.z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void c(boolean z) {
        this.y = z;
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.o;
        if (dVar != null) {
            dVar.a(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long q() {
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.o;
        if (dVar == null) {
            return 0L;
        }
        return dVar.p() + this.z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public boolean w() {
        return this.C;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void d(boolean z) {
        this.C = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public boolean x() {
        return this.F;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void f(boolean z) {
        this.G = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public int r() {
        return com.bytedance.sdk.openadsdk.core.video.e.a.a(this.r, this.c);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(Map<String, Object> map) {
        this.d = map;
    }

    private void a(String str) throws Exception {
        if (this.o != null) {
            com.bytedance.sdk.openadsdk.core.video.a.a aVar = new com.bytedance.sdk.openadsdk.core.video.a.a();
            aVar.a = str;
            i iVar = this.b;
            if (iVar != null) {
                if (iVar.B() != null) {
                    aVar.d = this.b.B().k();
                }
                aVar.b = String.valueOf(ag.d(this.b.S()));
            }
            aVar.c = 1;
            this.o.a(aVar);
        }
        this.m = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.j.d(8);
        this.j.d(0);
        a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.1
            @Override // java.lang.Runnable
            public void run() {
                a.this.m = System.currentTimeMillis();
                a.this.j.c(0);
                if (a.this.o == null || a.this.q != 0) {
                    if (a.this.o != null) {
                        a.this.o.a(true, a.this.q, !a.this.y);
                    }
                } else {
                    a.this.o.a(true, 0L, !a.this.y);
                }
                if (a.this.l != null) {
                    a.this.l.postDelayed(a.this.H, 100L);
                }
                a.this.E();
            }
        });
    }

    private void D() {
        int iT;
        int iA = a();
        if (iA == 2 || iA == 1) {
            iT = n.h().t() * 1000;
        } else {
            iT = iA == 3 ? n.h().f(String.valueOf(this.E)) : 5;
        }
        this.l.removeCallbacks(this.I);
        this.l.postDelayed(this.I, iT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        F();
        this.l.postDelayed(this.J, 800L);
    }

    private void F() {
        this.l.removeCallbacks(this.J);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(e eVar) {
        this.D = new WeakReference<>(eVar);
    }

    private void b(int i) {
        if (G() && this.j != null) {
            this.l.removeCallbacks(this.I);
            this.j.w();
            long jCurrentTimeMillis = System.currentTimeMillis() - this.m;
            this.n = jCurrentTimeMillis;
            c.a aVar = this.p;
            if (aVar != null) {
                aVar.a(jCurrentTimeMillis, com.bytedance.sdk.openadsdk.core.video.e.a.a(this.q, this.c));
            }
            if (ag.c(this.b)) {
                this.j.a(this.b, this.a, true);
            }
            if (!this.w) {
                b();
                this.w = true;
                long j = this.c;
                a(j, j);
                long j2 = this.c;
                this.q = j2;
                this.r = j2;
            }
            this.C = true;
        }
    }

    private boolean G() {
        WeakReference<Context> weakReference = this.a;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    private void a(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (this.j.k() && this.t) {
            runnable.run();
        } else {
            b(runnable);
        }
    }

    private void b(Runnable runnable) {
        if (this.s == null) {
            this.s = new ArrayList<>();
        }
        this.s.add(runnable);
    }

    private void H() {
        ArrayList<Runnable> arrayList = this.s;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it = new ArrayList(this.s).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.s.clear();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(c.a aVar) {
        this.p = aVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void i() {
        this.i = p();
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.o;
        if (dVar != null) {
            dVar.b();
        }
        if (this.w || !this.v) {
            return;
        }
        c();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void k() {
        h hVar = this.j;
        if (hVar != null) {
            hVar.e();
            this.j.q();
            this.j.u();
        }
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.o;
        if (dVar != null) {
            dVar.a(false, this.q, !this.y);
            E();
        }
        if (this.w || !this.v) {
            return;
        }
        d();
    }

    public void y() {
        if (this.w || !this.v) {
            return;
        }
        d();
    }

    public void d(long j) {
        this.q = j;
        long j2 = this.r;
        if (j2 > j) {
            j = j2;
        }
        this.r = j;
        h hVar = this.j;
        if (hVar != null) {
            hVar.e();
        }
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.o;
        if (dVar != null) {
            dVar.a(true, this.q, !this.y);
            E();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void l() {
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.o;
        if (dVar != null) {
            dVar.c();
            this.o = null;
        }
        h hVar = this.j;
        if (hVar != null) {
            hVar.g();
        }
        ai aiVar = this.l;
        if (aiVar != null) {
            aiVar.removeCallbacks(this.I);
            this.l.removeCallbacks(this.H);
            this.l.removeCallbacksAndMessages(null);
            F();
        }
        this.p = null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(boolean z) {
        l();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void m() {
        l();
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ai.a
    public void a(Message message) {
        WeakReference<Context> weakReference;
        if (this.j == null || message == null || (weakReference = this.a) == null || weakReference.get() == null) {
            return;
        }
        int i = message.what;
        if (i == 108) {
            if (!(message.obj instanceof Long) || ((Long) message.obj).longValue() <= 0) {
                return;
            }
            this.c = ((Long) message.obj).longValue();
        }
        if (i == 109) {
            if (message.obj instanceof Long) {
                long jLongValue = ((Long) message.obj).longValue();
                this.q = jLongValue;
                long j = this.r;
                if (j > jLongValue) {
                    jLongValue = j;
                }
                this.r = jLongValue;
                a(this.q, this.c);
                return;
            }
            return;
        }
        if (i == 308) {
            a(StatusLine.HTTP_PERM_REDIRECT, 0);
            return;
        }
        if (i == 311) {
            if (J()) {
                i iVar = this.b;
                if (iVar != null && iVar.j() == 0) {
                    N();
                    return;
                } else {
                    M();
                    return;
                }
            }
            K();
            return;
        }
        if (i == 314) {
            this.e = SystemClock.elapsedRealtime();
            return;
        }
        switch (i) {
            case IronSourceConstants.OFFERWALL_AVAILABLE /* 302 */:
                b(message.what);
                break;
            case 303:
                a(message.arg1, message.arg2);
                this.l.removeCallbacks(this.I);
                h hVar = this.j;
                if (hVar != null) {
                    hVar.w();
                }
                c.a aVar = this.p;
                if (aVar != null) {
                    aVar.b(this.n, com.bytedance.sdk.openadsdk.core.video.e.a.a(this.q, this.c));
                }
                break;
            case 304:
                int i2 = message.arg1;
                h hVar2 = this.j;
                if (hVar2 != null) {
                    if (i2 == 3 || i2 == 702) {
                        this.j.w();
                        this.l.removeCallbacks(this.I);
                        this.F = false;
                    } else if (i2 == 701) {
                        hVar2.t();
                        D();
                        this.F = true;
                    }
                }
                if (this.u && i2 == 3 && !this.v) {
                    this.f = SystemClock.elapsedRealtime() - this.e;
                    e();
                    I();
                    this.v = true;
                    this.h = true;
                    break;
                }
                break;
            case IronSourceConstants.OFFERWALL_OPENED /* 305 */:
                ai aiVar = this.l;
                if (aiVar != null) {
                    aiVar.removeCallbacks(this.I);
                }
                if (!this.u && !this.v) {
                    this.f = SystemClock.elapsedRealtime() - this.e;
                    g();
                    this.v = true;
                }
                h hVar3 = this.j;
                if (hVar3 != null) {
                    hVar3.w();
                }
                break;
            case 306:
                this.l.removeCallbacks(this.I);
                h hVar4 = this.j;
                if (hVar4 != null) {
                    hVar4.w();
                }
                break;
        }
    }

    private void I() {
        i iVar = this.b;
        if (iVar != null) {
            n.g().a(com.bytedance.sdk.openadsdk.m.e.a(iVar.L(), true, this.b));
        }
    }

    private boolean J() {
        i iVar = this.b;
        return iVar == null || iVar.ae() == 100.0f;
    }

    private void K() {
        try {
            if (O() != null && this.o != null && this.o.a() != null && this.k != null) {
                MediaPlayer mediaPlayerA = this.o.a();
                int width = this.k.getWidth();
                int height = this.k.getHeight();
                float videoWidth = mediaPlayerA.getVideoWidth();
                float videoHeight = mediaPlayerA.getVideoHeight();
                float f = width;
                float f2 = height;
                if (videoWidth / (f * 1.0f) <= videoHeight / (f2 * 1.0f)) {
                    f = videoWidth * (f2 / (videoHeight * 1.0f));
                } else {
                    f2 = (f / (videoWidth * 1.0f)) * videoHeight;
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) f, (int) f2);
                layoutParams.addRule(13);
                if (O() instanceof TextureView) {
                    ((TextureView) O()).setLayoutParams(layoutParams);
                } else if (O() instanceof SurfaceView) {
                    ((SurfaceView) O()).setLayoutParams(layoutParams);
                }
            }
        } catch (Throwable th) {
            q.c("changeVideoSize", "changeVideoSizeSupportInteraction error", th);
        }
    }

    private boolean L() throws Throwable {
        com.bytedance.sdk.openadsdk.core.video.d.d dVar;
        i iVar;
        WeakReference<Context> weakReference = this.a;
        return weakReference == null || weakReference.get() == null || O() == null || (dVar = this.o) == null || dVar.a() == null || (iVar = this.b) == null || iVar.z() != null || this.b.l() == 1;
    }

    private void M() {
        try {
            q.c("changeVideoSize", "changeVideoSize start.......mMaterialMeta.getAdSlot()=" + this.b.n());
            if (L()) {
                return;
            }
            q.c("changeVideoSize", "changeVideoSize start check condition complete ... go ..");
            int[] iArrB = ah.b(n.a());
            MediaPlayer mediaPlayerA = this.o.a();
            boolean z = false;
            boolean z2 = this.b.ad() == 1;
            float f = iArrB[0];
            float f2 = iArrB[1];
            float videoWidth = mediaPlayerA.getVideoWidth();
            float videoHeight = mediaPlayerA.getVideoHeight();
            if (z2) {
                if (videoWidth > videoHeight) {
                    q.b("changeVideoSize", "Horizontal screen rotation and vertical screen independent adaptation.....");
                    a(f, f2, videoWidth, videoHeight, true);
                    return;
                }
            } else if (videoWidth < videoHeight) {
                q.b("changeVideoSize", "Vertical screen rotation and horizontal screen independent adaptation.....");
                a(f, f2, videoWidth, videoHeight, false);
                return;
            }
            float f3 = videoWidth / videoHeight;
            float f4 = f / f2;
            q.b("changeVideoSize", "screenHeight=" + f2 + ",screenWidth=" + f);
            q.b("changeVideoSize", "videoHeight=" + videoHeight + ",videoWidth=" + videoWidth);
            q.b("changeVideoSize", "Video aspect ratio,videoScale=" + f3 + ", Screen aspect ratio, screenScale=" + f4 + ",VERTICAL_SCALE(9:16)=0.5625,HORIZONTAL_SCALE(16:9) =1.7777778");
            if (z2) {
                if (f4 < 0.5625f && f3 == 0.5625f) {
                    videoWidth = (9.0f * f2) / 16.0f;
                    videoHeight = f2;
                    z = true;
                }
            } else if (f4 > 1.7777778f && f3 == 1.7777778f) {
                videoHeight = (9.0f * f) / 16.0f;
                videoWidth = f;
                z = true;
            }
            q.c("changeVideoSize", "适配后宽高：videoHeight=" + videoHeight + ",videoWidth=" + videoWidth);
            if (z) {
                f = videoWidth;
                f2 = videoHeight;
            } else {
                q.c("changeVideoSize", " The screen ratio is the same as the video ratio, and other situations are played according to the screen width and height，videoHeight=" + f2 + "，videoWidth=" + f);
            }
            int i = (int) f;
            int i2 = (int) f2;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i2);
            layoutParams.addRule(13);
            if (O() != null) {
                if (O() instanceof TextureView) {
                    ((TextureView) O()).setLayoutParams(layoutParams);
                } else if (O() instanceof SurfaceView) {
                    ((SurfaceView) O()).setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.k.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = i2;
                    layoutParams2.width = i;
                    this.k.setLayoutParams(layoutParams2);
                }
            }
            q.b("changeVideoSize", "changeVideoSize .... complete ... end !!!");
        } catch (Throwable th) {
            q.c("changeVideoSize", "changeSize error", th);
        }
    }

    private void N() {
        try {
            if (this.a != null && this.a.get() != null && O() != null && this.o != null && this.o.a() != null && this.b != null) {
                boolean z = this.b.ad() == 1;
                int[] iArrB = ah.b(n.a());
                float f = iArrB[0];
                float f2 = iArrB[1];
                MediaPlayer mediaPlayerA = this.o.a();
                a(f, f2, mediaPlayerA.getVideoWidth(), mediaPlayerA.getVideoHeight(), z);
                q.b("changeVideoSize", "changeSize=end");
            }
        } catch (Throwable th) {
            q.a("changeVideoSize", "changeSize error", th);
        }
    }

    private void a(float f, float f2, float f3, float f4, boolean z) {
        RelativeLayout.LayoutParams layoutParams;
        try {
            q.b("changeVideoSize", "screenWidth=" + f + ",screenHeight=" + f2);
            q.b("changeVideoSize", "videoHeight=" + f4 + ",videoWidth=" + f3);
            if (f3 <= 0.0f || f4 <= 0.0f) {
                f3 = this.b.B().c();
                f4 = this.b.B().b();
            }
            if (f4 > 0.0f && f3 > 0.0f) {
                if (z) {
                    if (f3 < f4) {
                        return;
                    }
                    q.b("changeVideoSize", "Calculate the magnification value according to the video width in portrait mode");
                    layoutParams = new RelativeLayout.LayoutParams((int) f, (int) ((f4 * f) / f3));
                    layoutParams.addRule(13);
                } else {
                    if (f3 > f4) {
                        return;
                    }
                    q.b("changeVideoSize", "Calculate the magnification value according to the video height in landscape mode");
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) ((f3 * f2) / f4), (int) f2);
                    layoutParams2.addRule(13);
                    layoutParams = layoutParams2;
                }
                if (O() != null) {
                    if (O() instanceof TextureView) {
                        ((TextureView) O()).setLayoutParams(layoutParams);
                    } else if (O() instanceof SurfaceView) {
                        ((SurfaceView) O()).setLayoutParams(layoutParams);
                    }
                }
            }
        } catch (Throwable th) {
            q.a("changeVideoSize", "changeSize error", th);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view) {
        if (this.o == null || !G()) {
            return;
        }
        if (this.o.g()) {
            i();
            this.j.b(true, false);
            this.j.c();
            return;
        }
        if (!this.o.i()) {
            h hVar = this.j;
            if (hVar != null) {
                hVar.c(this.k);
            }
            d(this.q);
            h hVar2 = this.j;
            if (hVar2 != null) {
                hVar2.b(false, false);
                return;
            }
            return;
        }
        k();
        h hVar3 = this.j;
        if (hVar3 != null) {
            hVar3.b(false, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, int i) {
        if (this.o == null) {
            return;
        }
        E();
        a(this.L, c(i));
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void b(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, int i) {
        if (this.o != null) {
            F();
        }
        h hVar = this.j;
        if (hVar != null) {
            hVar.c();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, int i, boolean z) {
        if (G()) {
            long jL = (long) (((((long) i) * this.c) * 1.0f) / y.l(this.a.get(), "tt_video_progress_max"));
            if (this.c > 0) {
                this.L = (int) jL;
            } else {
                this.L = 0L;
            }
            h hVar = this.j;
            if (hVar != null) {
                hVar.a(this.L);
            }
        }
    }

    private void a(long j, long j2) {
        this.q = j;
        this.c = j2;
        this.j.a(j, j2);
        this.j.a(com.bytedance.sdk.openadsdk.core.video.e.a.a(j, j2));
        try {
            if (this.p != null) {
                this.p.a(j, j2);
            }
        } catch (Throwable th) {
            q.c("BaseVideoController", "onProgressUpdate error: ", th);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void b(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view) {
        b(bVar, view, false, false);
    }

    public void b(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view, boolean z, boolean z2) {
        if (G()) {
            g(!this.K);
            if (!(this.a.get() instanceof Activity)) {
                q.b("BaseVideoController", "context is not activity, not support this function.");
                return;
            }
            if (this.K) {
                a(z ? 8 : 0);
                h hVar = this.j;
                if (hVar != null) {
                    hVar.a(this.k);
                    this.j.b(false);
                }
            } else {
                a(1);
                h hVar2 = this.j;
                if (hVar2 != null) {
                    hVar2.b(this.k);
                    this.j.b(false);
                }
            }
            WeakReference<e> weakReference = this.D;
            e eVar = weakReference != null ? weakReference.get() : null;
            if (eVar != null) {
                eVar.a(this.K);
            }
        }
    }

    public void a(int i) {
        if (G()) {
            boolean z = i == 0 || i == 8;
            Context context = this.a.get();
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
    public void c(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view) {
        h hVar = this.j;
        if (hVar != null) {
            hVar.g();
        }
        a(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view, boolean z, boolean z2) {
        if (this.x) {
            i();
        }
        if (z && !this.x && !z()) {
            this.j.b(!A(), false);
            this.j.a(z2, true, false);
        }
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.o;
        if (dVar != null && dVar.g()) {
            this.j.c();
            this.j.b();
        } else {
            this.j.c();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void d(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view) {
        if (this.K) {
            g(false);
            h hVar = this.j;
            if (hVar != null) {
                hVar.b(this.k);
            }
            a(1);
            return;
        }
        a(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void e(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view) {
        a(bVar, view, false);
    }

    private void g(boolean z) {
        this.K = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, SurfaceHolder surfaceHolder) {
        this.t = true;
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.o;
        if (dVar == null) {
            return;
        }
        dVar.a(surfaceHolder);
        H();
    }

    private com.bytedance.sdk.openadsdk.core.video.renderview.b O() {
        h hVar;
        WeakReference<Context> weakReference = this.a;
        if (weakReference == null || weakReference.get() == null || (hVar = this.j) == null) {
            return null;
        }
        return hVar.o();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void b(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, SurfaceHolder surfaceHolder) {
        this.t = false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, SurfaceTexture surfaceTexture) {
        this.t = true;
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.o;
        if (dVar == null) {
            return;
        }
        dVar.a(surfaceTexture);
        H();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void b(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, SurfaceTexture surfaceTexture) {
        this.t = false;
    }

    public boolean z() {
        return this.o.l();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void h() {
        h hVar = this.j;
        if (hVar != null) {
            hVar.b();
            this.j.e();
        }
        h hVar2 = this.j;
        if (hVar2 != null) {
            hVar2.u();
        }
        d(-1L);
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.o;
        if (dVar != null) {
            dVar.m();
        }
    }

    public boolean A() {
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.o;
        return dVar != null && dVar.g();
    }

    private void a(long j, boolean z) {
        if (this.o == null) {
            return;
        }
        if (z) {
            P();
        }
        this.o.a(j);
    }

    private boolean c(int i) {
        return this.j.b(i);
    }

    private void P() {
        h hVar = this.j;
        if (hVar != null) {
            hVar.c(0);
            this.j.a(false, false);
            this.j.b(false);
            this.j.b();
            this.j.d();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.c.a$6, reason: invalid class name */
    /* JADX INFO: compiled from: BaseVideoController.java */
    static /* synthetic */ class AnonymousClass6 {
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
        int i = AnonymousClass6.a[aVar.ordinal()];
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
            this.A = false;
            this.B = true;
        }
    }

    private boolean d(int i) {
        i iVar;
        int iC = t.c(n.a());
        if (iC != 4 && iC != 0) {
            i();
            this.A = true;
            this.B = false;
            h hVar = this.j;
            if (hVar != null && (iVar = this.b) != null) {
                return hVar.a(i, iVar.B(), true);
            }
        } else if (iC == 4) {
            this.A = false;
            h hVar2 = this.j;
            if (hVar2 != null) {
                hVar2.q();
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Context context) {
        int iC;
        if (G() && this.N != (iC = t.c(context))) {
            if (!this.B) {
                d(2);
            }
            this.N = iC;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void j() {
        com.bytedance.sdk.openadsdk.core.video.d.d dVar = this.o;
        if (dVar != null) {
            dVar.d();
        }
    }

    protected Map<String, Object> B() {
        HashMap map = new HashMap();
        Map<String, Object> map2 = this.d;
        if (map2 != null) {
            for (Map.Entry<String, Object> entry : map2.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        Map<String, Object> mapA = ag.a(this.f, this.b, u());
        if (mapA != null) {
            for (Map.Entry<String, Object> entry2 : mapA.entrySet()) {
                map.put(entry2.getKey(), entry2.getValue());
            }
        }
        return map;
    }

    protected Map<String, Object> C() {
        HashMap map = new HashMap();
        Map<String, Object> mapA = ag.a(this.b, o(), u());
        if (mapA != null) {
            for (Map.Entry<String, Object> entry : mapA.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        Map<String, Object> map2 = this.d;
        if (map2 != null) {
            for (Map.Entry<String, Object> entry2 : map2.entrySet()) {
                map.put(entry2.getKey(), entry2.getValue());
            }
        }
        return map;
    }
}
