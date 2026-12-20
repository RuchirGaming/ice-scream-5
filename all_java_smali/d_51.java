package com.bytedance.sdk.openadsdk.core.video.d;

import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.q;
import com.google.android.exoplayer2.util.MimeTypes;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.Constants;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: compiled from: SSMediaPlayerWrapper.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class d implements c.a, c.b, c.InterfaceC0062c, c.d, c.e, c.f, c.g, ai.a {
    private static boolean m = false;
    private static final SparseIntArray o = new SparseIntArray();
    private c a;
    private boolean b;
    private boolean c;
    private boolean d;
    private boolean e;
    private int f;
    private long g;
    private final Handler h;
    private Handler i;
    private ArrayList<Runnable> j;
    private int k;
    private int l;
    private String n;
    private boolean p;
    private final Object q;
    private StringBuilder r;
    private boolean s;
    private long t;
    private long u;
    private long v;
    private long w;
    private boolean x;

    public d(Handler handler) {
        this(handler, -1);
    }

    public d(Handler handler, int i) {
        this.a = null;
        this.b = false;
        this.c = false;
        this.f = 201;
        this.g = -1L;
        this.k = 0;
        this.n = "0";
        this.q = new Object();
        this.r = null;
        this.s = false;
        this.t = 0L;
        this.u = 0L;
        this.v = 0L;
        this.w = 0L;
        this.x = false;
        this.k = 0;
        this.i = handler;
        HandlerThread handlerThread = new HandlerThread("tt_pangle_thread__VideoManager");
        handlerThread.start();
        this.h = new ai(handlerThread.getLooper(), this);
        this.x = Build.VERSION.SDK_INT >= 17;
        q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        if (this.a == null) {
            q.b("SSMediaPlayeWrapper", "SSMediaPlayerWrapper use System Mediaplayer");
            b bVar = new b();
            this.a = bVar;
            this.n = "0";
            bVar.a((c.e) this);
            this.a.a((c.b) this);
            this.a.a((c.InterfaceC0062c) this);
            this.a.a((c.a) this);
            this.a.a((c.f) this);
            this.a.a((c.d) this);
            this.a.a((c.g) this);
            try {
                this.a.b(this.b);
            } catch (Throwable th) {
                q.a("SSMediaPlayeWrapper", "setLooping error: ", th);
            }
            this.c = false;
        }
    }

    public MediaPlayer a() throws Throwable {
        c cVar = this.a;
        if (cVar != null) {
            return ((b) cVar).e();
        }
        return null;
    }

    public void a(boolean z, long j, boolean z2) {
        q.b("tag_video_play", "[video] MediaPlayerProxy#start firstSeekToPosition=" + j + ",firstPlay :" + z + ",isPauseOtherMusicVolume=" + z2);
        this.p = false;
        if (!z2) {
            if (this.a != null) {
                a(true);
            }
        } else if (this.a != null) {
            a(false);
        }
        if (z) {
            r();
            this.g = j;
            return;
        }
        C();
        c cVar = this.a;
        if (cVar != null) {
            try {
                if (j <= cVar.i()) {
                    j = this.a.i();
                }
                this.g = j;
            } catch (Throwable th) {
                q.b("tag_video_play", "[video] MediaPlayerProxy#start  error: getCurrentPosition :" + th.toString());
            }
        }
        b(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.d.d.1
            @Override // java.lang.Runnable
            public void run() {
                d.this.h.sendEmptyMessageDelayed(100, 0L);
                q.b("tag_video_play", "[video] MediaPlayerProxy#start not first play ! sendMsg --> OP_START , video start to play !");
            }
        });
    }

    public void b() {
        this.h.removeMessages(100);
        this.p = true;
        this.h.sendEmptyMessage(101);
        D();
    }

    public void c() {
        this.f = 203;
        D();
        z();
        if (this.h != null) {
            try {
                b("release");
                this.h.removeCallbacksAndMessages(null);
                if (this.a != null) {
                    this.e = true;
                    this.h.sendEmptyMessage(103);
                }
            } catch (Throwable th) {
                t();
                q.a("SSMediaPlayeWrapper", "release error: ", th);
            }
        }
    }

    private void r() {
        q.b("tag_video_play", "[video] MediaPlayerProxy#start first play prepare invoke !");
        b(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.d.d.2
            @Override // java.lang.Runnable
            public void run() {
                if (d.this.h != null) {
                    d.this.h.sendEmptyMessage(104);
                    q.b("tag_video_play", "[video] MediaPlayerProxy#start first play prepare invoke ! sendMsg --> OP_PREPARE_ASYNC");
                }
            }
        });
    }

    public void d() {
        b(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.d.d.3
            @Override // java.lang.Runnable
            public void run() {
                if (d.this.h != null) {
                    d.this.h.sendEmptyMessage(105);
                }
            }
        });
    }

    public void a(final long j) {
        D();
        int i = this.f;
        if (i == 207 || i == 206 || i == 209) {
            b(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.d.d.4
                @Override // java.lang.Runnable
                public void run() {
                    if (d.this.h != null) {
                        d.this.h.obtainMessage(106, Long.valueOf(j)).sendToTarget();
                    }
                }
            });
        }
    }

    public void a(final SurfaceTexture surfaceTexture) {
        b(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.d.d.5
            @Override // java.lang.Runnable
            public void run() {
                d.this.q();
                if (d.this.h != null) {
                    d.this.h.obtainMessage(111, surfaceTexture).sendToTarget();
                }
            }
        });
    }

    public void a(final SurfaceHolder surfaceHolder) {
        b(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.d.d.6
            @Override // java.lang.Runnable
            public void run() {
                d.this.q();
                if (d.this.h != null) {
                    d.this.h.obtainMessage(110, surfaceHolder).sendToTarget();
                }
            }
        });
    }

    public void e() {
        Handler handler = this.h;
        if (handler != null) {
            handler.obtainMessage(108).sendToTarget();
        }
    }

    public void f() {
        Handler handler = this.h;
        if (handler != null) {
            handler.obtainMessage(109).sendToTarget();
        }
    }

    public void a(final com.bytedance.sdk.openadsdk.core.video.a.a aVar) {
        b(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.d.d.7
            @Override // java.lang.Runnable
            public void run() {
                d.this.q();
                if (d.this.h != null) {
                    d.this.h.obtainMessage(107, aVar).sendToTarget();
                }
            }
        });
    }

    public boolean g() {
        return (this.f == 206 || this.h.hasMessages(100)) && !this.p;
    }

    public boolean h() {
        return k() || g() || i();
    }

    public boolean i() {
        return (this.f == 207 || this.p) && !this.h.hasMessages(100);
    }

    public boolean j() {
        return this.f == 203;
    }

    public boolean k() {
        return this.f == 205;
    }

    public boolean l() {
        return this.f == 209;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:147:0x02a6  */
    @Override // com.bytedance.sdk.openadsdk.utils.ai.a
    public void a(Message message) {
        boolean z;
        long jI;
        int i = message.what;
        q.b("tag_video_play", "[video]  execute , mCurrentState = ");
        if (this.a != null) {
            long j = 0;
            switch (message.what) {
                case 100:
                    int i2 = this.f;
                    if (i2 == 205 || i2 == 206 || i2 == 207 || i2 == 209) {
                        try {
                            this.a.f();
                            q.b("tag_video_play", "[video] OP_START execute , mMediaPlayer real start !");
                            this.f = 206;
                            if (this.g >= 0) {
                                this.a.a(this.g);
                                this.g = -1L;
                            }
                            if (this.i != null) {
                                this.i.removeMessages(312);
                                this.i.sendEmptyMessage(313);
                            }
                        } catch (Throwable th) {
                            q.a("tag_video_play", "OP_START error: ", th);
                        }
                        z = false;
                    } else {
                        z = true;
                    }
                    break;
                case 101:
                    int i3 = this.f;
                    if (i3 == 206 || i3 == 207 || i3 == 209) {
                        try {
                            this.a.h();
                            this.f = 207;
                            try {
                                this.p = false;
                            } catch (Throwable th2) {
                                th = th2;
                                q.a("NativeVideoController", "OP_PAUSE error: ", th);
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        z = false;
                    } else {
                        z = true;
                    }
                    break;
                case 102:
                    try {
                        this.a.l();
                        q.b("tag_video_play", "[video] OP_RELEASE execute , releaseMediaplayer !");
                        this.f = 201;
                    } catch (Throwable th4) {
                        q.a("SSMediaPlayeWrapper", "OP_RESET error: ", th4);
                    }
                    z = false;
                    break;
                case 103:
                    try {
                        s();
                        q.b("tag_video_play", "[video] OP_RELEASE execute , releaseMediaplayer !");
                    } catch (Throwable th5) {
                        q.c("NativeVideoController", "OP_RELEASE error: ", th5);
                    }
                    this.e = false;
                    a(309, (Object) null);
                    this.f = 203;
                    this.a = null;
                    y();
                    z = false;
                    break;
                case 104:
                    int i4 = this.f;
                    if (i4 == 202 || i4 == 208) {
                        try {
                            ((b) this.a).e().prepareAsync();
                            q.b("tag_video_play", "[video] OP_PREPARE_ASYNC execute , mMediaPlayer real prepareAsync !");
                            if (this.i != null) {
                                this.i.sendEmptyMessageDelayed(312, 10000L);
                            }
                        } catch (Throwable th6) {
                            q.c("NativeVideoController", "OP_PREPARE_ASYNC error: ", th6);
                        }
                        z = false;
                    } else {
                        z = true;
                    }
                    break;
                case 105:
                    int i5 = this.f;
                    if (i5 == 205 || i5 == 206 || i5 == 208 || i5 == 207 || i5 == 209) {
                        try {
                            this.a.g();
                            this.f = 208;
                        } catch (Throwable th7) {
                            q.a("SSMediaPlayeWrapper", "OP_STOP error: ", th7);
                        }
                        z = false;
                    } else {
                        z = true;
                    }
                    break;
                case 106:
                    int i6 = this.f;
                    if (i6 == 206 || i6 == 207 || i6 == 209) {
                        try {
                            this.a.a(((Long) message.obj).longValue());
                        } catch (Throwable th8) {
                            q.a("SSMediaPlayeWrapper", "OP_SEEKTO error: ", th8);
                        }
                        z = false;
                    } else {
                        z = true;
                    }
                    break;
                case 107:
                    int i7 = this.f;
                    if (i7 == 201 || i7 == 203) {
                        try {
                            com.bytedance.sdk.openadsdk.core.video.a.a aVar = (com.bytedance.sdk.openadsdk.core.video.a.a) message.obj;
                            String str = aVar.a;
                            if (!TextUtils.isEmpty(str)) {
                                if (str.startsWith("/") || aVar.c == 1) {
                                    if (com.bytedance.sdk.openadsdk.multipro.b.b() && str.startsWith("/")) {
                                        a(str);
                                    } else {
                                        this.a.a(str);
                                    }
                                } else {
                                    com.bytedance.sdk.openadsdk.k.f.b bVarB = new com.bytedance.sdk.openadsdk.k.f.b().a(aVar.a).b(aVar.d);
                                    if (Build.VERSION.SDK_INT >= 23 && str.startsWith("http")) {
                                        this.a.a(str, aVar.d);
                                    } else {
                                        String strB = com.bytedance.sdk.openadsdk.k.f.a.a().b(bVarB);
                                        q.e("cache009", "Use Video Cache-OP_SET_DATASOURCE-proxyurl=" + strB);
                                        if (strB != null && com.bytedance.sdk.openadsdk.multipro.b.b() && strB.startsWith(Constants.ParametersKeys.FILE)) {
                                            Uri uri = Uri.parse(strB);
                                            q.e("cache010", "use uri parse =" + uri.getPath());
                                            a(uri.getPath());
                                        } else {
                                            this.a.a(strB);
                                        }
                                    }
                                }
                                this.f = 202;
                                if (this.i != null) {
                                    this.i.obtainMessage(314).sendToTarget();
                                }
                                break;
                            }
                        } catch (Throwable th9) {
                            q.a("SSMediaPlayeWrapper", "OP_SET_DATASOURCE error: ", th9);
                        }
                        z = false;
                    } else {
                        z = true;
                    }
                    break;
                case 108:
                    int i8 = this.f;
                    if (i8 == 206 || i8 == 207) {
                        try {
                            j = this.a.j();
                        } catch (Throwable th10) {
                            q.a("SSMediaPlayeWrapper", "OP_REQUEST_DURATION error: ", th10);
                        }
                    }
                    a(108, Long.valueOf(j));
                    z = false;
                    break;
                case 109:
                    int i9 = this.f;
                    if (i9 == 206 || i9 == 207) {
                        try {
                            jI = this.a.i();
                        } catch (Throwable th11) {
                            q.a("SSMediaPlayeWrapper", "OP_REQUEST_CUR_POSITION error: ", th11);
                            jI = 0;
                        }
                    } else {
                        jI = 0;
                    }
                    if (jI > 0) {
                        a(109, Long.valueOf(jI));
                    }
                    z = false;
                    break;
                case 110:
                    try {
                        this.a.a((SurfaceHolder) message.obj);
                        if (this.k == 2) {
                            this.a.a(n.a(), 10);
                        }
                        this.a.a(true);
                    } catch (Throwable th12) {
                        q.a("SSMediaPlayeWrapper", "OP_SET_DISPLAY error: ", th12);
                    }
                    z = false;
                    break;
                case 111:
                    try {
                        if (Build.VERSION.SDK_INT >= 14) {
                            this.a.a(new Surface((SurfaceTexture) message.obj));
                        }
                        this.a.a(true);
                        this.a.a(n.a(), 10);
                        x();
                    } catch (Throwable th13) {
                        q.a("SSMediaPlayeWrapper", "OP_SET_SURFACE error: ", th13);
                    }
                    z = false;
                    break;
                default:
                    z = false;
                    break;
            }
        }
        z = false;
        if (z) {
            this.f = 200;
            if (this.c) {
                return;
            }
            a(StatusLine.HTTP_PERM_REDIRECT, Integer.valueOf(i));
            this.c = true;
        }
    }

    private void a(String str) throws Throwable {
        FileInputStream fileInputStream = new FileInputStream(str);
        this.a.a(fileInputStream.getFD());
        fileInputStream.close();
    }

    private void s() {
        c cVar = this.a;
        if (cVar == null) {
            return;
        }
        try {
            cVar.l();
        } catch (Throwable th) {
            q.a("SSMediaPlayeWrapper", "releaseMediaplayer error1: ", th);
        }
        this.a.a((c.b) null);
        this.a.a((c.g) null);
        this.a.a((c.a) null);
        this.a.a((c.d) null);
        this.a.a((c.InterfaceC0062c) null);
        this.a.a((c.e) null);
        this.a.a((c.f) null);
        try {
            this.a.k();
        } catch (Throwable th2) {
            q.a("SSMediaPlayeWrapper", "releaseMediaplayer error2: ", th2);
        }
    }

    private void t() {
        Handler handler = this.h;
        if (handler == null || handler.getLooper() == null) {
            return;
        }
        try {
            q.b("SSMediaPlayeWrapper", "onDestory............");
            this.h.getLooper().quit();
        } catch (Throwable th) {
            q.a("SSMediaPlayeWrapper", "onDestroy error: ", th);
        }
    }

    private void a(int i, Object obj) {
        if (i == 309) {
            B();
        }
        Handler handler = this.i;
        if (handler != null) {
            handler.obtainMessage(i, obj).sendToTarget();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.d.c.a
    public void a(c cVar, int i) {
        Handler handler;
        if (this.a == cVar && (handler = this.i) != null) {
            handler.obtainMessage(301, Integer.valueOf(i)).sendToTarget();
        }
    }

    private void u() {
        Integer numValueOf = Integer.valueOf(o.get(this.k));
        if (numValueOf == null) {
            o.put(this.k, 1);
        } else {
            o.put(this.k, Integer.valueOf(numValueOf.intValue() + 1).intValue());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.d.c.b
    public void a(c cVar) {
        this.f = !this.b ? 209 : 206;
        o.delete(this.k);
        Handler handler = this.i;
        if (handler != null) {
            handler.obtainMessage(IronSourceConstants.OFFERWALL_AVAILABLE).sendToTarget();
        }
        b("completion");
        D();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.d.c.InterfaceC0062c
    public boolean a(c cVar, int i, int i2) {
        q.e("SSMediaPlayeWrapper", "what=" + i + "extra=" + i2);
        u();
        this.f = 200;
        Handler handler = this.i;
        if (handler != null) {
            handler.obtainMessage(303, i, i2).sendToTarget();
        }
        Handler handler2 = this.h;
        if (handler2 != null) {
            handler2.removeMessages(108);
            this.h.removeMessages(109);
        }
        if (!this.c) {
            a(StatusLine.HTTP_PERM_REDIRECT, Integer.valueOf(i));
            this.c = true;
        }
        if (a(i, i2)) {
            t();
        }
        return true;
    }

    private boolean a(int i, int i2) {
        q.b("SSMediaPlayeWrapper", "OnError - Error code: " + i + " Extra code: " + i2);
        boolean z = i == -1010 || i == -1007 || i == -1004 || i == -110 || i == 100 || i == 200;
        if (i2 == 1 || i2 == 700 || i2 == 800) {
            return true;
        }
        return z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.d.c.d
    public boolean b(c cVar, int i, int i2) {
        q.e("SSMediaPlayeWrapper", "what,extra:" + i + "," + i2);
        if (this.a != cVar) {
            return false;
        }
        Handler handler = this.i;
        if (handler != null) {
            handler.obtainMessage(304, i, i2).sendToTarget();
            if (i2 == -1004) {
                this.i.obtainMessage(303, i, i2).sendToTarget();
            }
        }
        b(i, i2);
        return false;
    }

    private void b(int i, int i2) {
        if (i == 701) {
            D();
            this.v = SystemClock.elapsedRealtime();
            return;
        }
        if (i != 702) {
            if (this.x && i == 3 && this.u <= 0) {
                this.u = System.currentTimeMillis();
                return;
            }
            return;
        }
        if (this.u <= 0) {
            this.u = System.currentTimeMillis();
        }
        if (this.v > 0) {
            this.w += SystemClock.elapsedRealtime() - this.v;
            this.v = 0L;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.d.c.e
    public void b(c cVar) {
        this.f = 205;
        if (this.p) {
            this.h.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.d.d.8
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        d.this.a.h();
                        d.this.f = 207;
                        d.this.p = false;
                    } catch (Throwable th) {
                        q.a("SSMediaPlayeWrapper", "onPrepared error: ", th);
                    }
                }
            });
        } else {
            Handler handler = this.h;
            handler.sendMessage(handler.obtainMessage(100, -1, -1));
        }
        o.delete(this.k);
        Handler handler2 = this.i;
        if (handler2 != null) {
            handler2.sendEmptyMessage(IronSourceConstants.OFFERWALL_OPENED);
        }
        v();
    }

    private void v() {
        if (this.x || this.u > 0) {
            return;
        }
        this.u = System.currentTimeMillis();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.d.c.f
    public void c(c cVar) {
        Handler handler = this.i;
        if (handler != null) {
            handler.sendEmptyMessage(306);
        }
    }

    private void a(Runnable runnable) {
        if (this.j == null) {
            this.j = new ArrayList<>();
        }
        this.j.add(runnable);
    }

    private void w() {
        if (this.d) {
            return;
        }
        this.d = true;
        Iterator it = new ArrayList(this.j).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.j.clear();
        this.d = false;
    }

    private void x() {
        ArrayList<Runnable> arrayList = this.j;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        w();
    }

    private void y() {
        ArrayList<Runnable> arrayList = this.j;
        if (arrayList == null || arrayList.isEmpty()) {
            t();
        } else {
            w();
        }
    }

    private void z() {
        ArrayList<Runnable> arrayList = this.j;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.j.clear();
    }

    private void b(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (!this.e) {
            runnable.run();
        } else {
            a(runnable);
        }
    }

    private void a(int i, boolean z) {
        int iA;
        if (z && (iA = A()) != i) {
            m = true;
            this.l = iA;
        }
        AudioManager audioManager = (AudioManager) n.a().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        if (audioManager != null) {
            audioManager.setStreamVolume(3, i, 0);
        }
    }

    private int A() {
        AudioManager audioManager = (AudioManager) n.a().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        if (audioManager != null) {
            return audioManager.getStreamVolume(3);
        }
        return -1;
    }

    private void B() {
        if (m) {
            a(this.l, false);
            m = false;
        }
    }

    public void a(boolean z) {
        try {
            if (z) {
                this.a.a(0.0f, 0.0f);
            } else {
                this.a.a(1.0f, 1.0f);
            }
        } catch (Throwable th) {
            q.a("SSMediaPlayeWrapper", "setQuietPlay error: ", th);
        }
    }

    private void b(String str) {
        Handler handler = this.h;
        if (handler != null) {
            handler.removeMessages(201);
        }
        synchronized (this.q) {
            if (this.r != null) {
                this.r = null;
            }
        }
    }

    private void C() {
        if (this.u <= 0) {
            this.u = System.currentTimeMillis();
        }
    }

    public void m() {
        this.t = 0L;
        this.u = System.currentTimeMillis();
    }

    private void D() {
        if (this.u > 0) {
            this.t += System.currentTimeMillis() - this.u;
            this.u = 0L;
        }
    }

    public long n() {
        return this.w;
    }

    public long o() {
        D();
        return this.t;
    }

    public long p() {
        if (this.u > 0) {
            this.t += System.currentTimeMillis() - this.u;
            this.u = System.currentTimeMillis();
        }
        return this.t;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.d.c.g
    public void a(c cVar, int i, int i2, int i3, int i4) {
        Handler handler = this.i;
        if (handler != null) {
            handler.obtainMessage(311, i, i2).sendToTarget();
        }
    }
}
