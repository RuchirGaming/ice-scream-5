package com.facebook.ads.redexgen.X;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public abstract class AbstractC1197bQ extends C4I {
    public static String[] A01 = {"ufm8s7LRmOM7", "sIBwdoM05ajejE", "0NxvrnR7UZDHrBy4xVhLU5lsqzWJ5R3x", "FsILnIqpIa8iE3wffvJrO4tNlZdDmpUd", "wKnqjXSh8f61FKWyknAGi8xlXXoDdiLA", "lpMPMGmveEx5YZPPZgDkriuB4nzdouJK", "fQPzW90JHWOApVaaQbndX59CGXgCnXlm", "Pp9SKBa6RS3IfLIGXA9e4oeVKGHa5CsE"};
    public boolean A00 = true;

    public abstract boolean A0R(AbstractC03194e abstractC03194e);

    public abstract boolean A0S(AbstractC03194e abstractC03194e);

    public abstract boolean A0T(AbstractC03194e abstractC03194e, int i, int i2, int i3, int i4);

    public abstract boolean A0U(AbstractC03194e abstractC03194e, AbstractC03194e abstractC03194e2, int i, int i2, int i3, int i4);

    @Override // com.facebook.ads.redexgen.X.C4I
    public final boolean A0D(@NonNull AbstractC03194e abstractC03194e) {
        return !this.A00 || abstractC03194e.A0b();
    }

    @Override // com.facebook.ads.redexgen.X.C4I
    public final boolean A0E(@NonNull AbstractC03194e abstractC03194e, @Nullable C4H c4h, @NonNull C4H c4h2) {
        if (c4h != null && (c4h.A01 != c4h2.A01 || c4h.A03 != c4h2.A03)) {
            return A0T(abstractC03194e, c4h.A01, c4h.A03, c4h2.A01, c4h2.A03);
        }
        return A0R(abstractC03194e);
    }

    @Override // com.facebook.ads.redexgen.X.C4I
    public final boolean A0F(@NonNull AbstractC03194e abstractC03194e, @NonNull C4H c4h, @Nullable C4H c4h2) {
        int i = c4h.A01;
        int i2 = c4h.A03;
        View view = abstractC03194e.A0H;
        int left = c4h2 == null ? view.getLeft() : c4h2.A01;
        int newLeft = c4h2 == null ? view.getTop() : c4h2.A03;
        if (!abstractC03194e.A0c() && (i != left || i2 != newLeft)) {
            view.layout(left, newLeft, view.getWidth() + left, view.getHeight() + newLeft);
            return A0T(abstractC03194e, i, i2, left, newLeft);
        }
        return A0S(abstractC03194e);
    }

    @Override // com.facebook.ads.redexgen.X.C4I
    public final boolean A0G(@NonNull AbstractC03194e abstractC03194e, @NonNull C4H c4h, @NonNull C4H c4h2) {
        if (c4h.A01 != c4h2.A01 || c4h.A03 != c4h2.A03) {
            return A0T(abstractC03194e, c4h.A01, c4h.A03, c4h2.A01, c4h2.A03);
        }
        A0O(abstractC03194e);
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.C4I
    public final boolean A0H(@NonNull AbstractC03194e abstractC03194e, @NonNull AbstractC03194e abstractC03194e2, @NonNull C4H c4h, @NonNull C4H c4h2) {
        int fromTop;
        int toLeft;
        int i = c4h.A01;
        int i2 = c4h.A03;
        if (abstractC03194e2.A0h()) {
            fromTop = c4h.A01;
            toLeft = c4h.A03;
        } else {
            fromTop = c4h2.A01;
            toLeft = c4h2.A03;
        }
        if (A01[1].length() != 14) {
            throw new RuntimeException();
        }
        A01[1] = "7F8ns227Orjao7";
        return A0U(abstractC03194e, abstractC03194e2, i, i2, fromTop, toLeft);
    }

    public final void A0N(AbstractC03194e abstractC03194e) {
        A0C(abstractC03194e);
    }

    public final void A0O(AbstractC03194e abstractC03194e) {
        A0C(abstractC03194e);
    }

    public final void A0P(AbstractC03194e abstractC03194e) {
        A0C(abstractC03194e);
    }

    public final void A0Q(AbstractC03194e abstractC03194e, boolean z) {
        A0C(abstractC03194e);
    }
}
