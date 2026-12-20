package com.yandex.mobile.ads.video.models.ad;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class SkipOffset {
    private final String a;

    SkipOffset(a aVar) {
        this.a = aVar.a;
    }

    public String getRawValue() {
        return this.a;
    }

    public static class a {
        private final String a;

        public a(String str) {
            this.a = str;
        }

        public final SkipOffset a() {
            return new SkipOffset(this);
        }
    }
}
