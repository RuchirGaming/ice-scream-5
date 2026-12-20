package com.google.android.play.core.assetpacks;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class AssetPackManagerFactory {
    public static synchronized AssetPackManager getInstance(Context context) {
        return db.j(context).a();
    }
}
