package com.ironsource.mediationsdk.utils;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.Configurations;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface OnMediationInitializationListener {
    void onInitFailed(String str);

    void onInitSuccess(List<IronSource.AD_UNIT> list, boolean z, Configurations configurations);

    void onStillInProgressAfter15Secs();
}
