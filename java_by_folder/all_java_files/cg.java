package com.my.target;

import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class cg extends by {
    private ci content;
    private ImageData ctcIcon;
    private cf<VideoData> videoBanner;
    private final List<ch> nativeAdCards = new ArrayList();
    private String ctcText = "Try to play";

    private cg() {
    }

    public static cg newBanner() {
        return new cg();
    }

    public void addNativeAdCard(ch chVar) {
        this.nativeAdCards.add(chVar);
    }

    public ci getContent() {
        return this.content;
    }

    public ImageData getCtcIcon() {
        return this.ctcIcon;
    }

    public String getCtcText() {
        return this.ctcText;
    }

    public List<ch> getNativeAdCards() {
        return new ArrayList(this.nativeAdCards);
    }

    public cf<VideoData> getVideoBanner() {
        return this.videoBanner;
    }

    public void setContent(ci ciVar) {
        this.content = ciVar;
    }

    public void setCtcIcon(ImageData imageData) {
        this.ctcIcon = imageData;
    }

    public void setCtcText(String str) {
        this.ctcText = str;
    }

    public void setVideoBanner(cf<VideoData> cfVar) {
        this.videoBanner = cfVar;
    }
}
