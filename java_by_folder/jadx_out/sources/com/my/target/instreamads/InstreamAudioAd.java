package com.my.target.instreamads;

import android.content.Context;
import android.text.TextUtils;
import com.my.target.ae;
import com.my.target.au;
import com.my.target.bz;
import com.my.target.cf;
import com.my.target.common.BaseAd;
import com.my.target.common.models.AudioData;
import com.my.target.common.models.ShareButtonData;
import com.my.target.cp;
import com.my.target.cr;
import com.my.target.i;
import com.my.target.id;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class InstreamAudioAd extends BaseAd {
    private static final int DEFAULT_LOADING_TIMEOUT_SECONDS = 10;
    private static final int MIN_LOADING_TIMEOUT_SECONDS = 5;
    private float audioDuration;
    private final Context context;
    private au engine;
    private InstreamAudioAdListener listener;
    private final AtomicBoolean loadOnce;
    private int loadingTimeoutSeconds;
    private float[] midpoints;
    private InstreamAudioAdPlayer player;
    private cp section;
    private float[] userMidpoints;
    private float volume;

    public static final class InstreamAdCompanionBanner {
        public final String adSlotID;
        public final String apiFramework;
        public final int assetHeight;
        public final int assetWidth;
        public final int expandedHeight;
        public final int expandedWidth;
        public final int height;
        public final String htmlResource;
        public final String iframeResource;
        public final boolean isClickable;
        public final String required;
        public final String staticResource;
        public final int width;

        private InstreamAdCompanionBanner(int i, int i2, int i3, int i4, int i5, int i6, boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
            this.width = i;
            this.height = i2;
            this.assetWidth = i3;
            this.assetHeight = i4;
            this.expandedWidth = i5;
            this.expandedHeight = i6;
            this.isClickable = z;
            this.staticResource = str;
            this.iframeResource = str2;
            this.htmlResource = str3;
            this.apiFramework = str4;
            this.adSlotID = str5;
            this.required = str6;
        }

        public static InstreamAdCompanionBanner newBanner(bz bzVar) {
            return new InstreamAdCompanionBanner(bzVar.getWidth(), bzVar.getHeight(), bzVar.getAssetWidth(), bzVar.getAssetHeight(), bzVar.getExpandedWidth(), bzVar.getExpandedHeight(), !TextUtils.isEmpty(bzVar.getTrackingLink()), bzVar.getStaticResource(), bzVar.getIframeResource(), bzVar.getHtmlResource(), bzVar.getApiFramework(), bzVar.getAdSlotID(), bzVar.getRequired());
        }
    }

    public static final class InstreamAudioAdBanner {
        public final String adText;
        public final boolean allowPause;
        public final boolean allowSeek;
        public final boolean allowSkip;
        public final boolean allowTrackChange;
        public final List<InstreamAdCompanionBanner> companionBanners;
        public final float duration;
        public final ArrayList<ShareButtonData> shareButtonDatas;

        private InstreamAudioAdBanner(boolean z, boolean z2, boolean z3, float f, String str, boolean z4, ArrayList<ShareButtonData> arrayList, List<InstreamAdCompanionBanner> list) {
            this.allowSeek = z;
            this.allowSkip = z2;
            this.allowPause = z4;
            this.allowTrackChange = z3;
            this.duration = f;
            this.adText = str;
            this.shareButtonDatas = arrayList;
            this.companionBanners = list;
        }

        public static InstreamAudioAdBanner newBanner(cf<AudioData> cfVar) {
            ArrayList arrayList = new ArrayList();
            Iterator<bz> it = cfVar.getCompanionBanners().iterator();
            while (it.hasNext()) {
                arrayList.add(InstreamAdCompanionBanner.newBanner(it.next()));
            }
            return new InstreamAudioAdBanner(cfVar.isAllowSeek(), cfVar.isAllowSkip(), cfVar.isAllowTrackChange(), cfVar.getDuration(), cfVar.getAdText(), cfVar.isAllowPause(), cfVar.getShareButtonDatas(), arrayList);
        }
    }

    public interface InstreamAudioAdListener {
        void onBannerComplete(InstreamAudioAd instreamAudioAd, InstreamAudioAdBanner instreamAudioAdBanner);

        void onBannerStart(InstreamAudioAd instreamAudioAd, InstreamAudioAdBanner instreamAudioAdBanner);

        void onBannerTimeLeftChange(float f, float f2, InstreamAudioAd instreamAudioAd);

        void onComplete(String str, InstreamAudioAd instreamAudioAd);

        void onError(String str, InstreamAudioAd instreamAudioAd);

        void onLoad(InstreamAudioAd instreamAudioAd);

        void onNoAd(String str, InstreamAudioAd instreamAudioAd);
    }

    public InstreamAudioAd(int i, Context context) {
        super(i, "instreamaudioads");
        this.loadOnce = new AtomicBoolean();
        this.loadingTimeoutSeconds = 10;
        this.volume = 1.0f;
        this.context = context;
        setTrackingEnvironmentEnabled(false);
        ae.c("InstreamAudioAd created. Version: 5.11.12");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResult(cp cpVar, String str) {
        if (this.listener != null) {
            if (cpVar == null || !cpVar.bT()) {
                InstreamAudioAdListener instreamAudioAdListener = this.listener;
                if (str == null) {
                    str = "no ad";
                }
                instreamAudioAdListener.onNoAd(str, this);
                return;
            }
            this.section = cpVar;
            au auVarA = au.a(this, cpVar, this.adConfig);
            this.engine = auVarA;
            auVarA.e(this.loadingTimeoutSeconds);
            this.engine.setVolume(this.volume);
            InstreamAudioAdPlayer instreamAudioAdPlayer = this.player;
            if (instreamAudioAdPlayer != null) {
                this.engine.setPlayer(instreamAudioAdPlayer);
            }
            configureMidpoints(this.audioDuration, this.userMidpoints);
            this.listener.onLoad(this);
        }
    }

    private void start(String str) {
        au auVar = this.engine;
        if (auVar == null) {
            ae.a("Unable to start ad: not loaded yet");
        } else if (auVar.getPlayer() == null) {
            ae.a("Unable to start ad: player has not set");
        } else {
            this.engine.start(str);
        }
    }

    public void configureMidpoints(float f) {
        configureMidpoints(f, null);
    }

    public void configureMidpoints(float f, float[] fArr) {
        cr<AudioData> crVarW;
        String str;
        if (f <= 0.0f) {
            str = "midpoints are not configured, duration is not set or <= zero";
        } else {
            if (this.midpoints == null) {
                this.userMidpoints = fArr;
                this.audioDuration = f;
                cp cpVar = this.section;
                if (cpVar == null || (crVarW = cpVar.w("midroll")) == null) {
                    return;
                }
                float[] fArrA = id.a(crVarW, this.userMidpoints, f);
                this.midpoints = fArrA;
                au auVar = this.engine;
                if (auVar != null) {
                    auVar.a(fArrA);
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
        au auVar = this.engine;
        if (auVar != null) {
            auVar.destroy();
        }
    }

    public InstreamAudioAdBanner getCurrentBanner() {
        au auVar = this.engine;
        if (auVar != null) {
            return auVar.getCurrentBanner();
        }
        return null;
    }

    public InstreamAudioAdListener getListener() {
        return this.listener;
    }

    public int getLoadingTimeout() {
        return this.loadingTimeoutSeconds;
    }

    public float[] getMidPoints() {
        float[] fArr = this.midpoints;
        return fArr == null ? new float[0] : (float[]) fArr.clone();
    }

    public InstreamAudioAdPlayer getPlayer() {
        return this.player;
    }

    public float getVolume() {
        au auVar = this.engine;
        return auVar != null ? auVar.getVolume() : this.volume;
    }

    public void handleCompanionClick(InstreamAdCompanionBanner instreamAdCompanionBanner) {
        au auVar = this.engine;
        if (auVar != null) {
            auVar.handleCompanionClick(instreamAdCompanionBanner);
        }
    }

    public void handleCompanionClick(InstreamAdCompanionBanner instreamAdCompanionBanner, Context context) {
        au auVar = this.engine;
        if (auVar != null) {
            auVar.handleCompanionClick(instreamAdCompanionBanner, context);
        }
    }

    public void handleCompanionShow(InstreamAdCompanionBanner instreamAdCompanionBanner) {
        au auVar = this.engine;
        if (auVar != null) {
            auVar.handleCompanionShow(instreamAdCompanionBanner);
        }
    }

    public void load() {
        if (this.loadOnce.compareAndSet(false, true)) {
            i.a(this.adConfig, this.loadingTimeoutSeconds).a(new i.b() { // from class: com.my.target.instreamads.InstreamAudioAd.1
                @Override // com.my.target.b.InterfaceC0165b
                public void onResult(cp cpVar, String str) {
                    InstreamAudioAd.this.handleResult(cpVar, str);
                }
            }).a(this.context);
            return;
        }
        ae.b(this + " instance just loaded once, don't call load() more than one time per instance");
    }

    public void pause() {
        au auVar = this.engine;
        if (auVar != null) {
            auVar.pause();
        }
    }

    public void resume() {
        au auVar = this.engine;
        if (auVar != null) {
            auVar.resume();
        }
    }

    public void setListener(InstreamAudioAdListener instreamAudioAdListener) {
        this.listener = instreamAudioAdListener;
    }

    public void setLoadingTimeout(int i) {
        if (i < 5) {
            ae.a("unable to set ad loading timeout < 5, set to 5 seconds");
            this.loadingTimeoutSeconds = 5;
        } else {
            ae.a("ad loading timeout set to " + i + " seconds");
            this.loadingTimeoutSeconds = i;
        }
        au auVar = this.engine;
        if (auVar != null) {
            auVar.e(this.loadingTimeoutSeconds);
        }
    }

    public void setPlayer(InstreamAudioAdPlayer instreamAudioAdPlayer) {
        this.player = instreamAudioAdPlayer;
        au auVar = this.engine;
        if (auVar != null) {
            auVar.setPlayer(instreamAudioAdPlayer);
        }
    }

    public void setVolume(float f) {
        if (Float.compare(f, 0.0f) < 0 || Float.compare(f, 1.0f) > 0) {
            ae.a("unable to set volume" + f + ", volume must be in range [0..1]");
            return;
        }
        this.volume = f;
        au auVar = this.engine;
        if (auVar != null) {
            auVar.setVolume(f);
        }
    }

    public void skip() {
        au auVar = this.engine;
        if (auVar != null) {
            auVar.skip();
        }
    }

    public void skipBanner() {
        au auVar = this.engine;
        if (auVar != null) {
            auVar.skipBanner();
        }
    }

    public void startMidroll(float f) {
        au auVar = this.engine;
        if (auVar == null) {
            ae.a("Unable to start ad: not loaded yet");
        } else if (auVar.getPlayer() == null) {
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
        au auVar = this.engine;
        if (auVar != null) {
            auVar.stop();
        }
    }
}
