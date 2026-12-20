package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3K, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C3K {
    public static final C3J A00;

    static {
        if (Build.VERSION.SDK_INT >= 19) {
            A00 = new C0576Ez();
        } else if (Build.VERSION.SDK_INT >= 16) {
            A00 = new C1218bm();
        } else {
            A00 = new C3J();
        }
    }

    public static int A00(AccessibilityEvent accessibilityEvent) {
        return A00.A00(accessibilityEvent);
    }

    public static void A01(AccessibilityEvent accessibilityEvent, int i) {
        A00.A01(accessibilityEvent, i);
    }
}
