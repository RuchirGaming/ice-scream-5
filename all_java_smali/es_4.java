package com.inmobi.media;

import android.app.KeyguardManager;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.PowerManager;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.ProgressBar;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: NativeVideoView.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class es extends TextureView implements MediaController.MediaPlayerControl {
    private static final String f = es.class.getSimpleName();
    private MediaPlayer.OnInfoListener A;
    private MediaPlayer.OnBufferingUpdateListener B;
    private MediaPlayer.OnErrorListener C;
    private final TextureView.SurfaceTextureListener D;
    public em a;
    public Handler b;
    public boolean c;
    MediaPlayer.OnVideoSizeChangedListener d;
    MediaPlayer.OnPreparedListener e;
    private Uri g;
    private Map<String, String> h;
    private Surface i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private c p;
    private b q;
    private a r;
    private boolean s;
    private d t;
    private er u;
    private int v;
    private boolean w;
    private boolean x;
    private boolean y;
    private MediaPlayer.OnCompletionListener z;

    /* JADX INFO: compiled from: NativeVideoView.java */
    interface a {
        void a();
    }

    /* JADX INFO: compiled from: NativeVideoView.java */
    public interface b {
        void a(byte b);
    }

    /* JADX INFO: compiled from: NativeVideoView.java */
    interface c {
        void a(byte b);
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void seekTo(int i) {
    }

    static /* synthetic */ boolean d(es esVar) {
        esVar.y = true;
        return true;
    }

    /* JADX INFO: compiled from: NativeVideoView.java */
    static final class d extends Handler {
        private final WeakReference<es> a;

        d(es esVar) {
            this.a = new WeakReference<>(esVar);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            es esVar = this.a.get();
            if (esVar != null && message.what == 1) {
                int duration = esVar.getDuration();
                int currentPosition = esVar.getCurrentPosition();
                if (duration != -1 && currentPosition != 0) {
                    bu buVar = (bu) esVar.getTag();
                    if (!((Boolean) buVar.v.get("didCompleteQ1")).booleanValue() && (currentPosition * 4) - duration >= 0) {
                        buVar.v.put("didCompleteQ1", Boolean.TRUE);
                        esVar.getQuartileCompletedListener().a((byte) 0);
                    }
                    if (!((Boolean) buVar.v.get("didCompleteQ2")).booleanValue() && (currentPosition * 2) - duration >= 0) {
                        buVar.v.put("didCompleteQ2", Boolean.TRUE);
                        esVar.getQuartileCompletedListener().a((byte) 1);
                    }
                    if (!((Boolean) buVar.v.get("didCompleteQ3")).booleanValue() && (currentPosition * 4) - (duration * 3) >= 0) {
                        buVar.v.put("didCompleteQ3", Boolean.TRUE);
                        esVar.getQuartileCompletedListener().a((byte) 2);
                    }
                    boolean zBooleanValue = ((Boolean) buVar.v.get("didQ4Fire")).booleanValue();
                    if ((currentPosition / duration) * 100.0f > buVar.E && !zBooleanValue) {
                        esVar.getPlaybackEventListener().a((byte) 5);
                    }
                }
                sendEmptyMessageDelayed(1, 1000L);
            }
            super.handleMessage(message);
        }
    }

    public es(Context context) {
        super(context);
        this.i = null;
        this.a = null;
        this.n = Integer.MIN_VALUE;
        this.o = 0;
        this.d = new MediaPlayer.OnVideoSizeChangedListener() { // from class: com.inmobi.media.es.1
            @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
            public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
                es.this.k = mediaPlayer.getVideoWidth();
                es.this.l = mediaPlayer.getVideoHeight();
                if (es.this.k == 0 || es.this.l == 0) {
                    return;
                }
                es.this.requestLayout();
            }
        };
        this.e = new MediaPlayer.OnPreparedListener() { // from class: com.inmobi.media.es.2
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                if (es.this.a == null) {
                    return;
                }
                es.this.a.a = 2;
                es esVar = es.this;
                esVar.w = esVar.x = es.d(esVar);
                if (es.this.u != null) {
                    es.this.u.setEnabled(true);
                }
                es.this.k = mediaPlayer.getVideoWidth();
                es.this.l = mediaPlayer.getVideoHeight();
                bu buVar = (bu) es.this.getTag();
                int iIntValue = 0;
                if (buVar != null && ((Boolean) buVar.v.get("didCompleteQ4")).booleanValue()) {
                    es.this.a(8, 0);
                    if (((Byte) buVar.v.get("placementType")).byteValue() == 1) {
                        return;
                    }
                }
                if (es.this.getPlaybackEventListener() != null) {
                    es.this.getPlaybackEventListener().a((byte) 0);
                }
                if (buVar != null && !((Boolean) buVar.v.get("didCompleteQ4")).booleanValue()) {
                    iIntValue = ((Integer) buVar.v.get("seekPosition")).intValue();
                }
                if (es.this.k != 0 && es.this.l != 0) {
                    if (3 == es.this.a.b) {
                        if (buVar != null && ((Boolean) buVar.v.get("isFullScreen")).booleanValue()) {
                            es.this.start();
                        }
                        if (es.this.u != null) {
                            es.this.u.a();
                            return;
                        }
                        return;
                    }
                    if (es.this.isPlaying()) {
                        return;
                    }
                    if ((iIntValue != 0 || es.this.getCurrentPosition() > 0) && es.this.u != null) {
                        es.this.u.a();
                        return;
                    }
                    return;
                }
                if (3 == es.this.a.b && buVar != null && ((Boolean) buVar.v.get("isFullScreen")).booleanValue()) {
                    es.this.start();
                }
            }
        };
        this.z = new MediaPlayer.OnCompletionListener() { // from class: com.inmobi.media.es.3
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                try {
                    es.f(es.this);
                } catch (Exception e) {
                    String unused = es.f;
                    fq.a().a(new gq(e));
                }
            }
        };
        this.A = new MediaPlayer.OnInfoListener() { // from class: com.inmobi.media.es.4
            @Override // android.media.MediaPlayer.OnInfoListener
            public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
                if (Build.VERSION.SDK_INT < 17 || 3 != i) {
                    return true;
                }
                es.this.a(8, 8);
                return true;
            }
        };
        this.B = new MediaPlayer.OnBufferingUpdateListener() { // from class: com.inmobi.media.es.5
            @Override // android.media.MediaPlayer.OnBufferingUpdateListener
            public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
                es.this.v = i;
            }
        };
        this.C = new MediaPlayer.OnErrorListener() { // from class: com.inmobi.media.es.6
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) throws Throwable {
                String unused = es.f;
                if (es.this.r != null) {
                    es.this.r.a();
                }
                if (es.this.a != null) {
                    es.this.a.a = -1;
                    es.this.a.b = -1;
                }
                if (es.this.u != null) {
                    es.this.u.b();
                }
                es.h(es.this);
                return true;
            }
        };
        this.D = new TextureView.SurfaceTextureListener() { // from class: com.inmobi.media.es.7
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                es.this.i = new Surface(surfaceTexture);
                es.this.g();
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                int iIntValue;
                boolean z = es.this.a != null && es.this.a.b == 3;
                boolean z2 = i > 0 && i2 > 0;
                if (es.this.a != null && z && z2) {
                    if (es.this.getTag() != null && (iIntValue = ((Integer) ((bu) es.this.getTag()).v.get("seekPosition")).intValue()) != 0) {
                        es.this.a(iIntValue);
                    }
                    es.this.start();
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                if (es.this.i != null) {
                    es.this.i.release();
                    es.this.i = null;
                }
                if (es.this.u != null) {
                    es.this.u.b();
                }
                es.this.c();
                return true;
            }
        };
        requestLayout();
        invalidate();
    }

    public final void a(bu buVar) {
        em emVarA;
        this.k = 0;
        this.l = 0;
        this.g = Uri.parse(((da) buVar.e).b());
        if (1 == ((Byte) buVar.v.get("placementType")).byteValue()) {
            emVarA = new em();
        } else {
            emVarA = em.a();
        }
        this.a = emVarA;
        int i = this.j;
        if (i != 0) {
            emVarA.setAudioSessionId(i);
        } else {
            this.j = emVarA.getAudioSessionId();
        }
        try {
            this.a.setDataSource(getContext().getApplicationContext(), this.g, this.h);
            setTag(buVar);
            this.t = new d(this);
            setSurfaceTextureListener(this.D);
            setFocusable(true);
            setFocusableInTouchMode(true);
            requestFocus();
        } catch (IOException unused) {
            this.a.a = -1;
            this.a.b = -1;
        }
    }

    public em getMediaPlayer() {
        return this.a;
    }

    public final void a() {
        Surface surface = this.i;
        if (surface != null) {
            surface.release();
            this.i = null;
        }
        c();
    }

    public int getState() {
        em emVar = this.a;
        if (emVar != null) {
            return emVar.a;
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        try {
            int defaultSize = getDefaultSize(this.k, i);
            int defaultSize2 = getDefaultSize(this.l, i2);
            if (this.k > 0 && this.l > 0) {
                int mode = View.MeasureSpec.getMode(i);
                int size = View.MeasureSpec.getSize(i);
                int mode2 = View.MeasureSpec.getMode(i2);
                int size2 = View.MeasureSpec.getSize(i2);
                if (mode == 1073741824 && mode2 == 1073741824) {
                    if (this.k * size2 < this.l * size) {
                        defaultSize2 = (this.l * size) / this.k;
                        defaultSize = size;
                    } else {
                        if (this.k * size2 > this.l * size) {
                            defaultSize = (this.k * size2) / this.l;
                        } else {
                            defaultSize = size;
                        }
                        defaultSize2 = size2;
                    }
                } else if (mode == 1073741824) {
                    int i4 = (this.l * size) / this.k;
                    if (mode2 != Integer.MIN_VALUE || i4 <= size2) {
                        defaultSize2 = i4;
                        defaultSize = size;
                    } else {
                        defaultSize = size;
                        defaultSize2 = size2;
                    }
                } else {
                    if (mode2 == 1073741824) {
                        i3 = (this.k * size2) / this.l;
                        if (mode == Integer.MIN_VALUE && i3 > size) {
                            defaultSize = size;
                        }
                        defaultSize2 = size2;
                    } else {
                        int i5 = this.k;
                        int i6 = this.l;
                        if (mode2 != Integer.MIN_VALUE || i6 <= size2) {
                            i3 = i5;
                            size2 = i6;
                        } else {
                            i3 = (this.k * size2) / this.l;
                        }
                        if (mode == Integer.MIN_VALUE && i3 > size) {
                            defaultSize2 = (this.l * size) / this.k;
                            defaultSize = size;
                        }
                    }
                    defaultSize = i3;
                    defaultSize2 = size2;
                }
            }
            setMeasuredDimension(defaultSize, defaultSize2);
        } catch (Exception unused) {
        }
    }

    public er getMediaController() {
        return this.u;
    }

    public final boolean b() {
        em emVar = this.a;
        return (emVar == null || emVar.a == -1 || this.a.a == 0 || this.a.a == 1) ? false : true;
    }

    public void setIsLockScreen(boolean z) {
        this.s = z;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void start() {
        PowerManager powerManager = (PowerManager) getContext().getSystemService("power");
        boolean zInKeyguardRestrictedInputMode = ((KeyguardManager) getContext().getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        boolean zIsScreenOn = Build.VERSION.SDK_INT < 20 ? powerManager.isScreenOn() : powerManager.isInteractive();
        boolean zB = b();
        bu buVar = (bu) getTag();
        int iIntValue = 0;
        boolean z = buVar == null || ((Boolean) buVar.v.get("shouldAutoPlay")).booleanValue();
        if (zB && !z) {
            a(8, 0);
        }
        if (zB && zIsScreenOn && !this.a.isPlaying() && z && (this.s || !zInKeyguardRestrictedInputMode)) {
            if (buVar != null && !((Boolean) buVar.v.get("didCompleteQ4")).booleanValue()) {
                iIntValue = ((Integer) buVar.v.get("seekPosition")).intValue();
            }
            d();
            a(iIntValue);
            this.a.start();
            this.a.a = 3;
            a(8, 8);
            if (buVar != null) {
                buVar.v.put("didCompleteQ4", Boolean.FALSE);
                if (buVar.a()) {
                    e();
                }
                if (((Boolean) buVar.v.get("didPause")).booleanValue()) {
                    getPlaybackEventListener().a((byte) 3);
                    buVar.v.put("didPause", Boolean.FALSE);
                } else {
                    getPlaybackEventListener().a((byte) 1);
                }
                d dVar = this.t;
                if (dVar != null && !dVar.hasMessages(1)) {
                    this.t.sendEmptyMessage(1);
                }
            }
            er erVar = this.u;
            if (erVar != null) {
                erVar.a();
            }
        }
        em emVar = this.a;
        if (emVar != null) {
            emVar.b = 3;
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void pause() {
        if (b() && this.a.isPlaying()) {
            this.a.pause();
            this.a.a = 4;
            if (getTag() != null) {
                bu buVar = (bu) getTag();
                buVar.v.put("didPause", Boolean.TRUE);
                buVar.v.put("seekPosition", Integer.valueOf(getCurrentPosition()));
            }
            getPlaybackEventListener().a((byte) 2);
        }
        em emVar = this.a;
        if (emVar != null) {
            emVar.b = 4;
        }
        this.c = false;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        if (b()) {
            return this.a.getDuration();
        }
        return -1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        if (b()) {
            return this.a.getCurrentPosition();
        }
        return 0;
    }

    final void a(int i) {
        if (b()) {
            this.a.seekTo(i);
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        return b() && this.a.isPlaying();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        if (this.a != null) {
            return this.v;
        }
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        return this.w;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        return this.x;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        return this.y;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        if (this.j == 0) {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.j = mediaPlayer.getAudioSessionId();
            mediaPlayer.release();
        }
        return this.j;
    }

    public void setVideoPath(String str) {
        setVideoURI(Uri.parse(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        em emVarA;
        if (this.g == null || this.i == null) {
            return;
        }
        if (this.a == null) {
            bu buVar = (bu) getTag();
            if (1 == (buVar != null ? ((Byte) buVar.v.get("placementType")).byteValue() : (byte) 1)) {
                emVarA = new em();
            } else {
                emVarA = em.a();
            }
            this.a = emVarA;
            int i = this.j;
            if (i != 0) {
                emVarA.setAudioSessionId(i);
            } else {
                this.j = emVarA.getAudioSessionId();
            }
            try {
                this.a.setDataSource(getContext().getApplicationContext(), this.g, this.h);
            } catch (IOException unused) {
                this.a.a = -1;
                this.a.b = -1;
                return;
            }
        }
        try {
            bu buVar2 = (bu) getTag();
            this.a.setOnPreparedListener(this.e);
            this.a.setOnVideoSizeChangedListener(this.d);
            this.a.setOnCompletionListener(this.z);
            this.a.setOnErrorListener(this.C);
            this.a.setOnInfoListener(this.A);
            this.a.setOnBufferingUpdateListener(this.B);
            this.a.setSurface(this.i);
            if (Build.VERSION.SDK_INT >= 26) {
                this.a.setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).setLegacyStreamType(3).build());
            } else {
                this.a.setAudioStreamType(3);
            }
            this.a.prepareAsync();
            this.v = 0;
            this.a.a = 1;
            i();
            if (buVar2 != null) {
                if (((Boolean) buVar2.v.get("shouldAutoPlay")).booleanValue()) {
                    this.a.b = 3;
                }
                if (((Boolean) buVar2.v.get("didCompleteQ4")).booleanValue()) {
                    a(8, 0);
                    return;
                }
            }
            a(0, 0);
        } catch (Exception e) {
            this.a.a = -1;
            this.a.b = -1;
            this.C.onError(this.a, 1, 0);
            fq.a().a(new gq(e));
        }
    }

    public final void c() {
        if (this.a != null) {
            d dVar = this.t;
            if (dVar != null) {
                dVar.removeMessages(1);
            }
            if (getTag() != null) {
                ((bu) getTag()).v.put("seekPosition", Integer.valueOf(getCurrentPosition()));
            }
            this.a.a = 0;
            this.a.b = 0;
            this.a.reset();
            h();
            if (getTag() == null || ((Byte) ((bu) getTag()).v.get("placementType")).byteValue() == 0) {
                this.a.b();
            }
            AudioManager audioManager = (AudioManager) getContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            if (audioManager != null) {
                audioManager.abandonAudioFocus(null);
            }
            this.a = null;
        }
    }

    private void h() {
        this.a.setOnPreparedListener(null);
        this.a.setOnVideoSizeChangedListener(null);
        this.a.setOnCompletionListener(null);
        this.a.setOnErrorListener(null);
        this.a.setOnInfoListener(null);
        this.a.setOnBufferingUpdateListener(null);
    }

    public final void d() {
        em emVar = this.a;
        if (emVar != null) {
            this.m = 0;
            emVar.setVolume(0.0f, 0.0f);
            if (getTag() != null) {
                ((bu) getTag()).v.put("currentMediaVolume", 0);
            }
        }
    }

    public final void e() {
        em emVar = this.a;
        if (emVar != null) {
            this.m = 1;
            emVar.setVolume(1.0f, 1.0f);
            if (getTag() != null) {
                ((bu) getTag()).v.put("currentMediaVolume", 15);
            }
        }
    }

    public int getVolume() {
        if (b()) {
            return this.m;
        }
        return -1;
    }

    private void i() {
        er erVar;
        if (this.a == null || (erVar = this.u) == null) {
            return;
        }
        erVar.setMediaPlayer(this);
        this.u.setEnabled(b());
        this.u.a();
    }

    final void a(int i, int i2) {
        if (this.a != null) {
            ProgressBar progressBar = ((et) getParent()).getProgressBar();
            ImageView poster = ((et) getParent()).getPoster();
            progressBar.setVisibility(i);
            poster.setVisibility(i2);
        }
    }

    public int getVideoVolume() {
        if (isPlaying()) {
            return this.m;
        }
        return -1;
    }

    public int getLastVolume() {
        return this.n;
    }

    public void setLastVolume(int i) {
        this.n = i;
    }

    public void setMediaController(er erVar) {
        if (erVar != null) {
            this.u = erVar;
            i();
        }
    }

    public c getQuartileCompletedListener() {
        return this.p;
    }

    public void setQuartileCompletedListener(c cVar) {
        this.p = cVar;
    }

    public b getPlaybackEventListener() {
        return this.q;
    }

    public void setPlaybackEventListener(b bVar) {
        this.q = bVar;
    }

    public void setMediaErrorListener(a aVar) {
        this.r = aVar;
    }

    public void setVideoURI(Uri uri) {
        this.g = uri;
        this.h = null;
        g();
        requestLayout();
        invalidate();
    }

    static /* synthetic */ void f(es esVar) {
        em emVar = esVar.a;
        if (emVar != null) {
            emVar.a = 5;
            esVar.a.b = 5;
        }
        er erVar = esVar.u;
        if (erVar != null) {
            erVar.b();
        }
        d dVar = esVar.t;
        if (dVar != null) {
            dVar.removeMessages(1);
        }
        if (esVar.getTag() != null) {
            bu buVar = (bu) esVar.getTag();
            if (!((Boolean) buVar.v.get("didCompleteQ4")).booleanValue()) {
                buVar.v.put("didCompleteQ4", Boolean.TRUE);
                if (esVar.getQuartileCompletedListener() != null) {
                    esVar.getQuartileCompletedListener().a((byte) 3);
                }
            }
            buVar.v.put("didSignalVideoCompleted", Boolean.TRUE);
            if (buVar != null) {
                buVar.v.put("didCompleteQ1", Boolean.FALSE);
                buVar.v.put("didCompleteQ2", Boolean.FALSE);
                buVar.v.put("didCompleteQ3", Boolean.FALSE);
                buVar.v.put("didPause", Boolean.FALSE);
                buVar.v.put("didStartPlaying", Boolean.FALSE);
                buVar.v.put("didQ4Fire", Boolean.FALSE);
            }
            if (buVar.C) {
                esVar.start();
            } else if (((Boolean) buVar.v.get("isFullScreen")).booleanValue()) {
                esVar.a(8, 0);
            }
        }
    }

    static /* synthetic */ void h(es esVar) throws Throwable {
        try {
            if (esVar.g != null) {
                String string = esVar.g.toString();
                as.a();
                go goVarA = go.a();
                List<ContentValues> listA = goVarA.a("asset", as.a, "disk_uri=? ", new String[]{string}, null, null, "created_ts DESC ", "1");
                goVarA.b();
                aj ajVarA = listA.isEmpty() ? null : as.a(listA.get(0));
                aj.a aVar = new aj.a();
                if (ajVarA != null) {
                    aj ajVarA2 = aVar.a(ajVarA.d, 0, 0L).a();
                    as.a();
                    as.b(ajVarA2);
                }
            }
        } catch (Exception unused) {
        }
    }
}
