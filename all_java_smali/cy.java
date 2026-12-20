package com.my.target;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class cy {
    private boolean eN = true;
    private final String type;
    private final String url;

    protected cy(String str, String str2) {
        this.type = str;
        this.url = str2;
    }

    public static cy c(String str, String str2) {
        return new cy(str, str2);
    }

    public boolean cw() {
        return this.eN;
    }

    public String getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public void w(boolean z) {
        this.eN = z;
    }
}
