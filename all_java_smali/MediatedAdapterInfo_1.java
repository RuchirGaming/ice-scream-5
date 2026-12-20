package com.yandex.mobile.ads.mediation.base;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class MediatedAdapterInfo {
    private final String a;
    private final String b;
    private final String c;

    private MediatedAdapterInfo(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
        this.c = builder.c;
    }

    final String getAdapterVersion() {
        return this.a;
    }

    final String getNetworkName() {
        return this.b;
    }

    final String getNetworkSdkVersion() {
        return this.c;
    }

    static final class Builder {
        private String a;
        private String b;
        private String c;

        Builder() {
        }

        final MediatedAdapterInfo build() {
            return new MediatedAdapterInfo(this);
        }

        final Builder setAdapterVersion(String str) {
            this.a = str;
            return this;
        }

        final Builder setNetworkName(String str) {
            this.b = str;
            return this;
        }

        final Builder setNetworkSdkVersion(String str) {
            this.c = str;
            return this;
        }
    }
}
