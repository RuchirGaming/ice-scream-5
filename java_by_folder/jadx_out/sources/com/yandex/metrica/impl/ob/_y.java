package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class _y extends Py<String> {
    public _y(int i, String str) {
        this(i, str, Mx.b());
    }

    @Override // com.yandex.metrica.impl.ob.Py
    public /* bridge */ /* synthetic */ String a() {
        return super.a();
    }

    @Override // com.yandex.metrica.impl.ob.Py
    public /* bridge */ /* synthetic */ int b() {
        return super.b();
    }

    public _y(int i, String str, Wx wx) {
        super(i, str, wx);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1416cz
    public String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            byte[] bytes = str.getBytes(com.google.android.exoplayer2.C.UTF8_NAME);
            if (bytes.length <= b()) {
                return str;
            }
            String str2 = new String(bytes, 0, b(), com.google.android.exoplayer2.C.UTF8_NAME);
            try {
                if (this.c.c()) {
                    this.c.e("\"%s\" %s exceeded limit of %d bytes", a(), str, Integer.valueOf(b()));
                }
            } catch (UnsupportedEncodingException unused) {
            }
            return str2;
        } catch (UnsupportedEncodingException unused2) {
            return str;
        }
    }
}
