package com.yandex.mobile.ads.nativeads.template.appearance;

import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.view.ViewCompat;
import com.yandex.mobile.ads.impl.fo;
import com.yandex.mobile.ads.nativeads.template.HorizontalOffset;
import com.yandex.mobile.ads.nativeads.template.SizeConstraint;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class NativeTemplateAppearance implements Parcelable {
    private final BannerAppearance e;
    private final TextAppearance f;
    private final TextAppearance g;
    private final TextAppearance h;
    private final TextAppearance i;
    private final TextAppearance j;
    private final TextAppearance k;
    private final TextAppearance l;
    private final ImageAppearance m;
    private final ImageAppearance n;
    private final ButtonAppearance o;
    private final RatingAppearance p;
    static final int a = Color.parseColor("#7f7f7f");
    static final int b = Color.parseColor("#ffd200");
    static final int c = Color.parseColor("#ffd200");
    static final int d = Color.parseColor("#f4c900");
    public static final Parcelable.Creator<NativeTemplateAppearance> CREATOR = new Parcelable.Creator<NativeTemplateAppearance>() { // from class: com.yandex.mobile.ads.nativeads.template.appearance.NativeTemplateAppearance.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ NativeTemplateAppearance[] newArray(int i) {
            return new NativeTemplateAppearance[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ NativeTemplateAppearance createFromParcel(Parcel parcel) {
            return new NativeTemplateAppearance(parcel);
        }
    };

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* synthetic */ NativeTemplateAppearance(Builder builder, byte b2) {
        this(builder);
    }

    private NativeTemplateAppearance(Builder builder) {
        this.e = builder.a;
        this.f = builder.b;
        this.g = builder.c;
        this.h = builder.d;
        this.i = builder.e;
        this.j = builder.f;
        this.k = builder.g;
        this.l = builder.h;
        this.n = builder.i;
        this.m = builder.j;
        this.o = builder.k;
        this.p = builder.l;
    }

    public static final class Builder {
        private BannerAppearance a = new BannerAppearance.Builder().setBackgroundColor(-1).setBorderColor(fo.a(ViewCompat.MEASURED_STATE_MASK, 90.0f)).setBorderWidth(1.0f).setContentPadding(new HorizontalOffset(10.0f, 10.0f)).setImageMargins(new HorizontalOffset(0.0f, 10.0f)).build();
        private ButtonAppearance k = new ButtonAppearance.Builder().setBorderColor(NativeTemplateAppearance.b).setBorderWidth(1.0f).setNormalColor(-1).setPressedColor(NativeTemplateAppearance.c).setTextAppearance(new TextAppearance.Builder().setTextColor(ViewCompat.MEASURED_STATE_MASK).setTextSize(13.0f).setFontFamilyName(null).setFontStyle(0).build()).build();
        private ImageAppearance i = new ImageAppearance.Builder().setWidthConstraint(new SizeConstraint(SizeConstraint.SizeConstraintType.PREFERRED_RATIO, 0.3f)).build();
        private ImageAppearance j = new ImageAppearance.Builder().setWidthConstraint(new SizeConstraint(SizeConstraint.SizeConstraintType.FIXED, 16.0f)).build();
        private RatingAppearance l = new RatingAppearance.Builder().setBackgroundStarColor(-3355444).setProgressStarColor(NativeTemplateAppearance.d).build();
        private TextAppearance b = new TextAppearance.Builder().setTextColor(NativeTemplateAppearance.a).setTextSize(15.0f).setFontFamilyName(null).setFontStyle(0).build();
        private TextAppearance c = new TextAppearance.Builder().setTextColor(ViewCompat.MEASURED_STATE_MASK).setTextSize(13.0f).setFontFamilyName(null).setFontStyle(0).build();
        private TextAppearance d = new TextAppearance.Builder().setTextColor(NativeTemplateAppearance.a).setTextSize(13.0f).setFontFamilyName(null).setFontStyle(0).build();
        private TextAppearance e = new TextAppearance.Builder().setTextColor(NativeTemplateAppearance.a).setTextSize(13.0f).setFontFamilyName(null).setFontStyle(0).build();
        private TextAppearance f = new TextAppearance.Builder().setTextColor(NativeTemplateAppearance.a).setTextSize(11.0f).setFontFamilyName(null).setFontStyle(0).build();
        private TextAppearance g = new TextAppearance.Builder().setTextColor(ViewCompat.MEASURED_STATE_MASK).setTextSize(15.0f).setFontFamilyName(null).setFontStyle(1).build();
        private TextAppearance h = new TextAppearance.Builder().setTextColor(NativeTemplateAppearance.a).setTextSize(13.0f).setFontFamilyName(null).setFontStyle(0).build();

        public final NativeTemplateAppearance build() {
            return new NativeTemplateAppearance(this, (byte) 0);
        }

        public final Builder withAgeAppearance(TextAppearance textAppearance) {
            this.b = a.a(this.b, textAppearance);
            return this;
        }

        public final Builder withBannerAppearance(BannerAppearance bannerAppearance) {
            BannerAppearance bannerAppearanceBuild = this.a;
            if (bannerAppearance != null && !bannerAppearanceBuild.equals(bannerAppearance)) {
                int backgroundColor = bannerAppearance.getBackgroundColor();
                int borderColor = bannerAppearance.getBorderColor();
                float borderWidth = bannerAppearance.getBorderWidth();
                HorizontalOffset imageMargins = bannerAppearance.getImageMargins();
                BannerAppearance.Builder builder = new BannerAppearance.Builder();
                if (backgroundColor == 0) {
                    backgroundColor = bannerAppearanceBuild.getBackgroundColor();
                }
                BannerAppearance.Builder backgroundColor2 = builder.setBackgroundColor(backgroundColor);
                if (borderColor == 0) {
                    borderColor = bannerAppearanceBuild.getBorderColor();
                }
                BannerAppearance.Builder borderColor2 = backgroundColor2.setBorderColor(borderColor);
                if (borderWidth < 0.0f) {
                    borderWidth = bannerAppearanceBuild.getBorderWidth();
                }
                BannerAppearance.Builder borderWidth2 = borderColor2.setBorderWidth(borderWidth);
                HorizontalOffset contentPadding = bannerAppearanceBuild.getContentPadding();
                HorizontalOffset contentPadding2 = bannerAppearance.getContentPadding();
                if (contentPadding2 != null && !contentPadding.equals(contentPadding2)) {
                    contentPadding = new HorizontalOffset(contentPadding2.getLeft() >= 0.0f ? contentPadding2.getLeft() : 0.0f, contentPadding2.getRight() >= 0.0f ? contentPadding2.getRight() : 0.0f);
                }
                BannerAppearance.Builder contentPadding3 = borderWidth2.setContentPadding(contentPadding);
                if (imageMargins == null) {
                    imageMargins = bannerAppearanceBuild.getImageMargins();
                }
                bannerAppearanceBuild = contentPadding3.setImageMargins(imageMargins).build();
            }
            this.a = bannerAppearanceBuild;
            return this;
        }

        public final Builder withBodyAppearance(TextAppearance textAppearance) {
            this.c = a.a(this.c, textAppearance);
            return this;
        }

        public final Builder withCallToActionAppearance(ButtonAppearance buttonAppearance) {
            ButtonAppearance buttonAppearanceBuild = this.k;
            if (buttonAppearance != null && !buttonAppearanceBuild.equals(buttonAppearance)) {
                TextAppearance textAppearanceA = a.a(buttonAppearanceBuild.getTextAppearance(), buttonAppearance.getTextAppearance());
                int borderColor = buttonAppearance.getBorderColor();
                float borderWidth = buttonAppearance.getBorderWidth();
                int normalColor = buttonAppearance.getNormalColor();
                int pressedColor = buttonAppearance.getPressedColor();
                ButtonAppearance.Builder textAppearance = new ButtonAppearance.Builder().setTextAppearance(textAppearanceA);
                if (borderColor == 0) {
                    borderColor = buttonAppearanceBuild.getBorderColor();
                }
                ButtonAppearance.Builder borderColor2 = textAppearance.setBorderColor(borderColor);
                if (borderWidth < 0.0f) {
                    borderWidth = buttonAppearanceBuild.getBorderWidth();
                }
                ButtonAppearance.Builder borderWidth2 = borderColor2.setBorderWidth(borderWidth);
                if (normalColor == 0) {
                    normalColor = buttonAppearanceBuild.getNormalColor();
                }
                ButtonAppearance.Builder normalColor2 = borderWidth2.setNormalColor(normalColor);
                if (pressedColor == 0) {
                    pressedColor = buttonAppearanceBuild.getPressedColor();
                }
                buttonAppearanceBuild = normalColor2.setPressedColor(pressedColor).build();
            }
            this.k = buttonAppearanceBuild;
            return this;
        }

        public final Builder withDomainAppearance(TextAppearance textAppearance) {
            this.d = a.a(this.d, textAppearance);
            return this;
        }

        public final Builder withFaviconAppearance(ImageAppearance imageAppearance) {
            this.j = a.a(this.j, imageAppearance);
            return this;
        }

        public final Builder withImageAppearance(ImageAppearance imageAppearance) {
            this.i = a.a(this.i, imageAppearance);
            return this;
        }

        public final Builder withRatingAppearance(RatingAppearance ratingAppearance) {
            RatingAppearance ratingAppearanceBuild = this.l;
            if (ratingAppearance != null && !ratingAppearanceBuild.equals(ratingAppearance)) {
                int backgroundStarColor = ratingAppearance.getBackgroundStarColor();
                int progressStarColor = ratingAppearance.getProgressStarColor();
                RatingAppearance.Builder builder = new RatingAppearance.Builder();
                if (backgroundStarColor == 0) {
                    backgroundStarColor = ratingAppearanceBuild.getBackgroundStarColor();
                }
                RatingAppearance.Builder backgroundStarColor2 = builder.setBackgroundStarColor(backgroundStarColor);
                if (progressStarColor == 0) {
                    progressStarColor = ratingAppearanceBuild.getProgressStarColor();
                }
                ratingAppearanceBuild = backgroundStarColor2.setProgressStarColor(progressStarColor).build();
            }
            this.l = ratingAppearanceBuild;
            return this;
        }

        public final Builder withReviewCountAppearance(TextAppearance textAppearance) {
            this.e = a.a(this.e, textAppearance);
            return this;
        }

        public final Builder withSponsoredAppearance(TextAppearance textAppearance) {
            this.f = a.a(this.f, textAppearance);
            return this;
        }

        public final Builder withTitleAppearance(TextAppearance textAppearance) {
            this.g = a.a(this.g, textAppearance);
            return this;
        }

        public final Builder withWarningAppearance(TextAppearance textAppearance) {
            this.h = a.a(this.h, textAppearance);
            return this;
        }
    }

    public final TextAppearance getAgeAppearance() {
        return this.f;
    }

    public final BannerAppearance getBannerAppearance() {
        return this.e;
    }

    public final TextAppearance getBodyAppearance() {
        return this.g;
    }

    public final ButtonAppearance getCallToActionAppearance() {
        return this.o;
    }

    public final TextAppearance getDomainAppearance() {
        return this.h;
    }

    public final ImageAppearance getFaviconAppearance() {
        return this.m;
    }

    public final ImageAppearance getImageAppearance() {
        return this.n;
    }

    public final RatingAppearance getRatingAppearance() {
        return this.p;
    }

    public final TextAppearance getReviewCountAppearance() {
        return this.i;
    }

    public final TextAppearance getSponsoredAppearance() {
        return this.j;
    }

    public final TextAppearance getTitleAppearance() {
        return this.k;
    }

    public final TextAppearance getWarningAppearance() {
        return this.l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            NativeTemplateAppearance nativeTemplateAppearance = (NativeTemplateAppearance) obj;
            BannerAppearance bannerAppearance = this.e;
            if (bannerAppearance == null ? nativeTemplateAppearance.e != null : !bannerAppearance.equals(nativeTemplateAppearance.e)) {
                return false;
            }
            TextAppearance textAppearance = this.f;
            if (textAppearance == null ? nativeTemplateAppearance.f != null : !textAppearance.equals(nativeTemplateAppearance.f)) {
                return false;
            }
            TextAppearance textAppearance2 = this.g;
            if (textAppearance2 == null ? nativeTemplateAppearance.g != null : !textAppearance2.equals(nativeTemplateAppearance.g)) {
                return false;
            }
            TextAppearance textAppearance3 = this.h;
            if (textAppearance3 == null ? nativeTemplateAppearance.h != null : !textAppearance3.equals(nativeTemplateAppearance.h)) {
                return false;
            }
            TextAppearance textAppearance4 = this.i;
            if (textAppearance4 == null ? nativeTemplateAppearance.i != null : !textAppearance4.equals(nativeTemplateAppearance.i)) {
                return false;
            }
            TextAppearance textAppearance5 = this.j;
            if (textAppearance5 == null ? nativeTemplateAppearance.j != null : !textAppearance5.equals(nativeTemplateAppearance.j)) {
                return false;
            }
            TextAppearance textAppearance6 = this.k;
            if (textAppearance6 == null ? nativeTemplateAppearance.k != null : !textAppearance6.equals(nativeTemplateAppearance.k)) {
                return false;
            }
            TextAppearance textAppearance7 = this.l;
            if (textAppearance7 == null ? nativeTemplateAppearance.l != null : !textAppearance7.equals(nativeTemplateAppearance.l)) {
                return false;
            }
            ImageAppearance imageAppearance = this.n;
            if (imageAppearance == null ? nativeTemplateAppearance.n != null : !imageAppearance.equals(nativeTemplateAppearance.n)) {
                return false;
            }
            ImageAppearance imageAppearance2 = this.m;
            if (imageAppearance2 == null ? nativeTemplateAppearance.m != null : !imageAppearance2.equals(nativeTemplateAppearance.m)) {
                return false;
            }
            ButtonAppearance buttonAppearance = this.o;
            if (buttonAppearance == null ? nativeTemplateAppearance.o != null : !buttonAppearance.equals(nativeTemplateAppearance.o)) {
                return false;
            }
            RatingAppearance ratingAppearance = this.p;
            if (ratingAppearance == null ? nativeTemplateAppearance.p == null : ratingAppearance.equals(nativeTemplateAppearance.p)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        BannerAppearance bannerAppearance = this.e;
        int iHashCode = (bannerAppearance != null ? bannerAppearance.hashCode() : 0) * 31;
        TextAppearance textAppearance = this.f;
        int iHashCode2 = (iHashCode + (textAppearance != null ? textAppearance.hashCode() : 0)) * 31;
        TextAppearance textAppearance2 = this.g;
        int iHashCode3 = (iHashCode2 + (textAppearance2 != null ? textAppearance2.hashCode() : 0)) * 31;
        TextAppearance textAppearance3 = this.h;
        int iHashCode4 = (iHashCode3 + (textAppearance3 != null ? textAppearance3.hashCode() : 0)) * 31;
        TextAppearance textAppearance4 = this.i;
        int iHashCode5 = (iHashCode4 + (textAppearance4 != null ? textAppearance4.hashCode() : 0)) * 31;
        TextAppearance textAppearance5 = this.j;
        int iHashCode6 = (iHashCode5 + (textAppearance5 != null ? textAppearance5.hashCode() : 0)) * 31;
        TextAppearance textAppearance6 = this.k;
        int iHashCode7 = (iHashCode6 + (textAppearance6 != null ? textAppearance6.hashCode() : 0)) * 31;
        TextAppearance textAppearance7 = this.l;
        int iHashCode8 = (iHashCode7 + (textAppearance7 != null ? textAppearance7.hashCode() : 0)) * 31;
        ImageAppearance imageAppearance = this.n;
        int iHashCode9 = (iHashCode8 + (imageAppearance != null ? imageAppearance.hashCode() : 0)) * 31;
        ImageAppearance imageAppearance2 = this.m;
        int iHashCode10 = (iHashCode9 + (imageAppearance2 != null ? imageAppearance2.hashCode() : 0)) * 31;
        ButtonAppearance buttonAppearance = this.o;
        int iHashCode11 = (iHashCode10 + (buttonAppearance != null ? buttonAppearance.hashCode() : 0)) * 31;
        RatingAppearance ratingAppearance = this.p;
        return iHashCode11 + (ratingAppearance != null ? ratingAppearance.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.e, i);
        parcel.writeParcelable(this.f, i);
        parcel.writeParcelable(this.g, i);
        parcel.writeParcelable(this.h, i);
        parcel.writeParcelable(this.i, i);
        parcel.writeParcelable(this.j, i);
        parcel.writeParcelable(this.k, i);
        parcel.writeParcelable(this.l, i);
        parcel.writeParcelable(this.m, i);
        parcel.writeParcelable(this.n, i);
        parcel.writeParcelable(this.o, i);
        parcel.writeParcelable(this.p, i);
    }

    protected NativeTemplateAppearance(Parcel parcel) {
        this.e = (BannerAppearance) parcel.readParcelable(BannerAppearance.class.getClassLoader());
        this.f = (TextAppearance) parcel.readParcelable(TextAppearance.class.getClassLoader());
        this.g = (TextAppearance) parcel.readParcelable(TextAppearance.class.getClassLoader());
        this.h = (TextAppearance) parcel.readParcelable(TextAppearance.class.getClassLoader());
        this.i = (TextAppearance) parcel.readParcelable(TextAppearance.class.getClassLoader());
        this.j = (TextAppearance) parcel.readParcelable(TextAppearance.class.getClassLoader());
        this.k = (TextAppearance) parcel.readParcelable(TextAppearance.class.getClassLoader());
        this.l = (TextAppearance) parcel.readParcelable(TextAppearance.class.getClassLoader());
        this.m = (ImageAppearance) parcel.readParcelable(ImageAppearance.class.getClassLoader());
        this.n = (ImageAppearance) parcel.readParcelable(ImageAppearance.class.getClassLoader());
        this.o = (ButtonAppearance) parcel.readParcelable(ButtonAppearance.class.getClassLoader());
        this.p = (RatingAppearance) parcel.readParcelable(RatingAppearance.class.getClassLoader());
    }
}
