package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.az, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1362az extends Py<String> {
    public C1362az(int i, String str) {
        this(i, str, Wx.h());
    }

    @Override // com.yandex.metrica.impl.ob.Py
    public /* bridge */ /* synthetic */ String a() {
        return super.a();
    }

    @Override // com.yandex.metrica.impl.ob.Py
    public /* bridge */ /* synthetic */ int b() {
        return super.b();
    }

    public C1362az(int i, String str, Wx wx) {
        super(i, str, wx);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1416cz
    public String a(String str) {
        if (str == null || str.length() <= b()) {
            return str;
        }
        String strSubstring = str.substring(0, b());
        if (this.c.c()) {
            this.c.e("\"%s\" %s size exceeded limit of %d characters", a(), str, Integer.valueOf(b()));
        }
        return strSubstring;
    }
}
