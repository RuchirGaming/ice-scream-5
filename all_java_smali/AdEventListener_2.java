package com.vungle.warren;

import android.util.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.vungle.warren.error.VungleException;
import com.vungle.warren.model.Advertisement;
import com.vungle.warren.model.Placement;
import com.vungle.warren.persistence.DatabaseHelper;
import com.vungle.warren.persistence.Repository;
import com.vungle.warren.tasks.JobRunner;
import com.vungle.warren.tasks.SendReportsJob;
import com.vungle.warren.ui.contract.AdContract;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class AdEventListener implements AdContract.AdvertisementPresenter.EventListener {
    private static final String TAG = AdEventListener.class.getCanonicalName();
    private final AdLoader adLoader;
    private boolean adRewarded;
    private Advertisement advertisement;
    private final JobRunner jobRunner;
    private int percentViewed = -1;
    private Placement placement;
    private final String placementId;
    private final PlayAdCallback playAdCallback;
    private final Map<String, Boolean> playOperations;
    private final Repository repository;
    private boolean successfulView;
    private final VisionController visionController;

    AdEventListener(String str, Map<String, Boolean> map, PlayAdCallback playAdCallback, Repository repository, AdLoader adLoader, JobRunner jobRunner, VisionController visionController, Placement placement, Advertisement advertisement) {
        this.placementId = str;
        this.playOperations = map;
        this.playAdCallback = playAdCallback;
        this.repository = repository;
        this.adLoader = adLoader;
        this.jobRunner = jobRunner;
        this.visionController = visionController;
        this.placement = placement;
        this.advertisement = advertisement;
        map.put(str, true);
    }

    @Override // com.vungle.warren.ui.contract.AdContract.AdvertisementPresenter.EventListener
    public void onNext(String str, String str2, String str3) {
        if (this.advertisement == null) {
            Advertisement advertisement = this.repository.findValidAdvertisementForPlacement(this.placementId).get();
            this.advertisement = advertisement;
            if (advertisement == null) {
                Log.e(TAG, "No Advertisement for ID");
                onFinished();
                PlayAdCallback playAdCallback = this.playAdCallback;
                if (playAdCallback != null) {
                    playAdCallback.onError(this.placementId, new VungleException(10));
                    VungleLogger.error("AdEventListener#PlayAdCallback", str3 + ": AD_UNABLE_TO_PLAY");
                    return;
                }
                return;
            }
        }
        if (this.placement == null) {
            Placement placement = (Placement) this.repository.load(this.placementId, Placement.class).get();
            this.placement = placement;
            if (placement == null) {
                Log.e(TAG, "No Placement for ID");
                onFinished();
                PlayAdCallback playAdCallback2 = this.playAdCallback;
                if (playAdCallback2 != null) {
                    playAdCallback2.onError(this.placementId, new VungleException(13));
                    VungleLogger.error("AdEventListener#PlayAdCallback", "PLACEMENT_NOT_FOUND: " + str3);
                    return;
                }
                return;
            }
        }
        try {
            boolean z = false;
            if (str.equals("start")) {
                this.repository.saveAndApplyState(this.advertisement, str3, 2);
                if (this.playAdCallback != null) {
                    this.playAdCallback.onAdStart(str3);
                    VungleLogger.debug("AdEventListener#PlayAdCallback", "onAdStart: " + str3);
                }
                this.percentViewed = 0;
                Placement placement2 = (Placement) this.repository.load(this.placementId, Placement.class).get();
                this.placement = placement2;
                if (placement2 != null && placement2.isAutoCached()) {
                    this.adLoader.loadEndless(this.placement, 0L);
                }
                if (this.visionController.isEnabled()) {
                    this.visionController.reportData(this.advertisement.getCreativeId(), this.advertisement.getCampaignId(), this.advertisement.getAdvertiserAppId());
                    return;
                }
                return;
            }
            if (str.equals(TtmlNode.END)) {
                Log.d(com.vungle.warren.omsdk.BuildConfig.PARTNER_NAME, "Cleaning up metadata and assets for placement " + str3 + " and advertisement " + this.advertisement.getId());
                this.repository.saveAndApplyState(this.advertisement, str3, 3);
                this.repository.updateAndSaveReportState(str3, this.advertisement.getAppID(), 0, 1);
                this.jobRunner.execute(SendReportsJob.makeJobInfo(false));
                onFinished();
                if (this.playAdCallback != null) {
                    PlayAdCallback playAdCallback3 = this.playAdCallback;
                    boolean z2 = this.successfulView || this.percentViewed >= 80;
                    if (str2 != null && str2.equals("isCTAClicked")) {
                        z = true;
                    }
                    playAdCallback3.onAdEnd(str3, z2, z);
                    this.playAdCallback.onAdEnd(str3);
                    VungleLogger.debug("AdEventListener#PlayAdCallback", "onAdEnd: " + str3);
                    return;
                }
                return;
            }
            if (this.placement.isIncentivized() && str.equals("successfulView")) {
                this.successfulView = true;
                if (this.adRewarded) {
                    return;
                }
                this.adRewarded = true;
                if (this.playAdCallback != null) {
                    this.playAdCallback.onAdRewarded(str3);
                    VungleLogger.debug("AdEventListener#PlayAdCallback", "onAdRewarded: " + str3);
                    return;
                }
                return;
            }
            if (str.startsWith("percentViewed") && this.placement.isIncentivized()) {
                String[] strArrSplit = str.split(":");
                if (strArrSplit.length == 2) {
                    this.percentViewed = Integer.parseInt(strArrSplit[1]);
                }
                if (this.adRewarded || this.percentViewed < 80) {
                    return;
                }
                this.adRewarded = true;
                if (this.playAdCallback != null) {
                    this.playAdCallback.onAdRewarded(str3);
                    VungleLogger.debug("AdEventListener#PlayAdCallback", "onAdRewarded: " + str3);
                    return;
                }
                return;
            }
            if (TtmlNode.TEXT_EMPHASIS_MARK_OPEN.equals(str) && this.playAdCallback != null) {
                if ("adClick".equals(str2)) {
                    this.playAdCallback.onAdClick(str3);
                    VungleLogger.debug("AdEventListener#PlayAdCallback", "onAdClick: " + str3);
                    return;
                }
                if ("adLeftApplication".equals(str2)) {
                    this.playAdCallback.onAdLeftApplication(str3);
                    VungleLogger.debug("AdEventListener#PlayAdCallback", "onAdLeftApplication: " + str3);
                    return;
                }
                return;
            }
            if (!"adViewed".equals(str) || this.playAdCallback == null) {
                return;
            }
            this.playAdCallback.onAdViewed(str3);
        } catch (DatabaseHelper.DBException unused) {
            onError(new VungleException(26), str3);
        }
    }

    @Override // com.vungle.warren.ui.contract.AdContract.AdvertisementPresenter.EventListener
    public void onError(VungleException vungleException, String str) {
        if (this.advertisement == null) {
            this.advertisement = this.repository.findValidAdvertisementForPlacement(str).get();
        }
        if (this.advertisement != null && vungleException.getExceptionCode() == 27) {
            this.adLoader.dropCache(this.advertisement.getId());
            return;
        }
        if (this.advertisement != null && vungleException.getExceptionCode() != 15 && vungleException.getExceptionCode() != 25) {
            try {
                this.repository.saveAndApplyState(this.advertisement, str, 4);
            } catch (DatabaseHelper.DBException unused) {
                vungleException = new VungleException(26);
            }
        }
        onFinished();
        PlayAdCallback playAdCallback = this.playAdCallback;
        if (playAdCallback != null) {
            playAdCallback.onError(str, vungleException);
            VungleLogger.error("AdEventListener#PlayAdCallback", vungleException.getLocalizedMessage() + " :" + str);
        }
    }

    protected void onFinished() {
        this.playOperations.put(this.placementId, false);
    }
}
