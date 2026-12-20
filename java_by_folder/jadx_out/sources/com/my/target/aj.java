package com.my.target;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.my.target.common.models.VideoData;
import com.my.target.instreamads.InstreamAdPlayer;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class aj {
    private cf<VideoData> M;
    private int N;
    private float O;
    private boolean Q;
    private final a T;
    private final b U;
    private ir V;
    private c W;
    private InstreamAdPlayer player;
    private float volume = 1.0f;
    private int P = 10;
    private int R = 0;
    private final ik H = ik.J(200);
    private final ii K = ii.eP();

    class a implements InstreamAdPlayer.AdPlayerListener {
        private float volume;

        private a() {
            this.volume = 1.0f;
        }

        @Override // com.my.target.instreamads.InstreamAdPlayer.AdPlayerListener
        public void onAdVideoCompleted() {
            if (aj.this.R != 2) {
                if (aj.this.M != null && aj.this.W != null) {
                    aj.this.r();
                    if (aj.this.M != null) {
                        cf cfVar = aj.this.M;
                        aj.this.v();
                        float duration = cfVar.getDuration();
                        aj.this.K.d(duration, duration);
                        aj.this.W.d(cfVar);
                    }
                }
                aj.this.R = 2;
            }
            aj.this.H.e(aj.this.U);
        }

        @Override // com.my.target.instreamads.InstreamAdPlayer.AdPlayerListener
        public void onAdVideoError(String str) {
            if (aj.this.player != null) {
                aj.this.player.stopAdVideo();
            }
            if (aj.this.M != null && aj.this.W != null) {
                aj.this.W.a(str, aj.this.M);
            }
            aj.this.K.eT();
            aj.this.H.e(aj.this.U);
            aj.this.v();
        }

        @Override // com.my.target.instreamads.InstreamAdPlayer.AdPlayerListener
        public void onAdVideoPaused() {
            aj.this.K.eQ();
            aj.this.H.e(aj.this.U);
            if (aj.this.M == null || aj.this.W == null) {
                return;
            }
            aj.this.W.e(aj.this.M);
        }

        @Override // com.my.target.instreamads.InstreamAdPlayer.AdPlayerListener
        public void onAdVideoResumed() {
            aj.this.K.trackResume();
            aj.this.H.d(aj.this.U);
            if (aj.this.M == null || aj.this.W == null) {
                return;
            }
            aj.this.W.f(aj.this.M);
        }

        @Override // com.my.target.instreamads.InstreamAdPlayer.AdPlayerListener
        public void onAdVideoStarted() {
            aj.this.R = 1;
            if (!aj.this.Q && aj.this.player != null) {
                aj ajVar = aj.this;
                ajVar.b(ajVar.player.getAdVideoDuration());
            }
            aj.this.H.d(aj.this.U);
        }

        @Override // com.my.target.instreamads.InstreamAdPlayer.AdPlayerListener
        public void onAdVideoStopped() {
            if (aj.this.R == 1) {
                if (aj.this.M != null && aj.this.W != null) {
                    aj.this.K.eR();
                    aj.this.W.c(aj.this.M);
                }
                aj.this.R = 0;
            }
            aj.this.H.e(aj.this.U);
        }

        @Override // com.my.target.instreamads.InstreamAdPlayer.AdPlayerListener
        public void onVolumeChanged(float f) {
            ii iiVar;
            boolean z;
            float f2 = this.volume;
            if (f == f2) {
                return;
            }
            if (f2 <= 0.0f || f > 0.0f) {
                if (this.volume != 0.0f || f <= 0.0f || aj.this.getContext() == null || aj.this.M == null) {
                    return;
                }
                iiVar = aj.this.K;
                z = true;
            } else {
                if (aj.this.getContext() == null || aj.this.M == null) {
                    return;
                }
                iiVar = aj.this.K;
                z = false;
            }
            iiVar.P(z);
            this.volume = f;
            aj.this.volume = f;
        }
    }

    class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            aj.this.r();
        }
    }

    public interface c {
        void a(float f, float f2, cf cfVar);

        void a(String str, cf cfVar);

        void b(cf cfVar);

        void c(cf cfVar);

        void d(cf cfVar);

        void e(cf cfVar);

        void f(cf cfVar);
    }

    private aj() {
        this.T = new a();
        this.U = new b();
    }

    private void a(float f, float f2, float f3) {
        cf<VideoData> cfVar;
        this.N = 0;
        this.O = f2;
        if (f2 >= f3) {
            c(f3);
            return;
        }
        this.K.d(f2, f3);
        ir irVar = this.V;
        if (irVar != null) {
            irVar.p(f2);
        }
        c cVar = this.W;
        if (cVar == null || (cfVar = this.M) == null) {
            return;
        }
        cVar.a(f, f3, cfVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(float f) {
        cf<VideoData> cfVar;
        c cVar;
        cf<VideoData> cfVar2 = this.M;
        if (cfVar2 != null && (cVar = this.W) != null) {
            cVar.b(cfVar2);
        }
        c cVar2 = this.W;
        if (cVar2 != null && (cfVar = this.M) != null) {
            cVar2.a(f, f, cfVar);
        }
        this.K.d(0.0f, f);
        this.Q = true;
    }

    private void c(float f) {
        cf<VideoData> cfVar;
        this.K.d(f, f);
        this.O = f;
        ir irVar = this.V;
        if (irVar != null) {
            irVar.p(f);
        }
        c cVar = this.W;
        if (cVar != null && (cfVar = this.M) != null) {
            cVar.a(0.0f, f, cfVar);
        }
        t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        float adVideoDuration;
        float adVideoPosition;
        float f;
        InstreamAdPlayer instreamAdPlayer;
        cf<VideoData> cfVar = this.M;
        float duration = cfVar != null ? cfVar.getDuration() : 0.0f;
        if (this.M == null) {
            this.H.e(this.U);
            return;
        }
        if (this.R != 1 || (instreamAdPlayer = this.player) == null) {
            adVideoDuration = 0.0f;
            adVideoPosition = 0.0f;
            f = 0.0f;
        } else {
            adVideoDuration = instreamAdPlayer.getAdVideoDuration();
            adVideoPosition = this.player.getAdVideoPosition();
            f = duration - adVideoPosition;
        }
        if (this.R != 1 || this.O == adVideoPosition || adVideoDuration <= 0.0f) {
            this.N++;
        } else {
            a(f, adVideoPosition, duration);
        }
        if (this.N >= (this.P * 1000) / 200) {
            s();
        }
    }

    private void s() {
        cf<VideoData> cfVar;
        ae.a("video freeze more then " + this.P + " seconds, stopping");
        InstreamAdPlayer instreamAdPlayer = this.player;
        if (instreamAdPlayer != null) {
            instreamAdPlayer.stopAdVideo();
        }
        this.H.e(this.U);
        this.K.eU();
        c cVar = this.W;
        if (cVar != null && (cfVar = this.M) != null) {
            cVar.a("Timeout", cfVar);
        }
        v();
    }

    private void t() {
        c cVar;
        this.H.e(this.U);
        if (this.R != 2) {
            this.R = 2;
            InstreamAdPlayer instreamAdPlayer = this.player;
            if (instreamAdPlayer != null) {
                instreamAdPlayer.stopAdVideo();
            }
            cf<VideoData> cfVar = this.M;
            v();
            if (cfVar == null || (cVar = this.W) == null) {
                return;
            }
            cVar.d(cfVar);
        }
    }

    public static aj u() {
        return new aj();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        this.M = null;
        ir irVar = this.V;
        if (irVar != null) {
            irVar.destroy();
            this.V = null;
        }
    }

    public void a(c cVar) {
        this.W = cVar;
    }

    public void a(cf<VideoData> cfVar) {
        this.M = cfVar;
        this.Q = false;
        this.K.i(cfVar);
        ir irVarC = ir.c(cfVar.getStatHolder());
        this.V = irVarC;
        InstreamAdPlayer instreamAdPlayer = this.player;
        if (instreamAdPlayer != null) {
            irVarC.setView(instreamAdPlayer.getView());
        }
        VideoData videoData = (VideoData) cfVar.getMediaData();
        if (videoData == null) {
            return;
        }
        Uri uri = Uri.parse(videoData.getUrl());
        InstreamAdPlayer instreamAdPlayer2 = this.player;
        if (instreamAdPlayer2 != null) {
            instreamAdPlayer2.setVolume(this.volume);
            this.player.playAdVideo(uri, videoData.getWidth(), videoData.getHeight());
        }
    }

    public void destroy() {
        InstreamAdPlayer instreamAdPlayer = this.player;
        if (instreamAdPlayer != null) {
            instreamAdPlayer.destroy();
        }
        this.player = null;
        v();
    }

    public Context getContext() {
        InstreamAdPlayer instreamAdPlayer = this.player;
        if (instreamAdPlayer == null) {
            return null;
        }
        return instreamAdPlayer.getView().getContext();
    }

    public InstreamAdPlayer getPlayer() {
        return this.player;
    }

    public float getVolume() {
        return this.volume;
    }

    public void pause() {
        InstreamAdPlayer instreamAdPlayer = this.player;
        if (instreamAdPlayer != null) {
            instreamAdPlayer.pauseAdVideo();
        }
    }

    public void resume() {
        InstreamAdPlayer instreamAdPlayer = this.player;
        if (instreamAdPlayer != null) {
            instreamAdPlayer.resumeAdVideo();
        }
    }

    public void setConnectionTimeout(int i) {
        this.P = i;
    }

    public void setPlayer(InstreamAdPlayer instreamAdPlayer) {
        InstreamAdPlayer instreamAdPlayer2 = this.player;
        if (instreamAdPlayer2 != null) {
            instreamAdPlayer2.setAdPlayerListener(null);
        }
        this.player = instreamAdPlayer;
        if (instreamAdPlayer == null) {
            ir irVar = this.V;
            if (irVar != null) {
                irVar.setView(null);
            }
            this.K.setContext(null);
            return;
        }
        View view = instreamAdPlayer.getView();
        ir irVar2 = this.V;
        if (irVar2 != null) {
            irVar2.setView(view);
        }
        instreamAdPlayer.setAdPlayerListener(this.T);
        this.K.setContext(view.getContext());
    }

    public void setVolume(float f) {
        InstreamAdPlayer instreamAdPlayer = this.player;
        if (instreamAdPlayer != null) {
            instreamAdPlayer.setVolume(f);
        }
        this.volume = f;
    }

    public void stop() {
        if (this.R == 1) {
            if (this.M != null && this.W != null) {
                this.K.eR();
                this.W.c(this.M);
            }
            this.R = 0;
        }
        InstreamAdPlayer instreamAdPlayer = this.player;
        if (instreamAdPlayer != null) {
            instreamAdPlayer.stopAdVideo();
        }
        v();
    }

    public void swapPlayer(InstreamAdPlayer instreamAdPlayer) {
        ii iiVar;
        VideoData videoData;
        InstreamAdPlayer instreamAdPlayer2 = this.player;
        Context context = null;
        if (instreamAdPlayer2 != null) {
            instreamAdPlayer2.setAdPlayerListener(null);
            this.player.stopAdVideo();
        }
        this.player = instreamAdPlayer;
        ir irVar = this.V;
        if (instreamAdPlayer != null) {
            if (irVar != null) {
                irVar.setView(instreamAdPlayer.getView());
            }
            instreamAdPlayer.setAdPlayerListener(this.T);
            iiVar = this.K;
            context = instreamAdPlayer.getView().getContext();
        } else {
            if (irVar != null) {
                irVar.setView(null);
            }
            iiVar = this.K;
        }
        iiVar.setContext(context);
        cf<VideoData> cfVar = this.M;
        if (cfVar == null || (videoData = (VideoData) cfVar.getMediaData()) == null) {
            return;
        }
        Uri uri = Uri.parse(videoData.getUrl());
        if (instreamAdPlayer != null) {
            instreamAdPlayer.setVolume(this.volume);
            instreamAdPlayer.playAdVideo(uri, videoData.getWidth(), videoData.getHeight(), this.O);
        }
    }
}
