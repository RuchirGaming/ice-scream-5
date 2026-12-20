package com.inmobi.media;

/* JADX INFO: compiled from: NativeWebViewAsset.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bv extends bh {
    public boolean A;
    public boolean B;
    public String z;

    public bv(String str, String str2, bi biVar, String str3, boolean z) {
        super(str, str2, "WEBVIEW", biVar);
        this.A = false;
        this.e = str3;
        this.B = z;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    public static String c(String str) {
        byte b;
        switch (str.trim()) {
            case "reference_html":
                b = 4;
                break;
            case "reference_iframe":
                b = 3;
                break;
            case "url":
                b = 1;
                break;
            case "html":
                b = 2;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 1) {
            return "URL";
        }
        if (b == 2) {
            return "HTML";
        }
        if (b != 3) {
            return b != 4 ? "UNKNOWN" : "REF_HTML";
        }
        return "REF_IFRAME";
    }
}
