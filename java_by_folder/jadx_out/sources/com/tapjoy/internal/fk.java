package com.tapjoy.internal;

import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class fk {
    private static fk a = new fk();

    public static URLConnection a(URL url) {
        return url.openConnection();
    }
}
