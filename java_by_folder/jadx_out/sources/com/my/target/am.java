package com.my.target;

import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.exoplayer2.util.MimeTypes;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import com.my.target.nativeads.views.MediaAdView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class am implements fk.a, fq.a, ge.d, is.a {
    private is aA;
    private boolean aB;
    private long aC;
    private boolean aD;
    private boolean aE;
    private final VideoData al;
    private final AudioManager.OnAudioFocusChangeListener am;
    private final cg an;
    private final ir ao;
    private Uri ap;
    private final ii aq;
    private View.OnClickListener ar;
    private WeakReference<MediaAdView> as;
    private WeakReference<fk> at;
    private WeakReference<ge> au;
    private WeakReference<Context> av;
    private boolean aw;
    private boolean ax;
    private boolean ay;
    private b az;
    private boolean started;
    private int state;
    private final boolean useExoPlayer;
    private final cf<VideoData> videoBanner;

    class a implements AudioManager.OnAudioFocusChangeListener {
        private a() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i) {
            if (i == -3) {
                am.this.M();
                return;
            }
            if (i == -2 || i == -1) {
                am.this.P();
                ae.a("Audiofocus loss, pausing");
            } else if ((i == 1 || i == 2 || i == 4) && am.this.ax) {
                ae.a("Audiofocus gain, unmuting");
                am.this.O();
            }
        }
    }

    public interface b {
        void R();

        void S();

        void T();

        void U();
    }

    am(cg cgVar, cf<VideoData> cfVar, VideoData videoData, boolean z) {
        this.videoBanner = cfVar;
        this.an = cgVar;
        this.useExoPlayer = z;
        this.al = videoData;
        String data = videoData.getData();
        this.ap = Uri.parse(data == null ? videoData.getUrl() : data);
        this.aw = this.videoBanner.isAutoPlay();
        this.ay = this.videoBanner.isAutoMute();
        this.ao = ir.c(cfVar.getStatHolder());
        this.aq = ii.h(cfVar);
        this.am = new a();
    }

    private MediaAdView K() {
        WeakReference<MediaAdView> weakReference = this.as;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private void L() {
        is isVar = this.aA;
        if (isVar == null) {
            return;
        }
        isVar.a((is.a) null);
        this.aA.destroy();
        this.aA = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        is isVar = this.aA;
        if (isVar == null || this.ay) {
            return;
        }
        isVar.M();
    }

    private void N() {
        is isVar = this.aA;
        if (isVar != null) {
            isVar.N();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        is isVar = this.aA;
        if (isVar != null) {
            isVar.da();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        WeakReference<ge> weakReference;
        if (!this.ax || (weakReference = this.au) == null) {
            return;
        }
        this.state = 2;
        ge geVar = weakReference.get();
        if (geVar != null) {
            is isVar = this.aA;
            if (isVar != null) {
                isVar.pause();
            }
            geVar.ea();
        }
    }

    private void Q() {
        WeakReference<ge> weakReference;
        WeakReference<ge> weakReference2;
        is isVar = this.aA;
        if (isVar != null && isVar.isPaused()) {
            MediaAdView mediaAdViewK = K();
            if (mediaAdViewK == null) {
                ae.a("Trying to play video in unregistered view");
                L();
                return;
            }
            fq adVideoView = null;
            if (this.ax && (weakReference2 = this.au) != null) {
                adVideoView = weakReference2.get().getAdVideoView();
            } else if (mediaAdViewK.getChildAt(1) instanceof fq) {
                adVideoView = (fq) mediaAdViewK.getChildAt(1);
            }
            if (adVideoView == null) {
                L();
                return;
            } else {
                adVideoView.d(this.al.getWidth(), this.al.getHeight());
                this.aA.a(adVideoView);
                this.aA.resume();
            }
        } else if (this.ax && (weakReference = this.au) != null) {
            a(weakReference.get().getAdVideoView(), this.ay);
        }
        C();
    }

    private void a(fk fkVar, FrameLayout frameLayout, ge geVar) {
        this.state = 4;
        this.at = new WeakReference<>(fkVar);
        geVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        frameLayout.addView(geVar);
        this.au = new WeakReference<>(geVar);
        geVar.a(this.an, this.al);
        geVar.setVideoDialogViewListener(this);
        geVar.E(this.ay);
        this.aq.trackFullscreen(true);
        a(geVar.getAdVideoView(), this.ay);
    }

    private void a(fq fqVar, boolean z) {
        if (this.aA == null) {
            this.aA = this.useExoPlayer ? iu.ag(fqVar.getContext()) : it.fn();
            this.aA.a(this);
        }
        if (z) {
            N();
        } else {
            O();
        }
        this.aA.a(fqVar);
        fqVar.d(this.al.getWidth(), this.al.getHeight());
        if (this.aA.isPlaying()) {
            z();
            return;
        }
        this.aA.a(this.ap, fqVar.getContext());
        long j = this.aC;
        if (j > 0) {
            this.aA.seekTo(j);
        }
    }

    private void l(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        if (audioManager != null) {
            audioManager.abandonAudioFocus(this.am);
        }
    }

    private void m(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        if (audioManager != null) {
            audioManager.requestAudioFocus(this.am, 3, 2);
        }
    }

    @Override // com.my.target.is.a
    public void A() {
        Context context;
        MediaAdView mediaAdViewK = K();
        if (mediaAdViewK != null) {
            context = mediaAdViewK.getContext();
            if (!this.aD) {
                mediaAdViewK.getPlayButtonView().setVisibility(0);
            }
            mediaAdViewK.getProgressBarView().setVisibility(8);
        } else {
            context = null;
        }
        P();
        if (mediaAdViewK != null) {
            l(context);
        }
        b bVar = this.az;
        if (bVar != null) {
            bVar.S();
        }
    }

    @Override // com.my.target.is.a
    public void B() {
    }

    @Override // com.my.target.is.a
    public void C() {
        WeakReference<ge> weakReference;
        ge geVar;
        this.state = 4;
        MediaAdView mediaAdViewK = K();
        if (mediaAdViewK != null) {
            if (!this.aD) {
                mediaAdViewK.getProgressBarView().setVisibility(0);
            }
            mediaAdViewK.getPlayButtonView().setVisibility(8);
        }
        if (!this.ax || (weakReference = this.au) == null || (geVar = weakReference.get()) == null) {
            return;
        }
        geVar.dZ();
    }

    @Override // com.my.target.is.a
    public void D() {
        this.aq.eU();
        b bVar = this.az;
        if (bVar != null) {
            bVar.U();
        }
    }

    @Override // com.my.target.ge.d
    public void E() {
        fk fkVar;
        WeakReference<fk> weakReference = this.at;
        if (weakReference != null && (fkVar = weakReference.get()) != null) {
            fkVar.getContext();
            Q();
            this.aq.trackResume();
        }
        b bVar = this.az;
        if (bVar != null) {
            bVar.R();
        }
    }

    @Override // com.my.target.ge.d
    public void F() {
        ge geVar;
        Q();
        WeakReference<ge> weakReference = this.au;
        if (weakReference != null && (geVar = weakReference.get()) != null) {
            geVar.ec();
        }
        b bVar = this.az;
        if (bVar != null) {
            bVar.R();
        }
    }

    @Override // com.my.target.ge.d
    public void G() {
        if (this.state == 1) {
            P();
            this.state = 2;
            b bVar = this.az;
            if (bVar != null) {
                bVar.S();
            }
            WeakReference<fk> weakReference = this.at;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.aq.eQ();
        }
    }

    @Override // com.my.target.ge.d
    public void H() {
        WeakReference<fk> weakReference = this.at;
        fk fkVar = weakReference == null ? null : weakReference.get();
        if (fkVar == null || !fkVar.isShowing()) {
            return;
        }
        fkVar.dismiss();
    }

    @Override // com.my.target.ge.d
    public void I() {
        is isVar = this.aA;
        if (isVar == null) {
            this.ay = !this.ay;
            return;
        }
        if (isVar.isMuted()) {
            this.aA.da();
            this.aq.P(true);
            this.ay = false;
        } else {
            this.aA.N();
            this.aq.P(false);
            this.ay = true;
        }
    }

    @Override // com.my.target.fq.a
    public void J() {
        ae.a("Native Ad Views without hardware acceleration is not currently supported");
        b bVar = this.az;
        if (bVar != null) {
            bVar.U();
        }
    }

    @Override // com.my.target.is.a
    public void a(float f, float f2) {
        is isVar;
        is isVar2;
        ge geVar;
        z();
        this.ao.p(f);
        this.aq.d(f, f2);
        if (!this.started) {
            b bVar = this.az;
            if (bVar != null) {
                bVar.R();
            }
            this.started = true;
        }
        float duration = this.videoBanner.getDuration();
        WeakReference<ge> weakReference = this.au;
        if (weakReference != null && (geVar = weakReference.get()) != null) {
            geVar.a(f, duration);
        }
        if (f > duration) {
            a(duration, duration);
            return;
        }
        if (f > 0.0f && (isVar2 = this.aA) != null) {
            this.aC = isVar2.getPosition();
        }
        if (f != duration || (isVar = this.aA) == null) {
            return;
        }
        if (this.aE) {
            isVar.fm();
            return;
        }
        y();
        this.state = 3;
        this.aw = false;
        this.aA.stop();
        b bVar2 = this.az;
        if (bVar2 != null) {
            bVar2.T();
        }
        this.aq.refresh();
    }

    void a(View.OnClickListener onClickListener) {
        this.ar = onClickListener;
    }

    void a(b bVar) {
        this.az = bVar;
    }

    @Override // com.my.target.fk.a
    public void a(fk fkVar, FrameLayout frameLayout) {
        a(fkVar, frameLayout, new ge(frameLayout.getContext()));
    }

    public void a(MediaAdView mediaAdView, Context context) {
        fq fqVar;
        WeakReference<Context> weakReference;
        ae.a("register video ad with view " + mediaAdView);
        if (this.ax) {
            return;
        }
        WeakReference<MediaAdView> weakReference2 = this.as;
        if (weakReference2 != null && weakReference2.get() == mediaAdView && (weakReference = this.av) != null && weakReference.get() == context && (mediaAdView.getChildAt(1) instanceof fq)) {
            fqVar = (fq) mediaAdView.getChildAt(1);
        } else {
            unregister();
            this.aq.setContext(context);
            this.as = new WeakReference<>(mediaAdView);
            this.av = new WeakReference<>(context);
            fq fqVar2 = new fq(mediaAdView.getContext().getApplicationContext());
            mediaAdView.addView(fqVar2, 1);
            fqVar = fqVar2;
        }
        fqVar.setAdVideoViewListener(this);
        this.ao.setView(fqVar);
        if (this.aw) {
            C();
        } else {
            y();
        }
    }

    @Override // com.my.target.fk.a
    public void a(boolean z) {
        is isVar = this.aA;
        if (isVar == null || z) {
            return;
        }
        this.aC = isVar.getPosition();
        L();
        A();
    }

    @Override // com.my.target.ge.d
    public void b(View view) {
        if (this.state == 1) {
            is isVar = this.aA;
            if (isVar != null) {
                isVar.pause();
            }
            A();
        }
        View.OnClickListener onClickListener = this.ar;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    void b(boolean z) {
        this.aE = z;
    }

    void c(View view) {
        WeakReference<Context> weakReference = this.av;
        Context context = weakReference != null ? weakReference.get() : null;
        if (context == null) {
            context = view.getContext();
        }
        m(context);
        if (this.aD) {
            return;
        }
        if (this.state == 1) {
            this.state = 4;
        }
        this.ax = true;
        try {
            fk.a(this, context).show();
        } catch (Throwable th) {
            th.printStackTrace();
            ae.b("Unable to start video dialog! Check myTarget MediaAdView, maybe it was created with non-Activity context");
            o();
        }
    }

    void c(boolean z) {
        this.aD = z;
    }

    @Override // com.my.target.is.a
    public void d(float f) {
        ge geVar;
        WeakReference<ge> weakReference = this.au;
        if (weakReference == null || (geVar = weakReference.get()) == null) {
            return;
        }
        geVar.E(f <= 0.0f);
    }

    @Override // com.my.target.is.a
    public void e(String str) {
        this.aq.eT();
        VideoData videoData = (VideoData) this.videoBanner.getMediaData();
        if (videoData == null || !this.ap.toString().equals(videoData.getData())) {
            b bVar = this.az;
            if (bVar != null) {
                bVar.U();
                return;
            }
            return;
        }
        ae.a("Try to play video stream from URL");
        this.ap = Uri.parse(videoData.getUrl());
        WeakReference<Context> weakReference = this.av;
        Context context = weakReference != null ? weakReference.get() : null;
        is isVar = this.aA;
        if (isVar == null || context == null) {
            return;
        }
        isVar.a(this.ap, context);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003a A[PHI: r2
      0x003a: PHI (r2v2 android.view.View) = (r2v1 android.view.View), (r2v5 android.view.View) binds: [B:21:0x005b, B:14:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.my.target.fk.a
    public void o() {
        View childAt;
        ae.a("Dismiss dialog");
        this.at = null;
        this.ax = false;
        N();
        MediaAdView mediaAdViewK = K();
        if (mediaAdViewK == null) {
            return;
        }
        l(mediaAdViewK.getContext());
        int i = this.state;
        if (i == 1) {
            this.state = 4;
            z();
            if (this.videoBanner.isAutoPlay()) {
                this.aw = true;
            }
            childAt = mediaAdViewK.getChildAt(1);
            if (childAt instanceof fq) {
                a((fq) childAt, true);
            }
        } else if (i == 2 || i == 3) {
            this.aw = false;
            y();
        } else if (i != 4) {
            this.aw = false;
        } else {
            this.aw = true;
            C();
            childAt = mediaAdViewK.getChildAt(1);
            if (childAt instanceof fq) {
                a((fq) childAt, true);
            }
        }
        this.aq.trackFullscreen(false);
        this.au = null;
    }

    @Override // com.my.target.is.a
    public void onVideoCompleted() {
        MediaAdView mediaAdViewK = K();
        if (mediaAdViewK != null) {
            mediaAdViewK.getProgressBarView().setVisibility(8);
            if (!this.aD) {
                mediaAdViewK.getPlayButtonView().setVisibility(0);
            }
        }
        this.aC = 0L;
    }

    public void unregister() {
        MediaAdView mediaAdView;
        x();
        this.ao.setView(null);
        this.aq.setContext(null);
        L();
        WeakReference<MediaAdView> weakReference = this.as;
        if (weakReference == null || (mediaAdView = weakReference.get()) == null || !(mediaAdView.getChildAt(1) instanceof fq)) {
            return;
        }
        mediaAdView.removeViewAt(1);
    }

    public void w() {
        MediaAdView mediaAdViewK = K();
        if (mediaAdViewK == null) {
            ae.a("Trying to play video in unregistered view");
            L();
            return;
        }
        if (mediaAdViewK.getWindowVisibility() != 0) {
            if (this.state != 1) {
                L();
                return;
            }
            is isVar = this.aA;
            if (isVar != null) {
                this.aC = isVar.getPosition();
            }
            L();
            this.state = 4;
            this.aB = false;
            C();
            return;
        }
        if (this.aB) {
            return;
        }
        WeakReference<Context> weakReference = this.av;
        Context context = weakReference != null ? weakReference.get() : null;
        if (context != null) {
            a(mediaAdViewK, context);
        }
        this.aB = true;
        fq fqVar = mediaAdViewK.getChildAt(1) instanceof fq ? (fq) mediaAdViewK.getChildAt(1) : null;
        if (fqVar == null) {
            L();
            return;
        }
        is isVar2 = this.aA;
        if (isVar2 != null && !this.ap.equals(isVar2.getUri())) {
            L();
        }
        if (!this.aw) {
            if (!this.aD) {
                mediaAdViewK.getPlayButtonView().setVisibility(0);
            }
            mediaAdViewK.getProgressBarView().setVisibility(8);
        }
        if (!this.aw || this.ax) {
            return;
        }
        is isVar3 = this.aA;
        if (isVar3 == null || !isVar3.isPaused()) {
            a(fqVar, true);
        } else {
            this.aA.a(fqVar);
            fqVar.d(this.al.getWidth(), this.al.getHeight());
            this.aA.a(this);
            this.aA.resume();
        }
        N();
    }

    public void x() {
        is isVar;
        if (!this.aB || this.ax) {
            return;
        }
        this.aB = false;
        if (this.state == 1 && (isVar = this.aA) != null) {
            isVar.pause();
            this.state = 2;
        }
        is isVar2 = this.aA;
        if (isVar2 != null) {
            isVar2.a((is.a) null);
            this.aA.a((fq) null);
        }
    }

    @Override // com.my.target.is.a
    public void y() {
        Context context;
        WeakReference<ge> weakReference;
        ge geVar;
        this.started = false;
        this.aC = 0L;
        MediaAdView mediaAdViewK = K();
        if (mediaAdViewK != null) {
            ImageView imageView = mediaAdViewK.getImageView();
            ImageData image = this.videoBanner.getImage();
            if (image != null) {
                imageView.setImageBitmap(image.getBitmap());
            }
            imageView.setVisibility(0);
            if (!this.aD) {
                mediaAdViewK.getPlayButtonView().setVisibility(0);
            }
            mediaAdViewK.getProgressBarView().setVisibility(8);
            context = mediaAdViewK.getContext();
        } else {
            context = null;
        }
        if (this.ax && (weakReference = this.au) != null && (geVar = weakReference.get()) != null) {
            geVar.dY();
            context = geVar.getContext();
        }
        if (context != null) {
            l(context);
        }
    }

    @Override // com.my.target.is.a
    public void z() {
        WeakReference<ge> weakReference;
        ge geVar;
        if (this.state == 1) {
            return;
        }
        this.state = 1;
        MediaAdView mediaAdViewK = K();
        if (mediaAdViewK != null) {
            mediaAdViewK.getProgressBarView().setVisibility(8);
            mediaAdViewK.getPlayButtonView().setVisibility(8);
        }
        if (!this.ax || (weakReference = this.au) == null || (geVar = weakReference.get()) == null) {
            return;
        }
        if (this.aA != null) {
            fq adVideoView = geVar.getAdVideoView();
            adVideoView.d(this.al.getWidth(), this.al.getHeight());
            this.aA.a(adVideoView);
        }
        geVar.eb();
    }
}
