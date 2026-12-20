package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class y {
    public static final u a = a(1, "Received unsupported ad type");
    public static final u b = a(5, "android.webkit.WebView database is inoperable");
    public static final u c = a(1, "Ad was loaded successfully, but there is not enough space to display it");
    public static final u d = a(1, "Internal state wasn't completely configured");
    public static final u e = a(1, "Incorrect data in server response");
    public static final u f = a(1, "Invalid server response code");
    public static final u g = a(1, "Ad request failed with unexpected exception");
    public static final u h = a(1, "Service temporarily unavailable");
    public static final u i = a(1, "Banner rendering failed with timeout");
    public static final u j = a(4, "Ad request completed successfully, but there are no ads available");
    public static final u k = a(3, "No connection. Please check your internet connection");
    public static final u l = a(3, "Ad request failed with network error");
    public static final u m = a(2, "Provided block ID doesn't exist");
    public static final u n = a(2, "Ad request configured incorrectly");
    public static final u o = a(2, "Invalid request parameters");
    public static final u p = a(2, "Invalid Block ID");
    public static final u q = a(2, "Invalid ad size");
    public static final u r = new u(2, String.format("Incorrect AppMetrica Version. Minimum supported AppMetrica SDK Version is %s. Please, check your AppMetrica version.", "3.5.0"));
    public static final u s = a(2, String.format("Incorrect AppMetrica Integration. Minimum supported AppMetrica SDK Version is %s. Please, check your AppMetrica integration.", "3.5.0"));
    public static final u t = a(0, "Unknown error");

    public static u a(String str) {
        return a(1, str);
    }

    private static u a(int i2, String str) {
        return new u(i2, str);
    }
}
