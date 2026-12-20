package com.my.target.instreamads;

import android.content.Context;
import com.my.target.ae;
import com.my.target.at;
import com.my.target.cf;
import com.my.target.co;
import com.my.target.common.BaseAd;
import com.my.target.common.models.VideoData;
import com.my.target.cr;
import com.my.target.f;
import com.my.target.fl;
import com.my.target.id;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class InstreamAd extends BaseAd {
    private static final int DEFAULT_LOADING_TIMEOUT_SECONDS = 10;
    private static final int MIN_LOADING_TIMEOUT_SECONDS = 5;
    private final Context context;
    private at engine;
    private boolean isFullscreen;
    private InstreamAdListener listener;
    private final AtomicBoolean loadOnce;
    private int loadingTimeoutSeconds;
    private float[] midpoints;
    private InstreamAdPlayer player;
    private co section;
    private float[] userMidpoints;
    private float videoDuration;
    private float volume;

    public static final class InstreamAdBanner {
        public final boolean allowClose;
        public final float allowCloseDelay;
        public final boolean allowPause;
        public final String ctaText;
        public final float duration;
        public final String id;
        public final int videoHeight;
        public final int videoWidth;

        private InstreamAdBanner(String str, boolean z, float f, float f2, int i, int i2, String str2, boolean z2) {
            this.id = str;
            this.allowClose = z;
            this.allowCloseDelay = f;
            this.duration = f2;
            this.videoHeight = i2;
            this.videoWidth = i;
            this.ctaText = str2;
            this.allowPause = z2;
        }

        public static InstreamAdBanner newBanner(cf cfVar) {
            return new InstreamAdBanner(cfVar.getId(), cfVar.isAllowClose(), cfVar.getAllowCloseDelay(), cfVar.getDuration(), cfVar.getWidth(), cfVar.getHeight(), cfVar.getCtaText(), cfVar.isAllowPause());
        }
    }

    public interface InstreamAdListener {
        void onBannerComplete(InstreamAd instreamAd, InstreamAdBanner instreamAdBanner);

        void onBannerPause(InstreamAd instreamAd, InstreamAdBanner instreamAdBanner);

        void onBannerResume(InstreamAd instreamAd, InstreamAdBanner instreamAdBanner);

        void onBannerStart(InstreamAd instreamAd, InstreamAdBanner instreamAdBanner);

        void onBannerTimeLeftChange(float f, float f2, InstreamAd instreamAd);

        void onComplete(String str, InstreamAd instreamAd);

        void onError(String str, InstreamAd instreamAd);

        void onLoad(InstreamAd instreamAd);

        void onNoAd(String str, InstreamAd instreamAd);
    }

    public InstreamAd(int i, Context context) {
        super(i, "instreamads");
        this.loadOnce = new AtomicBoolean();
        this.loadingTimeoutSeconds = 10;
        this.volume = 1.0f;
        this.context = context;
        setTrackingEnvironmentEnabled(false);
        ae.c("InstreamAd created. Version: 5.11.12");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResult(co coVar, String str) {
        if (this.listener != null) {
            if (coVar == null || !coVar.bT()) {
                InstreamAdListener instreamAdListener = this.listener;
                if (str == null) {
                    str = "no ad";
                }
                instreamAdListener.onNoAd(str, this);
                return;
            }
            this.section = coVar;
            at atVarA = at.a(this, coVar, this.adConfig);
            this.engine = atVarA;
            atVarA.e(this.loadingTimeoutSeconds);
            this.engine.setVolume(this.volume);
            InstreamAdPlayer instreamAdPlayer = this.player;
            if (instreamAdPlayer != null) {
                this.engine.setPlayer(instreamAdPlayer);
            }
            configureMidpoints(this.videoDuration, this.userMidpoints);
            this.listener.onLoad(this);
        }
    }

    private void start(String str) {
        at atVar = this.engine;
        if (atVar == null) {
            ae.a("Unable to start ad: not loaded yet");
        } else if (atVar.getPlayer() == null) {
            ae.a("Unable to start ad: player has not set");
        } else {
            this.engine.start(str);
        }
    }

    public void configureMidpoints(float f) {
        configureMidpoints(f, null);
    }

    public void configureMidpoints(float f, float[] fArr) {
        cr<VideoData> crVarV;
        String str;
        if (f <= 0.0f) {
            str = "midpoints are not configured, duration is not set or <= zero";
        } else {
            if (this.midpoints == null) {
                this.userMidpoints = fArr;
                this.videoDuration = f;
                co coVar = this.section;
                if (coVar == null || (crVarV = coVar.v("midroll")) == null) {
                    return;
                }
                float[] fArrA = id.a(crVarV, this.userMidpoints, f);
                this.midpoints = fArrA;
                at atVar = this.engine;
                if (atVar != null) {
                    atVar.a(fArrA);
                    return;
                }
                return;
            }
            str = "midpoints already configured";
        }
        ae.a(str);
    }

    public void configureMidpointsPercents(float f, float[] fArr) {
        if (fArr == null) {
            configureMidpoints(f);
        } else {
            configureMidpoints(f, id.a(f, fArr));
        }
    }

    public void destroy() {
        this.listener = null;
        at atVar = this.engine;
        if (atVar != null) {
            atVar.destroy();
        }
    }

    public InstreamAdListener getListener() {
        return this.listener;
    }

    public int getLoadingTimeout() {
        return this.loadingTimeoutSeconds;
    }

    public float[] getMidPoints() {
        float[] fArr = this.midpoints;
        return fArr == null ? new float[0] : (float[]) fArr.clone();
    }

    public InstreamAdPlayer getPlayer() {
        return this.player;
    }

    public int getVideoQuality() {
        return this.adConfig.getVideoQuality();
    }

    public List<String> getVideoSectionNames() {
        if (this.section == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<cr<VideoData>> arrayListBS = this.section.bS();
        if (arrayListBS.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        for (cr<VideoData> crVar : arrayListBS) {
            if (crVar.getBannersCount() > 0 || crVar.ce()) {
                arrayList.add(crVar.getName());
            }
        }
        return arrayList;
    }

    public float getVolume() {
        at atVar = this.engine;
        return atVar != null ? atVar.getVolume() : this.volume;
    }

    public void handleClick() {
        at atVar = this.engine;
        if (atVar != null) {
            atVar.handleClick();
        }
    }

    public boolean isFullscreen() {
        return this.isFullscreen;
    }

    public void load() {
        if (this.loadOnce.compareAndSet(false, true)) {
            f.a(this.adConfig, this.loadingTimeoutSeconds).a(new f.b() { // from class: com.my.target.instreamads.InstreamAd.1
                @Override // com.my.target.b.InterfaceC0165b
                public void onResult(co coVar, String str) {
                    InstreamAd.this.handleResult(coVar, str);
                }
            }).a(this.context);
            return;
        }
        ae.b(this + " instance just loaded once, don't call load() more than one time per instance");
    }

    public void pause() {
        at atVar = this.engine;
        if (atVar != null) {
            atVar.pause();
        }
    }

    public void resume() {
        at atVar = this.engine;
        if (atVar != null) {
            atVar.resume();
        }
    }

    public void setFullscreen(boolean z) {
        this.isFullscreen = z;
        at atVar = this.engine;
        if (atVar != null) {
            atVar.setFullscreen(z);
        }
    }

    public void setListener(InstreamAdListener instreamAdListener) {
        this.listener = instreamAdListener;
    }

    public void setLoadingTimeout(int i) {
        if (i < 5) {
            ae.a("unable to set ad loading timeout < 5, set to 5 seconds");
            this.loadingTimeoutSeconds = 5;
        } else {
            ae.a("ad loading timeout set to " + i + " seconds");
            this.loadingTimeoutSeconds = i;
        }
        at atVar = this.engine;
        if (atVar != null) {
            atVar.e(this.loadingTimeoutSeconds);
        }
    }

    public void setPlayer(InstreamAdPlayer instreamAdPlayer) {
        this.player = instreamAdPlayer;
        at atVar = this.engine;
        if (atVar != null) {
            atVar.setPlayer(instreamAdPlayer);
        }
    }

    public void setVideoQuality(int i) {
        this.adConfig.setVideoQuality(i);
    }

    public void setVolume(float f) {
        if (Float.compare(f, 0.0f) < 0 || Float.compare(f, 1.0f) > 0) {
            ae.a("unable to set volume" + f + ", volume must be in range [0..1]");
            return;
        }
        this.volume = f;
        at atVar = this.engine;
        if (atVar != null) {
            atVar.setVolume(f);
        }
    }

    public void skip() {
        at atVar = this.engine;
        if (atVar != null) {
            atVar.skip();
        }
    }

    public void skipBanner() {
        at atVar = this.engine;
        if (atVar != null) {
            atVar.skipBanner();
        }
    }

    public void startMidroll(float f) {
        at atVar = this.engine;
        if (atVar == null) {
            ae.a("Unable to start ad: not loaded yet");
        } else if (atVar.getPlayer() == null) {
            ae.a("Unable to start ad: player has not set");
        } else {
            this.engine.startMidroll(f);
        }
    }

    public void startPauseroll() {
        start("pauseroll");
    }

    public void startPostroll() {
        start("postroll");
    }

    public void startPreroll() {
        start("preroll");
    }

    public void stop() {
        at atVar = this.engine;
        if (atVar != null) {
            atVar.stop();
        }
    }

    public void swapPlayer(InstreamAdPlayer instreamAdPlayer) {
        this.player = instreamAdPlayer;
        at atVar = this.engine;
        if (atVar != null) {
            atVar.swapPlayer(instreamAdPlayer);
        }
    }

    public void useDefaultPlayer() {
        setPlayer(new fl(this.context));
    }
}
