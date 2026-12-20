package com.yandex.mobile.ads.instream;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class InstreamAdRequestConfiguration {
    private final String a;
    private final String b;
    private final Map<String, String> c;

    /* synthetic */ InstreamAdRequestConfiguration(Builder builder, byte b) {
        this(builder);
    }

    private InstreamAdRequestConfiguration(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
        this.c = builder.c;
    }

    public final String getCategoryId() {
        return this.a;
    }

    public final String getPageId() {
        return this.b;
    }

    public final Map<String, String> getParameters() {
        return this.c;
    }

    public static final class Builder {
        private String a = "0";
        private final String b;
        private Map<String, String> c;

        public Builder(String str) {
            this.b = str;
        }

        public final InstreamAdRequestConfiguration build() {
            return new InstreamAdRequestConfiguration(this, (byte) 0);
        }

        public final Builder setCategoryId(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.a = str;
                return this;
            }
            throw new IllegalArgumentException("Passed categoryId is empty");
        }

        public final Builder setParameters(Map<String, String> map) {
            this.c = map;
            return this;
        }
    }
}
