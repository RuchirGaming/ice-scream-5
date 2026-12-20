package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.os.Bundle;
import android.view.Window;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ah, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1152ah implements LB {
    @Override // com.facebook.ads.redexgen.X.LB
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Window.Callback callback = activity.getWindow() != null ? activity.getWindow().getCallback() : null;
        if (callback != null) {
            L7 l7 = new L7(callback, activity);
            L7.A00(new C1153ai(this));
            activity.getWindow().setCallback(l7);
        }
    }
}
