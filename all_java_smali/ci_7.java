package com.my.target;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ci extends by {
    private final String source;

    private ci(String str) {
        this.source = str;
    }

    public static ci newContent(cg cgVar, String str) {
        ci ciVar = new ci(str);
        ciVar.id = cgVar.id;
        ciVar.trackingLink = cgVar.trackingLink;
        ciVar.deeplink = cgVar.deeplink;
        ciVar.urlscheme = cgVar.urlscheme;
        ciVar.bundleId = cgVar.bundleId;
        ciVar.navigationType = cgVar.navigationType;
        ciVar.directLink = cgVar.directLink;
        ciVar.openInBrowser = cgVar.openInBrowser;
        return ciVar;
    }

    public String getSource() {
        return this.source;
    }
}
