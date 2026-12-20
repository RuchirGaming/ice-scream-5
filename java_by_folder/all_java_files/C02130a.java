package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.RequiresApi;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0a, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
@RequiresApi(21)
public class C02130a extends C02160d {
    @Override // com.facebook.ads.redexgen.X.AnonymousClass30
    public final C3I A08(View view, C3I c3i) {
        WindowInsets windowInsets = (WindowInsets) C3I.A01(c3i);
        WindowInsets windowInsetsDispatchApplyWindowInsets = view.dispatchApplyWindowInsets(windowInsets);
        if (windowInsetsDispatchApplyWindowInsets != windowInsets) {
            windowInsets = new WindowInsets(windowInsetsDispatchApplyWindowInsets);
        }
        return C3I.A00(windowInsets);
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass30
    public final C3I A09(View view, C3I c3i) {
        WindowInsets windowInsets = (WindowInsets) C3I.A01(c3i);
        WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsets);
        if (windowInsetsOnApplyWindowInsets != windowInsets) {
            windowInsets = new WindowInsets(windowInsetsOnApplyWindowInsets);
        }
        return C3I.A00(windowInsets);
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass30
    public final void A0B(View view) {
        view.stopNestedScroll();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass30
    public final void A0F(View view, final InterfaceC02742l interfaceC02742l) {
        if (interfaceC02742l == null) {
            view.setOnApplyWindowInsetsListener(null);
        } else {
            view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.facebook.ads.redexgen.X.2z
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                    return (WindowInsets) C3I.A01(interfaceC02742l.A9o(view2, C3I.A00(windowInsets)));
                }
            });
        }
    }
}
