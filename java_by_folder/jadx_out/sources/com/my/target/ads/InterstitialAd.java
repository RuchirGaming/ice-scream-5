package com.my.target.ads;

import android.content.Context;
import com.my.target.ae;
import com.my.target.ap;
import com.my.target.av;
import com.my.target.ba;
import com.my.target.ca;
import com.my.target.cl;
import com.my.target.cq;
import com.yandex.mobile.ads.video.tracking.Tracker;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class InterstitialAd extends BaseInterstitialAd {
    protected InterstitialAdListener listener;

    class EngineListener implements ap.a {
        private EngineListener() {
        }

        @Override // com.my.target.ap.a
        public void onClick() {
            if (InterstitialAd.this.listener != null) {
                InterstitialAd.this.listener.onClick(InterstitialAd.this);
            }
        }

        @Override // com.my.target.ap.a
        public void onDismiss() {
            if (InterstitialAd.this.listener != null) {
                InterstitialAd.this.listener.onDismiss(InterstitialAd.this);
            }
        }

        @Override // com.my.target.ap.a
        public void onDisplay() {
            if (InterstitialAd.this.listener != null) {
                InterstitialAd.this.listener.onDisplay(InterstitialAd.this);
            }
        }

        @Override // com.my.target.ap.a
        public void onLoad() {
            if (InterstitialAd.this.listener != null) {
                InterstitialAd.this.listener.onLoad(InterstitialAd.this);
            }
        }

        @Override // com.my.target.ap.a
        public void onNoAd(String str) {
            if (InterstitialAd.this.listener != null) {
                InterstitialAd.this.listener.onNoAd(str, InterstitialAd.this);
            }
        }

        @Override // com.my.target.ap.a
        public void onVideoCompleted() {
            if (InterstitialAd.this.listener != null) {
                InterstitialAd.this.listener.onVideoCompleted(InterstitialAd.this);
            }
        }
    }

    public interface InterstitialAdListener {
        void onClick(InterstitialAd interstitialAd);

        void onDismiss(InterstitialAd interstitialAd);

        void onDisplay(InterstitialAd interstitialAd);

        void onLoad(InterstitialAd interstitialAd);

        void onNoAd(String str, InterstitialAd interstitialAd);

        void onVideoCompleted(InterstitialAd interstitialAd);
    }

    public InterstitialAd(int i, Context context) {
        super(i, Tracker.Events.CREATIVE_FULLSCREEN, context);
        ae.c("InterstitialAd created. Version: 5.11.12");
    }

    @Override // com.my.target.ads.BaseInterstitialAd
    public void destroy() {
        super.destroy();
        this.listener = null;
    }

    public InterstitialAdListener getListener() {
        return this.listener;
    }

    @Override // com.my.target.ads.BaseInterstitialAd
    void handleResult(cq cqVar, String str) {
        ca caVarBX;
        cl clVarBQ;
        if (this.listener == null) {
            return;
        }
        if (cqVar != null) {
            caVarBX = cqVar.bX();
            clVarBQ = cqVar.bQ();
        } else {
            caVarBX = null;
            clVarBQ = null;
        }
        if (caVarBX != null) {
            this.engine = av.a(caVarBX, cqVar, this.useExoPlayer, new EngineListener());
            if (this.engine != null) {
                this.listener.onLoad(this);
                return;
            } else {
                this.listener.onNoAd("no ad", this);
                return;
            }
        }
        if (clVarBQ != null) {
            ba baVarA = ba.a(clVarBQ, this.adConfig, new EngineListener());
            this.engine = baVarA;
            baVarA.s(this.context);
        } else {
            InterstitialAdListener interstitialAdListener = this.listener;
            if (str == null) {
                str = "no ad";
            }
            interstitialAdListener.onNoAd(str, this);
        }
    }

    public void setListener(InterstitialAdListener interstitialAdListener) {
        this.listener = interstitialAdListener;
    }
}
