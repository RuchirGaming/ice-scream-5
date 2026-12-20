package com.vungle.mediation;

import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class AdapterParametersParser {
    private static final String TAG = VungleManager.class.getSimpleName();

    AdapterParametersParser() {
    }

    static class Config {
        private String appId;
        private String requestUniqueId;

        Config() {
        }

        public String getAppId() {
            return this.appId;
        }

        public String getRequestUniqueId() {
            return this.requestUniqueId;
        }
    }

    public static Config parse(Bundle bundle, Bundle bundle2) throws IllegalArgumentException {
        String string = bundle2.getString("appid");
        if (string == null || string.isEmpty()) {
            Log.e(TAG, "Vungle app ID should be specified!");
            throw new IllegalArgumentException();
        }
        String string2 = null;
        if (bundle != null && bundle.containsKey("uniqueVungleRequestKey")) {
            string2 = bundle.getString("uniqueVungleRequestKey");
        }
        Config config = new Config();
        config.appId = string;
        config.requestUniqueId = string2;
        return config;
    }
}
