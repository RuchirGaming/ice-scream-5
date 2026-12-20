package com.yodo1.sdk.kit;

import android.content.Context;
import com.yodo1.sdk.base.android.Yodo1BaseApplication;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
@Deprecated
public class Yodo1KitApplication extends Yodo1BaseApplication {
    @Override // com.yodo1.sdk.base.android.Yodo1BaseApplication, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // com.yodo1.sdk.base.android.Yodo1BaseApplication, android.app.Application
    public void onCreate() {
        super.onCreate();
    }
}
