package com.ironsource.mediationsdk;

import android.content.Context;
import com.ironsource.mediationsdk.model.Placement;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface IProgRvManager extends IProgManager {
    boolean isRewardedVideoAvailable();

    void shouldTrackNetworkState(Context context, boolean z);

    void showRewardedVideo(Placement placement);
}
