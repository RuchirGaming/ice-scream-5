package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.controllers.PublisherCallbacks;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: InterstitialPreloadCallbacks.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class e extends PublisherCallbacks {
    protected WeakReference<InMobiInterstitial> a;

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public byte getType() {
        return (byte) 1;
    }

    public e(InMobiInterstitial inMobiInterstitial) {
        this.a = new WeakReference<>(inMobiInterstitial);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdFetchSuccessful(AdMetaInfo adMetaInfo) {
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial != null && inMobiInterstitial.a != null) {
            inMobiInterstitial.a.onAdReceived(inMobiInterstitial);
        }
        if (inMobiInterstitial == null || inMobiInterstitial.a == null) {
            return;
        }
        inMobiInterstitial.a.onAdFetchSuccessful(inMobiInterstitial, adMetaInfo);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdFetchFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial == null || inMobiInterstitial.a == null) {
            return;
        }
        inMobiInterstitial.a.onAdFetchFailed(inMobiInterstitial, inMobiAdRequestStatus);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdLoadSucceeded(AdMetaInfo adMetaInfo) {
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial != null && inMobiInterstitial.a != null) {
            inMobiInterstitial.a.onAdLoadSucceeded(inMobiInterstitial);
        }
        if (inMobiInterstitial == null || inMobiInterstitial.a == null) {
            return;
        }
        inMobiInterstitial.a.onAdLoadSucceeded(inMobiInterstitial, adMetaInfo);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdLoadFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial == null || inMobiInterstitial.a == null) {
            return;
        }
        inMobiInterstitial.a.onAdLoadFailed(inMobiInterstitial, inMobiAdRequestStatus);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdWillDisplay() {
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial == null || inMobiInterstitial.a == null) {
            return;
        }
        inMobiInterstitial.a.onAdWillDisplay(inMobiInterstitial);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdDisplayFailed() {
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial == null || inMobiInterstitial.a == null) {
            return;
        }
        inMobiInterstitial.a.onAdDisplayFailed(inMobiInterstitial);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdDisplayed(AdMetaInfo adMetaInfo) {
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial != null && inMobiInterstitial.a != null) {
            inMobiInterstitial.a.onAdDisplayed(inMobiInterstitial);
        }
        if (inMobiInterstitial == null || inMobiInterstitial.a == null) {
            return;
        }
        inMobiInterstitial.a.onAdDisplayed(inMobiInterstitial, adMetaInfo);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdDismissed() {
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial == null || inMobiInterstitial.a == null) {
            return;
        }
        inMobiInterstitial.a.onAdDismissed(inMobiInterstitial);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdClicked(Map<Object, Object> map) {
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial == null || inMobiInterstitial.a == null) {
            return;
        }
        inMobiInterstitial.a.onAdClicked(inMobiInterstitial, map);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onRewardsUnlocked(Map<Object, Object> map) {
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial == null || inMobiInterstitial.a == null) {
            return;
        }
        inMobiInterstitial.a.onRewardsUnlocked(inMobiInterstitial, map);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onUserLeftApplication() {
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial == null || inMobiInterstitial.a == null) {
            return;
        }
        inMobiInterstitial.a.onUserLeftApplication(inMobiInterstitial);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onRequestPayloadCreated(byte[] bArr) {
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial == null || inMobiInterstitial.a == null) {
            return;
        }
        inMobiInterstitial.a.onRequestPayloadCreated(bArr);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onRequestPayloadCreationFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial == null || inMobiInterstitial.a == null) {
            return;
        }
        inMobiInterstitial.a.onRequestPayloadCreationFailed(inMobiAdRequestStatus);
    }
}
