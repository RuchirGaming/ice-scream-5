package com.adcolony.sdk;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class AdColonyAdViewListener {
    String a = "";
    AdColonyAdSize b;
    j0 c;

    AdColonyAdSize a() {
        return this.b;
    }

    j0 b() {
        return this.c;
    }

    String c() {
        return this.a;
    }

    public void onClicked(AdColonyAdView adColonyAdView) {
    }

    public void onClosed(AdColonyAdView adColonyAdView) {
    }

    public void onLeftApplication(AdColonyAdView adColonyAdView) {
    }

    public void onOpened(AdColonyAdView adColonyAdView) {
    }

    public abstract void onRequestFilled(AdColonyAdView adColonyAdView);

    public void onRequestNotFilled(AdColonyZone adColonyZone) {
    }

    void a(j0 j0Var) {
        this.c = j0Var;
    }

    void a(String str) {
        this.a = str;
    }

    void a(AdColonyAdSize adColonyAdSize) {
        this.b = adColonyAdSize;
    }
}
