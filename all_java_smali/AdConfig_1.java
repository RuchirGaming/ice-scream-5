package com.vungle.warren;

import com.google.gson.annotations.SerializedName;
import com.ironsource.mediationsdk.AuctionDataUtils;
import com.my.target.ads.Reward;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class AdConfig {
    public static final int AUTO_ROTATE = 2;
    public static final int IMMEDIATE_BACK = 2;
    public static final int IMMERSIVE = 4;
    public static final int LANDSCAPE = 1;
    public static final int MATCH_VIDEO = 3;
    public static final int MUTED = 1;
    public static final int PORTRAIT = 0;
    public static final int TRANSITION_ANIMATE = 8;

    @SerializedName("ordinal")
    private int ordinal;

    @SerializedName(AuctionDataUtils.AUCTION_RESPONSE_KEY_SETTINGS)
    private int settings;

    @SerializedName("adSize")
    private AdSize adSize = AdSize.VUNGLE_DEFAULT;

    @SerializedName("adOrientation")
    private int adOrientation = 2;

    /* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
    public @interface Orientation {
    }

    /* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
    public @interface Settings {
    }

    public enum AdSize {
        VUNGLE_MREC("mrec", 300, 250),
        VUNGLE_DEFAULT(Reward.DEFAULT, -1, -1),
        BANNER("banner", 320, 50),
        BANNER_SHORT("banner_short", 300, 50),
        BANNER_LEADERBOARD("banner_leaderboard", 728, 90);

        private final int height;
        private final String name;
        private final int width;

        AdSize(String str, int i, int i2) {
            this.width = i;
            this.height = i2;
            this.name = str;
        }

        public String getName() {
            return this.name;
        }

        public int getWidth() {
            return this.width;
        }

        public int getHeight() {
            return this.height;
        }

        public static AdSize fromName(String str) {
            for (AdSize adSize : values()) {
                if (adSize.name.equals(str)) {
                    return adSize;
                }
            }
            return VUNGLE_DEFAULT;
        }

        public static boolean isDefaultAdSize(AdSize adSize) {
            return adSize == VUNGLE_DEFAULT || adSize == VUNGLE_MREC;
        }

        public static boolean isBannerAdSize(AdSize adSize) {
            return adSize == BANNER || adSize == BANNER_LEADERBOARD || adSize == BANNER_SHORT;
        }
    }

    public int getSettings() {
        return this.settings;
    }

    public void setMuted(boolean z) {
        if (z) {
            this.settings |= 1;
        } else {
            this.settings &= -2;
        }
    }

    public void setBackButtonImmediatelyEnabled(boolean z) {
        if (z) {
            this.settings |= 2;
        } else {
            this.settings &= -3;
        }
    }

    public void setImmersiveMode(boolean z) {
        if (z) {
            this.settings |= 4;
        } else {
            this.settings &= -5;
        }
    }

    public void setTransitionAnimationEnabled(boolean z) {
        if (z) {
            this.settings |= 8;
        } else {
            this.settings &= -9;
        }
    }

    public int getOrdinal() {
        return this.ordinal;
    }

    public void setOrdinal(int i) {
        this.ordinal = i;
    }

    public AdSize getAdSize() {
        AdSize adSize = this.adSize;
        return adSize == null ? AdSize.VUNGLE_DEFAULT : adSize;
    }

    public void setAdSize(AdSize adSize) {
        this.adSize = adSize;
    }

    public int getAdOrientation() {
        return this.adOrientation;
    }

    public void setAdOrientation(int i) {
        this.adOrientation = i;
    }
}
