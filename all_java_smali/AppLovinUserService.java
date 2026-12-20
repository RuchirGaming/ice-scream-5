package com.applovin.sdk;

import android.app.Activity;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public interface AppLovinUserService {

    public interface OnConsentDialogDismissListener {
        void onDismiss();
    }

    void showConsentDialog(Activity activity, OnConsentDialogDismissListener onConsentDialogDismissListener);
}
