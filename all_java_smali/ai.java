package com.my.target;

import android.content.Context;
import android.net.Uri;
import com.my.target.common.models.AudioData;
import com.my.target.instreamads.InstreamAudioAdPlayer;
import java.util.Stack;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ai {
    private final a G;
    private final c I;
    private b L;
    private cf<AudioData> M;
    private int N;
    private float O;
    private boolean Q;
    private InstreamAudioAdPlayer player;
    private float volume = 1.0f;
    private int P = 10;
    private int R = 0;
    private final ik H = ik.J(200);
    private final Stack<cx> J = new Stack<>();
    private final ii K = ii.eP();

    class a implements InstreamAudioAdPlayer.AdPlayerListener {
        private float volume;

        private a() {
            this.volume = 1.0f;
        }

        @Override // com.my.target.instreamads.InstreamAudioAdPlayer.AdPlayerListener
        public void onAdAudioCompleted() {
            if (ai.this.R != 2) {
                if (ai.this.M != null && ai.this.L != null) {
                    ai.this.r();
                    cf cfVar = ai.this.M;
                    ai.this.M = null;
                    if (cfVar != null) {
                        float duration = cfVar.getDuration();
                        ai.this.K.d(duration, duration);
                        ai.this.L.d(cfVar);
                    }
                }
                ai.this.R = 2;
            }
            ai.this.H.e(ai.this.I);
        }

        @Override // com.my.target.instreamads.InstreamAudioAdPlayer.AdPlayerListener
        public void onAdAudioError(String str) {
            if (ai.this.player != null) {
                ai.this.player.stopAdAudio();
            }
            if (ai.this.M != null && ai.this.L != null) {
                ai.this.L.a(str, ai.this.M);
            }
            ai.this.K.eT();
            ai.this.H.e(ai.this.I);
        }

        @Override // com.my.target.instreamads.InstreamAudioAdPlayer.AdPlayerListener
        public void onAdAudioPaused() {
            Context context = ai.this.getContext();
            if (ai.this.M != null && context != null) {
                ai.this.K.eQ();
            }
            ai.this.H.e(ai.this.I);
        }

        @Override // com.my.target.instreamads.InstreamAudioAdPlayer.AdPlayerListener
        public void onAdAudioResumed() {
            Context context = ai.this.getContext();
            if (ai.this.M != null && context != null) {
                ai.this.K.trackResume();
            }
            ai.this.H.d(ai.this.I);
        }

        @Override // com.my.target.instreamads.InstreamAudioAdPlayer.AdPlayerListener
        public void onAdAudioStarted() {
            ai.this.R = 1;
            if (!ai.this.Q && ai.this.player != null) {
                ai aiVar = ai.this;
                aiVar.b(aiVar.player.getAdAudioDuration());
            }
            ai.this.H.d(ai.this.I);
        }

        @Override // com.my.target.instreamads.InstreamAudioAdPlayer.AdPlayerListener
        public void onAdAudioStopped() {
            if (ai.this.R == 1) {
                if (ai.this.M != null && ai.this.L != null) {
                    ai.this.K.eR();
                    ai.this.L.c(ai.this.M);
                }
                ai.this.R = 0;
            }
            ai.this.H.e(ai.this.I);
        }

        @Override // com.my.target.instreamads.InstreamAudioAdPlayer.AdPlayerListener
        public void onVolumeChanged(float f) {
            ii iiVar;
            boolean z;
            float f2 = this.volume;
            if (f == f2) {
                return;
            }
            if (f2 <= 0.0f || f > 0.0f) {
                if (this.volume != 0.0f || f <= 0.0f || ai.this.getContext() == null || ai.this.M == null) {
                    return;
                }
                iiVar = ai.this.K;
                z = true;
            } else {
                if (ai.this.getContext() == null || ai.this.M == null) {
                    return;
                }
                iiVar = ai.this.K;
                z = false;
            }
            iiVar.P(z);
            this.volume = f;
            ai.this.volume = f;
        }
    }

    public interface b {
        void a(float f, float f2, cf cfVar);

        void a(String str, cf cfVar);

        void b(cf cfVar);

        void c(cf cfVar);

        void d(cf cfVar);
    }

    class c implements Runnable {
        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ai.this.r();
        }
    }

    private ai() {
        this.G = new a();
        this.I = new c();
    }

    private void a(float f) {
        cf<AudioData> cfVar;
        this.K.d(f, f);
        b bVar = this.L;
        if (bVar != null && (cfVar = this.M) != null) {
            bVar.a(0.0f, f, cfVar);
        }
        t();
    }

    private void a(float f, float f2, float f3) {
        cf<AudioData> cfVar;
        this.N = 0;
        this.O = f2;
        if (f2 >= f3) {
            a(f3);
            return;
        }
        this.K.d(f2, f3);
        b bVar = this.L;
        if (bVar == null || (cfVar = this.M) == null) {
            return;
        }
        bVar.a(f, f3, cfVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(float f) {
        cf<AudioData> cfVar;
        b bVar;
        cf<AudioData> cfVar2 = this.M;
        if (cfVar2 != null && (bVar = this.L) != null) {
            bVar.b(cfVar2);
        }
        b bVar2 = this.L;
        if (bVar2 != null && (cfVar = this.M) != null) {
            bVar2.a(0.0f, f, cfVar);
        }
        this.K.d(0.0f, f);
        this.Q = true;
    }

    public static ai q() {
        return new ai();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        float adAudioDuration;
        float adAudioPosition;
        float f;
        InstreamAudioAdPlayer instreamAudioAdPlayer;
        cf<AudioData> cfVar = this.M;
        float duration = cfVar != null ? cfVar.getDuration() : 0.0f;
        if (this.M == null) {
            this.H.e(this.I);
            return;
        }
        if (this.R != 1 || (instreamAudioAdPlayer = this.player) == null) {
            adAudioDuration = 0.0f;
            adAudioPosition = 0.0f;
            f = 0.0f;
        } else {
            adAudioDuration = instreamAudioAdPlayer.getAdAudioDuration();
            adAudioPosition = this.player.getAdAudioPosition();
            f = duration - adAudioPosition;
        }
        if (this.R != 1 || this.O == adAudioPosition || adAudioDuration <= 0.0f) {
            this.N++;
        } else {
            a(f, adAudioPosition, duration);
        }
        if (this.N >= (this.P * 1000) / 200) {
            s();
        }
    }

    private void s() {
        cf<AudioData> cfVar;
        ae.a("video freeze more then " + this.P + " seconds, stopping");
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.player;
        if (instreamAudioAdPlayer != null) {
            instreamAudioAdPlayer.stopAdAudio();
        }
        this.H.e(this.I);
        this.K.eU();
        b bVar = this.L;
        if (bVar == null || (cfVar = this.M) == null) {
            return;
        }
        bVar.a("Timeout", cfVar);
    }

    private void t() {
        b bVar;
        this.H.e(this.I);
        if (this.R != 2) {
            this.R = 2;
            InstreamAudioAdPlayer instreamAudioAdPlayer = this.player;
            if (instreamAudioAdPlayer != null) {
                instreamAudioAdPlayer.stopAdAudio();
            }
            cf<AudioData> cfVar = this.M;
            if (cfVar == null || (bVar = this.L) == null) {
                return;
            }
            this.M = null;
            bVar.d(cfVar);
        }
    }

    public void a(b bVar) {
        this.L = bVar;
    }

    public void a(cf<AudioData> cfVar) {
        this.M = cfVar;
        this.K.i(cfVar);
        this.Q = false;
        cfVar.getStatHolder().c(this.J);
        AudioData audioData = (AudioData) cfVar.getMediaData();
        if (audioData == null) {
            return;
        }
        Uri uri = Uri.parse(audioData.getUrl());
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.player;
        if (instreamAudioAdPlayer != null) {
            instreamAudioAdPlayer.setVolume(this.volume);
            this.player.playAdAudio(uri);
        }
    }

    public void destroy() {
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.player;
        if (instreamAudioAdPlayer != null) {
            instreamAudioAdPlayer.destroy();
        }
        this.player = null;
    }

    public Context getContext() {
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.player;
        if (instreamAudioAdPlayer == null) {
            return null;
        }
        return instreamAudioAdPlayer.getCurrentContext();
    }

    public InstreamAudioAdPlayer getPlayer() {
        return this.player;
    }

    public float getVolume() {
        return this.volume;
    }

    public void pause() {
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.player;
        if (instreamAudioAdPlayer != null) {
            instreamAudioAdPlayer.pauseAdAudio();
        }
    }

    public void resume() {
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.player;
        if (instreamAudioAdPlayer != null) {
            instreamAudioAdPlayer.resumeAdAudio();
        }
    }

    public void setConnectionTimeout(int i) {
        this.P = i;
    }

    public void setPlayer(InstreamAudioAdPlayer instreamAudioAdPlayer) {
        InstreamAudioAdPlayer instreamAudioAdPlayer2 = this.player;
        if (instreamAudioAdPlayer2 != null) {
            instreamAudioAdPlayer2.setAdPlayerListener(null);
        }
        this.player = instreamAudioAdPlayer;
        if (instreamAudioAdPlayer == null) {
            this.K.setContext(null);
        } else {
            instreamAudioAdPlayer.setAdPlayerListener(this.G);
            this.K.setContext(instreamAudioAdPlayer.getCurrentContext());
        }
    }

    public void setVolume(float f) {
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.player;
        if (instreamAudioAdPlayer != null) {
            instreamAudioAdPlayer.setVolume(f);
        }
        this.volume = f;
    }

    public void stop() {
        if (this.R == 1) {
            if (this.M != null && this.L != null) {
                this.K.eR();
                this.L.c(this.M);
            }
            this.R = 0;
        }
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.player;
        if (instreamAudioAdPlayer != null) {
            instreamAudioAdPlayer.stopAdAudio();
        }
    }
}
