package com.my.target;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class cb extends by {
    private boolean imageOnly;

    private cb() {
        this.clickArea = bq.dJ;
    }

    public static cb newCard(ca caVar) {
        cb cbVar = new cb();
        cbVar.id = caVar.id;
        cbVar.ctaText = caVar.ctaText;
        cbVar.navigationType = caVar.navigationType;
        cbVar.urlscheme = caVar.urlscheme;
        cbVar.bundleId = caVar.bundleId;
        cbVar.directLink = caVar.directLink;
        cbVar.openInBrowser = caVar.openInBrowser;
        cbVar.deeplink = caVar.deeplink;
        cbVar.clickArea = caVar.clickArea;
        cbVar.rating = caVar.rating;
        cbVar.votes = caVar.votes;
        cbVar.domain = caVar.domain;
        cbVar.category = caVar.category;
        cbVar.subCategory = caVar.subCategory;
        return cbVar;
    }

    public boolean isImageOnly() {
        return this.imageOnly;
    }

    public void setImageOnly(boolean z) {
        this.imageOnly = z;
    }
}
