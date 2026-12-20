package com.my.target;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ck extends by {
    private String mraidJs;
    private String source;
    private int timeout = 60;

    private ck() {
    }

    public static ck newBanner() {
        return new ck();
    }

    public String getMraidJs() {
        return this.mraidJs;
    }

    public String getSource() {
        return this.source;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public void setMraidJs(String str) {
        this.mraidJs = str;
    }

    public void setSource(String str) {
        this.source = str;
    }

    public void setTimeout(int i) {
        this.timeout = i;
    }
}
