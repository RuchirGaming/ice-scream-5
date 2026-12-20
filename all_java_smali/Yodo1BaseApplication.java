package com.yodo1.sdk.base.android;

import android.app.Application;
import android.content.Context;
import androidx.multidex.MultiDex;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class Yodo1BaseApplication extends Application {
    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        MultiDex.install(this);
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
    }
}
