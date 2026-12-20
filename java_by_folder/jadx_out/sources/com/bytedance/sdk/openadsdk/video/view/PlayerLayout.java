package com.bytedance.sdk.openadsdk.video.view;

import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.video.d.d;
import com.google.android.exoplayer2.util.MimeTypes;
import java.lang.reflect.InvocationTargetException;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class PlayerLayout extends FrameLayout implements com.bytedance.sdk.openadsdk.video.c.a.InterfaceC0084a {
    public static AudioManager.OnAudioFocusChangeListener b = new AudioManager.OnAudioFocusChangeListener() { // from class: com.bytedance.sdk.openadsdk.video.view.PlayerLayout.1
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i) {
        }
    };
    public static int d = -1;
    public int a;
    public int c;
    public com.bytedance.sdk.openadsdk.video.c.a e;
    public Class f;
    public TextureView g;
    public SurfaceView h;
    private boolean i;
    private Timer j;
    private AudioManager k;
    private a l;
    private long m;
    private com.bytedance.sdk.openadsdk.video.b.a n;
    private boolean o;

    public void a() {
        try {
            com.bytedance.sdk.openadsdk.video.c.a aVar = (com.bytedance.sdk.openadsdk.video.c.a) this.f.getConstructor(new Class[0]).newInstance(new Object[0]);
            this.e = aVar;
            aVar.a(getContext());
            this.e.b(this.i);
            this.e.a(this.o);
            this.e.a(this);
            this.e.a(this.n);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InstantiationException e2) {
            e2.printStackTrace();
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
        }
        if (this.o) {
            j();
        } else {
            k();
        }
        AudioManager audioManager = (AudioManager) getContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        this.k = audioManager;
        audioManager.requestAudioFocus(b, 3, 2);
        d.a(getContext()).getWindow().addFlags(128);
        c();
    }

    public void setMediaInterface(Class cls) {
        o();
        this.f = cls;
    }

    public void b() {
        com.bytedance.sdk.openadsdk.video.d.a.b("PlayerLayout", "video_new onStateNormal ", Integer.valueOf(hashCode()));
        this.c = 0;
        m();
        com.bytedance.sdk.openadsdk.video.c.a aVar = this.e;
        if (aVar != null) {
            aVar.b();
        }
    }

    public void c() {
        com.bytedance.sdk.openadsdk.video.d.a.b("PlayerLayout", "video_new onStatePreparing ", Integer.valueOf(hashCode()));
        this.c = 1;
        n();
    }

    public void d() {
        com.bytedance.sdk.openadsdk.video.d.a.b("PlayerLayout", "video_new onStatePreparingPlaying ", Integer.valueOf(hashCode()));
        this.c = 3;
    }

    public void e() {
        com.bytedance.sdk.openadsdk.video.d.a.b("PlayerLayout", "video_new onStatePreparingChangeUrl ", Integer.valueOf(hashCode()));
        this.c = 2;
        a();
    }

    public void f() {
        com.bytedance.sdk.openadsdk.video.d.a.b("PlayerLayout", "video_new onStatePlaying seekToInAdvance=", Integer.valueOf(this.a), Integer.valueOf(hashCode()));
        if (this.c == 4) {
            int i = this.a;
            if (i != 0) {
                this.e.a(i);
                com.bytedance.sdk.openadsdk.video.d.a.b("PlayerLayout", "video_new onStatePlaying seekTo");
                this.a = 0;
            } else {
                this.e.a(0);
            }
        }
        this.c = 5;
        l();
    }

    public void g() {
        com.bytedance.sdk.openadsdk.video.d.a.b("PlayerLayout", "video_new onStatePause ", Integer.valueOf(hashCode()));
        this.c = 6;
        m();
    }

    public void h() {
        com.bytedance.sdk.openadsdk.video.d.a.b("PlayerLayout", "video_new onStateError ", Integer.valueOf(hashCode()));
        this.c = 8;
        m();
    }

    public void i() {
        com.bytedance.sdk.openadsdk.video.d.a.b("PlayerLayout", "video_new onStateAutoComplete ", Integer.valueOf(hashCode()));
        this.c = 7;
        m();
    }

    public void j() {
        com.bytedance.sdk.openadsdk.video.d.a.a("PlayerLayout", "video_new addTextureView ", Integer.valueOf(hashCode()));
        removeAllViews();
        TextureView textureView = new TextureView(getContext().getApplicationContext());
        this.g = textureView;
        textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.bytedance.sdk.openadsdk.video.view.PlayerLayout.2
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                if (PlayerLayout.this.e != null) {
                    PlayerLayout.this.e.a(new Surface(surfaceTexture));
                    PlayerLayout.this.e.a();
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                com.bytedance.sdk.openadsdk.video.d.a.b("PlayerLayout", "video_new  onSurfaceTextureDestroyed: ");
                return false;
            }
        });
        addView(this.g, new FrameLayout.LayoutParams(-1, -1, 17));
    }

    public void k() {
        com.bytedance.sdk.openadsdk.video.d.a.a("PlayerLayout", "video_new addSurfaceView ", Integer.valueOf(hashCode()));
        removeAllViews();
        SurfaceView surfaceView = new SurfaceView(getContext().getApplicationContext());
        this.h = surfaceView;
        surfaceView.getHolder().addCallback(new SurfaceHolder.Callback() { // from class: com.bytedance.sdk.openadsdk.video.view.PlayerLayout.3
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
                if (PlayerLayout.this.e != null) {
                    surfaceHolder.setType(3);
                    PlayerLayout.this.e.a(surfaceHolder);
                    PlayerLayout.this.e.a();
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                com.bytedance.sdk.openadsdk.video.d.a.a("PlayerLayout", "video_new surfaceDestroyed ", Integer.valueOf(hashCode()));
                if (PlayerLayout.this.e != null) {
                    PlayerLayout playerLayout = PlayerLayout.this;
                    playerLayout.a = playerLayout.e.c();
                    PlayerLayout.this.e.b();
                    com.bytedance.sdk.openadsdk.video.d.a.a("PlayerLayout", "video_new  ", Integer.valueOf(PlayerLayout.this.a));
                }
            }
        });
        this.h.setZOrderOnTop(true);
        this.h.setZOrderMediaOverlay(true);
        addView(this.h, new FrameLayout.LayoutParams(-1, -1, 17));
    }

    public void l() {
        com.bytedance.sdk.openadsdk.video.d.a.b("PlayerLayout", "startProgressTimer: ", Integer.valueOf(hashCode()));
        m();
        this.j = new Timer();
        a aVar = new a();
        this.l = aVar;
        this.j.schedule(aVar, 0L, 300L);
    }

    public void m() {
        Timer timer = this.j;
        if (timer != null) {
            timer.cancel();
        }
        a aVar = this.l;
        if (aVar != null) {
            aVar.cancel();
        }
    }

    public void a(int i, long j, long j2) {
        this.m = j;
        com.bytedance.sdk.openadsdk.video.d.a.b("PlayerLayout", "onProgress:  progress =", Integer.valueOf(i), "  position = ", Long.valueOf(j), "  duration=", Long.valueOf(j2));
    }

    public void n() {
        this.m = 0L;
    }

    public long getCurrentPositionWhenPlaying() {
        int i = this.c;
        if (i != 5 && i != 6 && i != 3) {
            return 0L;
        }
        try {
            return this.e.c();
        } catch (IllegalStateException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public long getDuration() {
        try {
            return this.e.d();
        } catch (IllegalStateException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public void o() {
        com.bytedance.sdk.openadsdk.video.d.a.b("PlayerLayout", "video_new reset ", Integer.valueOf(hashCode()));
        m();
        b();
        removeAllViews();
        ((AudioManager) getContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO)).abandonAudioFocus(b);
        d.a(getContext()).getWindow().clearFlags(128);
        com.bytedance.sdk.openadsdk.video.c.a aVar = this.e;
        if (aVar != null) {
            aVar.b();
        }
    }

    public void setState(int i) {
        switch (i) {
            case 0:
                b();
                break;
            case 1:
                c();
                break;
            case 2:
                e();
                break;
            case 3:
                d();
                break;
            case 5:
                f();
                break;
            case 6:
                g();
                break;
            case 7:
                i();
                break;
            case 8:
                h();
                break;
        }
    }

    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (PlayerLayout.this.c == 5 || PlayerLayout.this.c == 6 || PlayerLayout.this.c == 3) {
                PlayerLayout.this.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.video.view.PlayerLayout.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        long currentPositionWhenPlaying = PlayerLayout.this.getCurrentPositionWhenPlaying();
                        long duration = PlayerLayout.this.getDuration();
                        PlayerLayout.this.a((int) ((100 * currentPositionWhenPlaying) / (duration == 0 ? 1L : duration)), currentPositionWhenPlaying, duration);
                    }
                });
            }
        }
    }
}
