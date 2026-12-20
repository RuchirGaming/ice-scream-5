package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.annotation.RequiresApi;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3V, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
@RequiresApi(16)
public final class C3V {
    public static Object A00(final C3U c3u) {
        return new AccessibilityNodeProvider() { // from class: com.facebook.ads.redexgen.X.3T
            @Override // android.view.accessibility.AccessibilityNodeProvider
            public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
                return (AccessibilityNodeInfo) c3u.A4B(i);
            }

            @Override // android.view.accessibility.AccessibilityNodeProvider
            public final List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i) {
                return c3u.A5L(str, i);
            }

            @Override // android.view.accessibility.AccessibilityNodeProvider
            public final boolean performAction(int i, int i2, Bundle bundle) {
                return c3u.ACr(i, i2, bundle);
            }
        };
    }
}
