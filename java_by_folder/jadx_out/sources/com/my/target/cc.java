package com.my.target;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class cc extends ca {
    private String source;
    private float timeToReward;

    private cc() {
    }

    public static cc fromCompanion(bz bzVar) {
        cc ccVarNewBanner = newBanner();
        ccVarNewBanner.setId(bzVar.getId());
        ccVarNewBanner.setSource(bzVar.getHtmlResource());
        ccVarNewBanner.getStatHolder().a(bzVar.getStatHolder(), 0.0f);
        ccVarNewBanner.trackingLink = bzVar.trackingLink;
        return ccVarNewBanner;
    }

    public static cc newBanner() {
        return new cc();
    }

    public String getSource() {
        return this.source;
    }

    public float getTimeToReward() {
        return this.timeToReward;
    }

    public void setSource(String str) {
        this.source = str;
    }

    public void setTimeToReward(float f) {
        this.timeToReward = f;
    }
}
