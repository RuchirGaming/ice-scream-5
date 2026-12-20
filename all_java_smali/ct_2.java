package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ct implements cq<String> {
    @Override // com.yandex.mobile.ads.impl.cq
    public final /* synthetic */ String b(arl arlVar) {
        return a(arlVar);
    }

    private static String a(arl arlVar) {
        if (arlVar.b == null) {
            return null;
        }
        try {
            return new String(arlVar.b, asd.a(arlVar.c));
        } catch (Exception unused) {
            return new String(arlVar.b);
        }
    }
}
