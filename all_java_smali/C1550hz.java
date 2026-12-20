package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1550hz extends AbstractC1469ez<String, Sy> {
    public C1550hz(int i) {
        super(i);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1576iz
    public C1442dz<String, Sy> a(String str) {
        int length = 0;
        if (str != null && str.length() > a()) {
            String strSubstring = str.substring(0, a());
            C1662md.d(str);
            C1662md.d(strSubstring);
            length = str.getBytes().length - strSubstring.getBytes().length;
            str = strSubstring;
        }
        return new C1442dz<>(str, new Ry(length));
    }
}
