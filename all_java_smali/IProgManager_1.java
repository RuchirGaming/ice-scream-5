package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface IProgManager {
    void addImpressionDataListener(ImpressionDataListener impressionDataListener);

    void removeAllImpressionDataListeners();

    void removeImpressionDataListener(ImpressionDataListener impressionDataListener);
}
