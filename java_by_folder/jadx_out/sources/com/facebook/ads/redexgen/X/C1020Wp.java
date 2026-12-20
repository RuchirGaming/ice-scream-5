package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1020Wp implements InterfaceC0470Aj {
    public static byte[] A04;
    public final int A00;
    public final long A01;
    public final Context A02;

    @Nullable
    public final C9<WT> A03;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 74);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{73, 104, 107, 108, 120, 97, 121, 95, 104, 99, 105, 104, 127, 104, 127, 126, 75, 108, 110, 121, 98, 127, 116, Ascii.US, 40, 40, 53, 40, 122, 51, 52, 41, 46, 59, 52, 46, 51, 59, 46, 51, 52, 61, 122, Ascii.FS, Ascii.FS, 55, 42, 63, 61, 122, 63, 34, 46, 63, 52, 41, 51, 53, 52, Ascii.FS, 43, 43, 54, 43, 121, 48, 55, 42, 45, 56, 55, 45, 48, 56, 45, 48, 55, 62, 121, Ascii.US, Ascii.NAK, Ascii.CAN, Ascii.SUB, 121, 60, 33, 45, 60, 55, 42, 48, 54, 55, 92, 107, 107, 118, 107, 57, 112, 119, 106, 109, 120, 119, 109, 112, 120, 109, 112, 119, 126, 57, 86, 105, 108, 106, 57, 124, 97, 109, 124, 119, 106, 112, 118, 119, 52, 3, 3, Ascii.RS, 3, 81, Ascii.CAN, Ascii.US, 2, 5, Ascii.DLE, Ascii.US, 5, Ascii.CAN, Ascii.DLE, 5, Ascii.CAN, Ascii.US, Ascii.SYN, 81, 39, 33, 72, 81, Ascii.DC4, 9, 5, Ascii.DC4, Ascii.US, 2, Ascii.CAN, Ascii.RS, Ascii.US, 108, 79, 65, 68, 69, 68, 0, 102, 70, 77, 80, 69, 71, 97, 85, 68, 73, 79, 114, 69, 78, 68, 69, 82, 69, 82, Ascii.SO, Ascii.US, 60, 50, 55, 54, 55, 115, Ascii.US, 58, 49, 53, 63, 50, 48, Ascii.DC2, 38, 55, 58, 60, 1, 54, 61, 55, 54, 33, 54, 33, 125, 65, 98, 108, 105, 104, 105, 45, 65, 100, 111, 98, 125, 120, 126, 76, 120, 105, 100, 98, 95, 104, 99, 105, 104, 127, 104, 127, 35, 126, 93, 83, 86, 87, 86, Ascii.DC2, 126, 91, 80, 68, 66, 74, 100, 91, 86, 87, 93, 96, 87, 92, 86, 87, SignedBytes.MAX_POWER_OF_TWO, 87, SignedBytes.MAX_POWER_OF_TWO, Ascii.FS, 119, 123, 121, 58, 114, 117, 119, 113, 118, 123, 123, 127, 58, 117, 112, 103, 58, 125, 122, 96, 113, 102, 122, 117, 120, 58, 113, 108, 123, 100, 120, 117, 109, 113, 102, 38, 58, 113, 108, 96, 58, 114, 114, 121, 100, 113, 115, 58, 82, 114, 121, 100, 113, 115, 85, 97, 112, 125, 123, 70, 113, 122, 112, 113, 102, 113, 102, 37, 41, 43, 104, 32, 39, 37, 35, 36, 41, 41, 45, 104, 39, 34, 53, 104, 47, 40, 50, 35, 52, 40, 39, 42, 104, 35, 62, 41, 54, 42, 39, 63, 35, 52, 116, 104, 35, 62, 50, 104, 32, 42, 39, 37, 104, 10, 47, 36, 32, 42, 39, 37, 7, 51, 34, 47, 41, Ascii.DC4, 35, 40, 34, 35, 52, 35, 52, 121, 117, 119, 52, 124, 123, 121, 127, 120, 117, 117, 113, 52, 123, 126, 105, 52, 115, 116, 110, 127, 104, 116, 123, 118, 52, 127, 98, 117, 106, 118, 123, 99, 127, 104, 40, 52, 127, 98, 110, 52, 117, 106, 111, 105, 52, 86, 115, 120, 117, 106, 111, 105, 91, 111, 126, 115, 117, 72, 127, 116, 126, 127, 104, 127, 104, 92, 80, 82, 17, 89, 94, 92, 90, 93, 80, 80, 84, 17, 94, 91, 76, 17, 86, 81, 75, 90, 77, 81, 94, 83, 17, 90, 71, 80, 79, 83, 94, 70, 90, 77, Ascii.CR, 17, 90, 71, 75, 17, 73, 79, 6, 17, 115, 86, 93, 73, 79, 71, 105, 86, 91, 90, 80, 109, 90, 81, 91, 90, 77, 90, 77};
    }

    public C1020Wp(Context context) {
        this(context, 0);
    }

    public C1020Wp(Context context, int i) {
        this(context, null, i, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.C9 != com.facebook.ads.internal.exoplayer2.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.drm.FrameworkMediaCrypto> */
    @Deprecated
    public C1020Wp(Context context, @Nullable C9<WT> c9, int i, long j) {
        this.A02 = context;
        this.A00 = i;
        this.A01 = j;
        this.A03 = c9;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.C9 != com.facebook.ads.internal.exoplayer2.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.drm.FrameworkMediaCrypto> */
    private final void A02(Context context, @Nullable C9<WT> c9, long j, Handler handler, J9 j9, int i, ArrayList<InterfaceC1018Wn> arrayList) {
        arrayList.add(new C1W(context, InterfaceC0546Dt.A00, j, c9, false, handler, j9, 50));
        if (i == 0) {
            return;
        }
        int size = arrayList.size();
        if (i == 2) {
            size--;
        }
        try {
            try {
                try {
                    arrayList.add(size, (InterfaceC1018Wn) Class.forName(A00(469, 64, 117)).getConstructor(Boolean.TYPE, Long.TYPE, Handler.class, J9.class, Integer.TYPE).newInstance(true, Long.valueOf(j), handler, j9, 50));
                    Log.i(A00(0, 23, 71), A00(243, 27, 120));
                } catch (Exception e) {
                    e = e;
                    throw new RuntimeException(A00(127, 33, 59), e);
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (ClassNotFoundException unused) {
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.C9 != com.facebook.ads.internal.exoplayer2.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.drm.FrameworkMediaCrypto> */
    private final void A03(Context context, @Nullable C9<WT> c9, B8[] b8Arr, Handler handler, BG bg, int i, ArrayList<InterfaceC1018Wn> arrayList) {
        int i2;
        int i3;
        String strA00 = A00(0, 23, 71);
        arrayList.add(new C02401c(context, InterfaceC0546Dt.A00, c9, false, handler, bg, B1.A00(context), b8Arr));
        if (i == 0) {
            return;
        }
        int size = arrayList.size();
        if (i == 2) {
            size--;
        }
        try {
            i2 = size + 1;
            try {
                arrayList.add(size, (InterfaceC1018Wn) Class.forName(A00(403, 66, 80)).getConstructor(Handler.class, BG.class, B8[].class).newInstance(handler, bg, b8Arr));
                Log.i(strA00, A00(215, 28, 71));
            } catch (ClassNotFoundException unused) {
            } catch (Exception e) {
                e = e;
                throw new RuntimeException(A00(93, 34, 83), e);
            }
        } catch (ClassNotFoundException unused2) {
            i2 = size;
        } catch (Exception e2) {
            e = e2;
        }
        try {
            InterfaceC1018Wn renderer = (InterfaceC1018Wn) Class.forName(A00(337, 66, 12)).getConstructor(Handler.class, BG.class, B8[].class).newInstance(handler, bg, b8Arr);
            i3 = i2 + 1;
            try {
                arrayList.add(i2, renderer);
                Log.i(strA00, A00(187, 28, 25));
            } catch (ClassNotFoundException unused3) {
            } catch (Exception e3) {
                e = e3;
                throw new RuntimeException(A00(59, 34, 19), e);
            }
        } catch (ClassNotFoundException unused4) {
            i3 = i2;
        } catch (Exception e4) {
            e = e4;
        }
        try {
            try {
                InterfaceC1018Wn renderer2 = (InterfaceC1018Wn) Class.forName(A00(270, 67, 94)).getConstructor(Handler.class, BG.class, B8[].class).newInstance(handler, bg, b8Arr);
                try {
                    arrayList.add(i3, renderer2);
                    Log.i(strA00, A00(160, 27, 106));
                } catch (Exception e5) {
                    e = e5;
                    throw new RuntimeException(A00(23, 36, 16), e);
                }
            } catch (Exception e6) {
                e = e6;
            }
        } catch (ClassNotFoundException unused5) {
        }
    }

    private final void A04(Context context, E6 e6, Looper looper, int i, ArrayList<InterfaceC1018Wn> arrayList) {
        arrayList.add(new C02872y(e6, looper));
    }

    private final void A05(Context context, GO go, Looper looper, int i, ArrayList<InterfaceC1018Wn> arrayList) {
        arrayList.add(new C02852w(go, looper));
    }

    private final B8[] A06() {
        return new B8[0];
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.C9 != com.facebook.ads.internal.exoplayer2.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.drm.FrameworkMediaCrypto> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0470Aj
    public final InterfaceC1018Wn[] A4P(Handler handler, J9 j9, BG bg, GO go, E6 e6, @Nullable C9<WT> c9) {
        C9<WT> c10 = c9;
        if (c10 == null) {
            c10 = this.A03;
        }
        ArrayList<InterfaceC1018Wn> arrayList = new ArrayList<>();
        A02(this.A02, c10, this.A01, handler, j9, this.A00, arrayList);
        A03(this.A02, c10, A06(), handler, bg, this.A00, arrayList);
        A05(this.A02, go, handler.getLooper(), this.A00, arrayList);
        A04(this.A02, e6, handler.getLooper(), this.A00, arrayList);
        return (InterfaceC1018Wn[]) arrayList.toArray(new InterfaceC1018Wn[arrayList.size()]);
    }
}
