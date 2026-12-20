package com.yandex.mobile.ads.video;

import android.text.TextUtils;
import com.yandex.mobile.ads.impl.asy;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class VmapRequestConfiguration {
    private final String a;
    private final String b;

    /* synthetic */ VmapRequestConfiguration(Builder builder, byte b) {
        this(builder);
    }

    private VmapRequestConfiguration(Builder builder) {
        this.a = builder.b;
        this.b = builder.a;
    }

    public final String getCategoryId() {
        return this.a;
    }

    public final String getPageId() {
        return this.b;
    }

    public static final class Builder {
        private final String a;
        private String b = "0";

        public Builder(String str) {
            this.a = str;
            asy.a(str, "PageId");
        }

        public final VmapRequestConfiguration build() {
            return new VmapRequestConfiguration(this, (byte) 0);
        }

        public final Builder setCategory(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.b = str;
                return this;
            }
            throw new IllegalArgumentException("Passed categoryId is empty");
        }
    }
}
