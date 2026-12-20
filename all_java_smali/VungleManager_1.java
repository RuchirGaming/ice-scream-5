package com.vungle.mediation;

import android.os.Bundle;
import android.util.Log;
import com.google.ads.mediation.vungle.VungleBannerAd;
import com.vungle.warren.Vungle;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class VungleManager {
    private static final String PLAYING_PLACEMENT = "placementID";
    private static final String TAG = VungleManager.class.getSimpleName();
    private static VungleManager sInstance;
    private ConcurrentHashMap<String, VungleBannerAd> mVungleBanners = new ConcurrentHashMap<>();

    public static synchronized VungleManager getInstance() {
        if (sInstance == null) {
            sInstance = new VungleManager();
        }
        return sInstance;
    }

    private VungleManager() {
    }

    public String findPlacement(Bundle bundle, Bundle bundle2) {
        String string = (bundle == null || !bundle.containsKey("playPlacement")) ? null : bundle.getString("playPlacement");
        if (bundle2 != null && bundle2.containsKey(PLAYING_PLACEMENT)) {
            if (string != null) {
                Log.i(TAG, "'placementID' had a value in both serverParameters and networkExtras. Used one from serverParameters");
            }
            string = bundle2.getString(PLAYING_PLACEMENT);
        }
        if (string == null) {
            Log.e(TAG, "placementID not provided from serverParameters.");
        }
        return string;
    }

    boolean isAdPlayable(String str) {
        return (str == null || str.isEmpty() || !Vungle.canPlayAd(str)) ? false : true;
    }

    boolean isValidPlacement(String str) {
        return Vungle.isInitialized() && Vungle.getValidPlacements().contains(str);
    }

    private void cleanLeakedBannerAdapters() {
        for (String str : new HashSet(this.mVungleBanners.keySet())) {
            VungleBannerAd vungleBannerAd = this.mVungleBanners.get(str);
            if (vungleBannerAd != null && vungleBannerAd.getAdapter() == null) {
                removeActiveBannerAd(str, vungleBannerAd);
            }
        }
    }

    synchronized boolean canRequestBannerAd(String str, String str2) {
        cleanLeakedBannerAdapters();
        VungleBannerAd vungleBannerAd = this.mVungleBanners.get(str);
        if (vungleBannerAd == null) {
            return true;
        }
        if (vungleBannerAd.getAdapter() == null) {
            this.mVungleBanners.remove(str);
            return true;
        }
        String uniqueRequestId = vungleBannerAd.getAdapter().getUniqueRequestId();
        Log.d(TAG, "activeUniqueId: " + uniqueRequestId + " ###  RequestId: " + str2);
        if (uniqueRequestId == null) {
            Log.w(TAG, "Ad already loaded for placement ID: " + str + ", and cannot determine if this is a refresh. Set Vungle extras when making an ad request to support refresh on Vungle banner ads.");
            return false;
        }
        if (uniqueRequestId.equals(str2)) {
            return true;
        }
        Log.w(TAG, "Ad already loaded for placement ID: " + str);
        return false;
    }

    public void removeActiveBannerAd(String str, VungleBannerAd vungleBannerAd) {
        Log.d(TAG, "try to removeActiveBannerAd: " + str);
        if (!this.mVungleBanners.remove(str, vungleBannerAd) || vungleBannerAd == null) {
            return;
        }
        Log.d(TAG, "removeActiveBannerAd: " + vungleBannerAd + "; size=" + this.mVungleBanners.size());
        vungleBannerAd.detach();
        vungleBannerAd.destroyAd();
    }

    void registerBannerAd(String str, VungleBannerAd vungleBannerAd) {
        removeActiveBannerAd(str, this.mVungleBanners.get(str));
        if (this.mVungleBanners.containsKey(str)) {
            return;
        }
        this.mVungleBanners.put(str, vungleBannerAd);
        Log.d(TAG, "registerBannerAd: " + vungleBannerAd + "; size=" + this.mVungleBanners.size());
    }

    public VungleBannerAd getVungleBannerAd(String str) {
        return this.mVungleBanners.get(str);
    }
}
