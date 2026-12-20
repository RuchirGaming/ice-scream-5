package com.my.target.nativeads.banners;

import android.text.TextUtils;
import com.my.target.cg;
import com.my.target.common.NavigationType;
import com.my.target.common.models.ImageData;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class NativeBanner {
    private String advertisingLabel;
    private String ageRestrictions;
    private String ctaText;
    private String disclaimer;
    private String domain;
    private ImageData icon;
    private String navigationType;
    private float rating;
    private String title;
    private int votes;

    public static final class Builder {
        protected final NativeBanner banner = new NativeBanner();

        private Builder() {
        }

        public static Builder createBuilder() {
            return new Builder();
        }

        public NativeBanner build() {
            return this.banner;
        }

        public Builder setAdvertisingLabel(String str) {
            this.banner.advertisingLabel = str;
            return this;
        }

        public Builder setAgeRestrictions(String str) {
            this.banner.ageRestrictions = str;
            return this;
        }

        public Builder setCtaText(String str) {
            this.banner.ctaText = str;
            return this;
        }

        public Builder setDisclaimer(String str) {
            this.banner.disclaimer = str;
            return this;
        }

        public Builder setDomain(String str) {
            this.banner.domain = str;
            return this;
        }

        public Builder setIcon(ImageData imageData) {
            this.banner.icon = imageData;
            return this;
        }

        public Builder setNavigationType(String str) {
            if (NavigationType.WEB.equals(str) || "store".equals(str)) {
                this.banner.navigationType = str;
            }
            return this;
        }

        public Builder setRating(float f) {
            this.banner.rating = f;
            return this;
        }

        public Builder setTitle(String str) {
            this.banner.title = str;
            return this;
        }

        public Builder setVotes(int i) {
            this.banner.votes = i;
            return this;
        }
    }

    NativeBanner() {
        this.navigationType = NavigationType.WEB;
    }

    NativeBanner(cg cgVar) {
        this.navigationType = NavigationType.WEB;
        this.navigationType = cgVar.getNavigationType();
        this.rating = cgVar.getRating();
        this.votes = cgVar.getVotes();
        String title = cgVar.getTitle();
        this.title = TextUtils.isEmpty(title) ? null : title;
        String ctaText = cgVar.getCtaText();
        this.ctaText = TextUtils.isEmpty(ctaText) ? null : ctaText;
        String disclaimer = cgVar.getDisclaimer();
        this.disclaimer = TextUtils.isEmpty(disclaimer) ? null : disclaimer;
        String ageRestrictions = cgVar.getAgeRestrictions();
        this.ageRestrictions = TextUtils.isEmpty(ageRestrictions) ? null : ageRestrictions;
        String domain = cgVar.getDomain();
        this.domain = TextUtils.isEmpty(domain) ? null : domain;
        String advertisingLabel = cgVar.getAdvertisingLabel();
        this.advertisingLabel = TextUtils.isEmpty(advertisingLabel) ? null : advertisingLabel;
        this.icon = cgVar.getIcon();
    }

    NativeBanner(String str, String str2, String str3, String str4, ImageData imageData, float f, String str5, String str6, int i, String str7) {
        this.navigationType = NavigationType.WEB;
        this.title = str;
        this.ctaText = str2;
        this.domain = str3;
        this.advertisingLabel = str4;
        this.icon = imageData;
        this.rating = f;
        this.ageRestrictions = str5;
        this.disclaimer = str6;
        this.votes = i;
        this.navigationType = str7;
    }

    public static NativeBanner newBanner(cg cgVar) {
        return new NativeBanner(cgVar);
    }

    public String getAdvertisingLabel() {
        return this.advertisingLabel;
    }

    public String getAgeRestrictions() {
        return this.ageRestrictions;
    }

    public String getCtaText() {
        return this.ctaText;
    }

    public String getDisclaimer() {
        return this.disclaimer;
    }

    public String getDomain() {
        return this.domain;
    }

    public ImageData getIcon() {
        return this.icon;
    }

    public String getNavigationType() {
        return this.navigationType;
    }

    public float getRating() {
        return this.rating;
    }

    public String getTitle() {
        return this.title;
    }

    public int getVotes() {
        return this.votes;
    }
}
