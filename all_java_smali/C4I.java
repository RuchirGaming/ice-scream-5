package com.facebook.ads.redexgen.X;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4I, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public abstract class C4I {
    public static byte[] A06;
    public static String[] A07 = {"wCFFy4v0UHolBGzubHhtaTK0KlaK5TU8", "WXL", "veTi", "n3", "rW28yUWMMTgiQlEcIz6smwE3e87Fn5Ax", "QU5acghFPGL2KQJts4swUt9W5A9MK8iM", "qIZlYUWuFA6tmX766BSANKSPkXlWbMWT", "RhPzJuizv3JTUr3AZhw4zLdz5ZpO"};
    public C4G A04 = null;
    public ArrayList<RecyclerView.ItemAnimator.ItemAnimatorFinishedListener> A05 = new ArrayList<>();
    public long A00 = 120;
    public long A03 = 120;
    public long A02 = 250;
    public long A01 = 250;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 42);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A06 = new byte[]{85, 84, 123, 84, 83, 87, 91, 78, 83, 85, 84, 73, 124, 83, 84, 83, 73, 82, 95, 94};
    }

    public abstract boolean A0E(@NonNull AbstractC03194e abstractC03194e, @Nullable C4H c4h, @NonNull C4H c4h2);

    public abstract boolean A0F(@NonNull AbstractC03194e abstractC03194e, @NonNull C4H c4h, @Nullable C4H c4h2);

    public abstract boolean A0G(@NonNull AbstractC03194e abstractC03194e, @NonNull C4H c4h, @NonNull C4H c4h2);

    public abstract boolean A0H(@NonNull AbstractC03194e abstractC03194e, @NonNull AbstractC03194e abstractC03194e2, @NonNull C4H c4h, @NonNull C4H c4h2);

    public abstract void A0I();

    public abstract void A0J();

    public abstract void A0K(AbstractC03194e abstractC03194e);

    public abstract boolean A0L();

    static {
        A03();
    }

    public static int A00(AbstractC03194e abstractC03194e) {
        int pos = abstractC03194e.A0C & 14;
        if (abstractC03194e.A0b()) {
            return 4;
        }
        if ((pos & 4) == 0) {
            int iA0J = abstractC03194e.A0J();
            int iA0G = abstractC03194e.A0G();
            String[] strArr = A07;
            String str = strArr[3];
            String str2 = strArr[1];
            int length = str.length();
            int oldPos = str2.length();
            if (length == oldPos) {
                throw new RuntimeException();
            }
            A07[0] = "z6mPnscAmNwlAliMzxZ9cFQDVALsWjfG";
            if (iA0J != -1 && iA0G != -1 && iA0J != iA0G) {
                return pos | 2048;
            }
            return pos;
        }
        return pos;
    }

    private final C4H A01() {
        return new C4H();
    }

    public final long A04() {
        return this.A00;
    }

    public final long A05() {
        return this.A01;
    }

    public final long A06() {
        return this.A02;
    }

    public final long A07() {
        return this.A03;
    }

    @NonNull
    public final C4H A08(@NonNull C03164b c03164b, @NonNull AbstractC03194e abstractC03194e) {
        return A01().A01(abstractC03194e);
    }

    @NonNull
    public final C4H A09(@NonNull C03164b c03164b, @NonNull AbstractC03194e abstractC03194e, int i, @NonNull List<Object> list) {
        return A01().A01(abstractC03194e);
    }

    public final void A0A() {
        int i = this.A05.size();
        if (0 < i) {
            this.A05.get(0);
            throw new NullPointerException(A02(0, 20, 16));
        }
        this.A05.clear();
    }

    public final void A0B(C4G c4g) {
        this.A04 = c4g;
    }

    public final void A0C(AbstractC03194e abstractC03194e) {
        C4G c4g = this.A04;
        if (c4g != null) {
            c4g.A9n(abstractC03194e);
        }
    }

    public boolean A0D(@NonNull AbstractC03194e abstractC03194e) {
        return true;
    }

    public boolean A0M(@NonNull AbstractC03194e abstractC03194e, @NonNull List<Object> list) {
        return A0D(abstractC03194e);
    }
}
