package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class agx extends ags<String, String> {
    private final anb a = new anb();

    agx() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.yandex.mobile.ads.impl.ags
    public akx<String> a(String str, String str2) {
        if ("review_count".equals(str)) {
            try {
                str2 = this.a.a(str2);
            } catch (com.yandex.mobile.ads.nativeads.af unused) {
            }
        }
        return a(str, "string", str2);
    }
}
