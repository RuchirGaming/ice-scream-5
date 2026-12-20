package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Cm {
    private Context a;

    public Cm(Context context) {
        this.a = context;
    }

    public String a(C1958xn c1958xn) {
        String strA = On.a(c1958xn);
        if (strA != null) {
            return b(strA);
        }
        return null;
    }

    public C1958xn b(long j, String str) {
        String strA = a(str);
        if (strA == null) {
            return null;
        }
        return On.b(j, strA);
    }

    public String a(Zm zm) {
        String strA = On.a(zm);
        if (strA == null) {
            return null;
        }
        return b(strA);
    }

    public String b(String str) {
        try {
            return Zx.b(this.a, str);
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public Zm a(long j, String str) {
        String strA = a(str);
        if (strA == null) {
            return null;
        }
        return On.a(j, strA);
    }

    public String a(String str) {
        try {
            return Zx.a(this.a, str);
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }
}
