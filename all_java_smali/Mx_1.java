package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class Mx {
    private static Map<String, Wx> a = new HashMap();
    private static Map<String, Jx> b = new HashMap();
    private static final Object c = new Object();
    private static final Object d = new Object();

    public static Jx a(String str) {
        if (TextUtils.isEmpty(str)) {
            return a();
        }
        Jx jx = b.get(str);
        if (jx == null) {
            synchronized (d) {
                jx = b.get(str);
                if (jx == null) {
                    jx = new Jx(str);
                    b.put(str, jx);
                }
            }
        }
        return jx;
    }

    public static Wx b(String str) {
        if (TextUtils.isEmpty(str)) {
            return b();
        }
        Wx wx = a.get(str);
        if (wx == null) {
            synchronized (c) {
                wx = a.get(str);
                if (wx == null) {
                    wx = new Wx(str);
                    a.put(str, wx);
                }
            }
        }
        return wx;
    }

    public static Jx a() {
        return Jx.h();
    }

    public static Wx b() {
        return Wx.h();
    }
}
