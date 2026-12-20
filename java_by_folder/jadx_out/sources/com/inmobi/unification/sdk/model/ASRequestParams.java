package com.inmobi.unification.sdk.model;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ASRequestParams {
    public String a;
    public String b;
    public String c;
    public boolean d;

    public static class Builder {
        private String a9Params;
        private boolean hasDynamicMediation;
        private String pubKeys;
        private String vcUserId;

        public Builder setPubKeys(String str) {
            this.pubKeys = str;
            return this;
        }

        public Builder setA9Params(String str) {
            this.a9Params = str;
            return this;
        }

        public Builder setVcUserId(String str) {
            this.vcUserId = str;
            return this;
        }

        public Builder setHasDynamicMediation(boolean z) {
            this.hasDynamicMediation = z;
            return this;
        }

        public ASRequestParams build() {
            ASRequestParams aSRequestParams = new ASRequestParams();
            aSRequestParams.a = this.pubKeys;
            aSRequestParams.b = this.a9Params;
            aSRequestParams.c = this.vcUserId;
            aSRequestParams.d = this.hasDynamicMediation;
            return aSRequestParams;
        }
    }
}
