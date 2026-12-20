package com.my.target;

import android.content.Context;
import android.view.View;
import com.ironsource.sdk.constants.Constants;
import com.my.target.common.BaseAd;
import java.util.ArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class InstreamResearch extends BaseAd {
    private br banner;
    private final Context context;
    private final int duration;
    private int lastPosition;
    private InstreamResearchListener listener;
    private z researchProgressTracker;
    private aa researchViewabilityTracker;
    private int state;

    public interface InstreamResearchListener {
        void onLoad(InstreamResearch instreamResearch);

        void onNoData(InstreamResearch instreamResearch, String str);
    }

    private InstreamResearch(int i, int i2, Context context) {
        super(i, "instreamresearch");
        this.state = 0;
        this.lastPosition = -1;
        this.duration = i2;
        this.context = context;
        ae.c("InstreamResearch created. Version: 5.11.12");
    }

    private String getReadableState(int i) {
        if (i == 0) {
            return "idle";
        }
        if (i == 1) {
            return Constants.ParametersKeys.VIDEO_STATUS_STARTED;
        }
        if (i != 2) {
            return i != 3 ? "unknown" : "completed";
        }
        return "paused";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResult(bs bsVar, String str) {
        if (bsVar != null) {
            br brVarBr = bsVar.br();
            this.banner = brVarBr;
            if (brVarBr != null) {
                this.researchProgressTracker = z.a(brVarBr.getStatHolder());
                this.researchViewabilityTracker = aa.b(this.banner.getStatHolder());
                InstreamResearchListener instreamResearchListener = this.listener;
                if (instreamResearchListener != null) {
                    instreamResearchListener.onLoad(this);
                    return;
                }
                return;
            }
        }
        InstreamResearchListener instreamResearchListener2 = this.listener;
        if (instreamResearchListener2 != null) {
            instreamResearchListener2.onNoData(this, str);
        }
    }

    public static InstreamResearch newResearch(int i, int i2, Context context) {
        return new InstreamResearch(i, i2, context);
    }

    private void trackEvent(String str) {
        br brVar = this.banner;
        if (brVar != null) {
            ArrayList<cy> arrayListK = brVar.getStatHolder().K(str);
            if (arrayListK.isEmpty()) {
                return;
            }
            im.a(arrayListK, this.context);
        }
    }

    public void load() {
        l.a(this.adConfig, this.duration).a(new l.b() { // from class: com.my.target.InstreamResearch.1
            @Override // com.my.target.b.InterfaceC0165b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResult(bs bsVar, String str) {
                InstreamResearch.this.handleResult(bsVar, str);
            }
        }).a(this.context);
    }

    public void registerPlayerView(View view) {
        aa aaVar = this.researchViewabilityTracker;
        if (aaVar != null) {
            aaVar.setView(view);
        }
    }

    public void setListener(InstreamResearchListener instreamResearchListener) {
        this.listener = instreamResearchListener;
    }

    public void trackFullscreen(boolean z) {
        trackEvent(z ? "fullscreenOn" : "fullscreenOff");
    }

    public void trackMute(boolean z) {
        trackEvent(z ? "volumeOff" : "volumeOn");
    }

    public void trackPause() {
        if (this.state == 1) {
            trackEvent("playbackPaused");
            this.state = 2;
        } else {
            ae.b("Unable to track pause, wrong state " + getReadableState(this.state));
        }
    }

    public void trackProgress(float f) {
        if (this.state < 1) {
            trackEvent("playbackStarted");
            this.state = 1;
        }
        if (this.state > 1) {
            ae.a("Unable to track progress while state is: " + getReadableState(this.state));
            return;
        }
        int iRound = Math.round(f);
        int i = this.lastPosition;
        if (iRound < i) {
            trackEvent("rewind");
        } else if (iRound == i) {
            return;
        }
        this.lastPosition = iRound;
        aa aaVar = this.researchViewabilityTracker;
        if (aaVar != null) {
            aaVar.c(iRound);
        }
        z zVar = this.researchProgressTracker;
        if (zVar != null) {
            zVar.a(iRound, this.duration, this.context);
        }
    }

    public void trackResume() {
        if (this.state == 2) {
            trackEvent("playbackResumed");
            this.state = 1;
        } else {
            ae.b("VideoAdTracker error: unable to track resume, wrong state " + getReadableState(this.state));
        }
    }

    public void unregisterPlayerView() {
        aa aaVar = this.researchViewabilityTracker;
        if (aaVar != null) {
            aaVar.setView(null);
        }
    }
}
