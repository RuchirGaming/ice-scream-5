package com.inmobi.media;

import android.content.Context;

/* JADX INFO: compiled from: MraidJsFetcher.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ch {
    private static final String c = ch.class.getSimpleName();
    public String a;
    public gh b;
    private int d;
    private int e;
    private long f;

    public ch(String str, int i, int i2, long j) {
        this.a = str;
        this.d = i;
        this.e = i2;
        this.f = j;
    }

    static /* synthetic */ boolean a(ch chVar) {
        Context contextC = gu.c();
        if (contextC != null) {
            if ((System.currentTimeMillis() / 1000) - new hd(contextC, "mraid_js_store").a() > chVar.f) {
                return true;
            }
        }
        return false;
    }
}
