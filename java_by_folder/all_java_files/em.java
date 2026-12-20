package com.my.target;

import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import com.google.android.exoplayer2.util.MimeTypes;
import com.my.target.common.models.VideoData;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class em implements AudioManager.OnAudioFocusChangeListener, eh, fq.a, is.a {
    private final ii K;
    private final ir V;
    private final is aA;
    private boolean fT;
    private final a gl;
    private fq gm;
    private final float gn;
    private final cf<VideoData> videoBanner;

    public interface a {
        void A();

        void B();

        void C();

        void U();

        void a(float f, float f2);

        void dt();

        void du();

        void onVideoCompleted();

        void onVolumeChanged(float f);
    }

    private em(cf<VideoData> cfVar, fq fqVar, a aVar, is isVar) {
        this.gl = aVar;
        this.gm = fqVar;
        this.aA = isVar;
        fqVar.setAdVideoViewListener(this);
        this.videoBanner = cfVar;
        this.V = ir.c(cfVar.getStatHolder());
        this.K = ii.b(this.videoBanner, fqVar.getContext());
        this.V.setView(fqVar);
        this.gn = this.videoBanner.getDuration();
        isVar.a(this);
        isVar.setVolume(this.videoBanner.isAutoMute() ? 0.0f : 1.0f);
    }

    public static em a(cf<VideoData> cfVar, fq fqVar, a aVar, is isVar) {
        return new em(cfVar, fqVar, aVar, isVar);
    }

    private void a(VideoData videoData) {
        String data = videoData.getData();
        this.gm.d(videoData.getWidth(), videoData.getHeight());
        if (data != null) {
            this.fT = true;
            this.aA.a(Uri.parse(data), this.gm.getContext());
        } else {
            this.fT = false;
            this.aA.a(Uri.parse(videoData.getUrl()), this.gm.getContext());
        }
    }

    private void l(Context context) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        if (audioManager != null) {
            audioManager.abandonAudioFocus(this);
        }
    }

    private void m(Context context) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        if (audioManager != null) {
            audioManager.requestAudioFocus(this, 3, 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(int i) {
        if (i == -2 || i == -1) {
            dk();
            ae.a("Audiofocus loss, pausing");
        }
    }

    @Override // com.my.target.is.a
    public void A() {
        this.gl.A();
    }

    @Override // com.my.target.is.a
    public void B() {
        this.gl.B();
    }

    @Override // com.my.target.is.a
    public void C() {
        this.gl.C();
    }

    @Override // com.my.target.is.a
    public void D() {
        ae.a("Video playing timeout");
        this.K.eU();
        this.gl.U();
        this.aA.stop();
        this.aA.destroy();
    }

    @Override // com.my.target.fq.a
    public void J() {
        if (!(this.aA instanceof iu)) {
            e("Playback within no hardware accelerated view is available only with ExoPlayer");
            return;
        }
        this.gm.setViewMode(1);
        this.aA.a(this.gm);
        VideoData videoData = (VideoData) this.videoBanner.getMediaData();
        if (!this.aA.isPlaying() || videoData == null) {
            return;
        }
        if (videoData.getData() != null) {
            this.fT = true;
        }
        a(videoData);
    }

    @Override // com.my.target.is.a
    public void a(float f, float f2) {
        float f3 = this.gn;
        if (f > f3) {
            a(f2, f3);
            return;
        }
        if (f != 0.0f) {
            this.gl.a(f, f2);
            this.K.d(f, f2);
            this.V.p(f);
        }
        if (f == f2) {
            if (this.aA.isPlaying()) {
                onVideoCompleted();
            }
            this.aA.stop();
        }
    }

    @Override // com.my.target.is.a
    public void d(float f) {
        this.gl.onVolumeChanged(f);
    }

    public void dd() {
        VideoData videoData = (VideoData) this.videoBanner.getMediaData();
        this.K.refresh();
        if (videoData != null) {
            if (!this.aA.isMuted()) {
                m(this.gm.getContext());
            }
            this.aA.a(this);
            this.aA.a(this.gm);
            a(videoData);
        }
    }

    @Override // com.my.target.eh
    public void destroy() {
        dk();
        this.aA.destroy();
        this.V.destroy();
    }

    @Override // com.my.target.eh
    public void dj() {
        if (!this.videoBanner.isAutoPlay()) {
            this.gl.dt();
        } else {
            this.gl.C();
            dd();
        }
    }

    @Override // com.my.target.eh
    public void dk() {
        l(this.gm.getContext());
        this.aA.pause();
    }

    @Override // com.my.target.eh
    public void dl() {
        this.aA.dl();
        this.K.P(!this.aA.isMuted());
    }

    @Override // com.my.target.eh
    public void dm() {
        if (this.aA.isPlaying()) {
            dk();
            this.K.eQ();
        } else if (this.aA.getPosition() <= 0) {
            dd();
        } else {
            resume();
            this.K.trackResume();
        }
    }

    @Override // com.my.target.eh
    public void dn() {
        this.K.eS();
        destroy();
    }

    @Override // com.my.target.is.a
    public void e(String str) {
        ae.a("Video playing error: " + str);
        this.K.eT();
        if (this.fT) {
            ae.a("Try to play video stream from URL");
            this.fT = false;
            VideoData videoData = (VideoData) this.videoBanner.getMediaData();
            if (videoData != null) {
                this.aA.a(Uri.parse(videoData.getUrl()), this.gm.getContext());
                return;
            }
        }
        this.gl.U();
        this.aA.stop();
        this.aA.destroy();
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(final int i) {
        boolean zIsCurrentThread;
        if (Build.VERSION.SDK_INT >= 23) {
            zIsCurrentThread = Looper.getMainLooper().isCurrentThread();
        } else {
            zIsCurrentThread = Thread.currentThread() == Looper.getMainLooper().getThread();
        }
        if (zIsCurrentThread) {
            w(i);
        } else {
            af.c(new Runnable() { // from class: com.my.target.em.1
                @Override // java.lang.Runnable
                public void run() {
                    em.this.w(i);
                }
            });
        }
    }

    @Override // com.my.target.is.a
    public void onVideoCompleted() {
        this.gl.onVideoCompleted();
        this.aA.stop();
    }

    public void resume() {
        this.aA.resume();
        if (this.aA.isMuted()) {
            l(this.gm.getContext());
        } else if (this.aA.isPlaying()) {
            m(this.gm.getContext());
        }
    }

    @Override // com.my.target.is.a
    public void y() {
    }

    @Override // com.my.target.is.a
    public void z() {
        this.gl.du();
    }
}
