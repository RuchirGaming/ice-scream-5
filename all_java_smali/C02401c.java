package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.Format;
import com.facebook.ads.internal.exoplayer2.drm.DrmInitData;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1c, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
@TargetApi(16)
public final class C02401c extends AnonymousClass39 implements IM {
    public static byte[] A0E;
    public static String[] A0F = {"aLXIjAOeq43kD47uUx47KIQfBztZ5JR6", "bYDvuG1CO7Q3NDumZhhBhB8jHe", "lzauC9VKCpzgBdv7KHug0xPju0EyyDRc", "zBmjWuq", "FwqFg", "FmVSMSIXQUSd0OcxsELVimAN3SmZwHxI", "I9K2sHUvqtNZm1Rj9xJMtQcmEPzsJytW", "SRtBuggTCbvw2MXSYfok3SEL95E53gc0"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public MediaFormat A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public final Context A0B;
    public final BF A0C;
    public final BL A0D;

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 16);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A0E = new byte[]{7, 5, Ascii.DLE, 102, Ascii.ESC, Ascii.CR, Ascii.VT, 102, 41, 41, 43, 102, 44, 45, 43, 65, 67, 86, 32, 105, 97, 97, 105, 98, 107, 32, 124, 111, 121, 32, 106, 107, 109, 97, 106, 107, 124, 54, 57, 51, 37, 56, 62, 51, 121, 36, 56, 49, 35, 32, 54, 37, 50, 121, 59, 50, 54, 57, 53, 54, 52, 60, SignedBytes.MAX_POWER_OF_TWO, 84, 69, 72, 78, Ascii.SO, 83, SignedBytes.MAX_POWER_OF_TWO, 86, Ascii.CAN, 19, Ascii.SUB, Ascii.NAK, Ascii.NAK, Ascii.RS, Ascii.ETB, 86, Ascii.CAN, Ascii.DC4, Ascii.SO, Ascii.NAK, Ascii.SI, 63, 50, 37, 56, 59, 35, 50, 76, 65, 86, 75, 85, 72, 80, 65, 95, 83, 74, Ascii.US, 91, 92, 66, 71, 70, Ascii.US, 65, 91, 72, 87, 70, 66, 70, 78, 48, 50, 41, 47, 50, 41, 52, 57, 121, 107, 103, 122, 102, 111, 39, 120, 107, 126, 111, 70, 84, 88, 70, SignedBytes.MAX_POWER_OF_TWO, 91, 82, 5, Ascii.SUB, Ascii.CR, Ascii.DLE, Ascii.EM, 19, Ascii.VT, Ascii.SUB};
    }

    static {
        A06();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.C9 != com.facebook.ads.internal.exoplayer2.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.drm.FrameworkMediaCrypto> */
    public C02401c(Context context, InterfaceC0546Dt interfaceC0546Dt, @Nullable C9<WT> c9, boolean z, @Nullable Handler handler, @Nullable BG bg, @Nullable B1 b1, B8... b8Arr) {
        this(context, interfaceC0546Dt, c9, z, handler, bg, new C1011Wg(b1, b8Arr));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.C9 != com.facebook.ads.internal.exoplayer2.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.drm.FrameworkMediaCrypto> */
    public C02401c(Context context, InterfaceC0546Dt interfaceC0546Dt, @Nullable C9<WT> c9, boolean z, @Nullable Handler handler, @Nullable BG bg, BL bl) {
        super(1, interfaceC0546Dt, c9, z);
        this.A0B = context.getApplicationContext();
        this.A0D = bl;
        this.A0C = new BF(handler, bg);
        bl.AEP(new C1009We(this));
    }

    private int A00(C0540Dn c0540Dn, Format format) {
        PackageManager packageManager;
        if (C0664Il.A02 < 24) {
            if (A04(15, 22, 30).equals(c0540Dn.A02)) {
                boolean z = true;
                if (C0664Il.A02 == 23 && (packageManager = this.A0B.getPackageManager()) != null && packageManager.hasSystemFeature(A04(37, 25, 71))) {
                    z = false;
                }
                if (z) {
                    return -1;
                }
            }
        }
        return format.A09;
    }

    private final int A01(C0540Dn c0540Dn, Format format, Format[] formatArr) {
        return A00(c0540Dn, format);
    }

    @SuppressLint({"InlinedApi"})
    private final MediaFormat A02(Format format, String str, int i) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(A04(113, 4, 59), str);
        mediaFormat.setInteger(A04(71, 13, 107), format.A05);
        mediaFormat.setInteger(A04(125, 11, 26), format.A0C);
        C0552Dz.A06(mediaFormat, format.A0P);
        C0552Dz.A04(mediaFormat, A04(99, 14, 34), i);
        if (C0664Il.A02 >= 23) {
            mediaFormat.setInteger(A04(117, 8, 80), 0);
        }
        return mediaFormat;
    }

    private void A05() {
        long jA6C = this.A0D.A6C(A8J());
        if (jA6C != Long.MIN_VALUE) {
            if (!this.A08) {
                jA6C = Math.max(this.A05, jA6C);
            }
            this.A05 = jA6C;
            this.A08 = false;
        }
    }

    public static boolean A08(String str) {
        if (C0664Il.A02 < 24 && A04(0, 15, 88).equals(str)) {
            if (A04(136, 7, 37).equals(C0664Il.A05) && (C0664Il.A03.startsWith(A04(143, 8, 111)) || C0664Il.A03.startsWith(A04(84, 7, 71)) || C0664Il.A03.startsWith(A04(91, 8, 52)))) {
                return true;
            }
        }
        return false;
    }

    private final boolean A09(String str) {
        int iA00 = IO.A00(str);
        if (iA00 != 0) {
            boolean zA8I = this.A0D.A8I(iA00);
            if (A0F[5].charAt(2) != 'V') {
                throw new RuntimeException();
            }
            A0F[1] = "OP";
            if (zA8I) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass39, com.facebook.ads.redexgen.X.AbstractC0532Df
    public final void A12() {
        try {
            this.A0D.ADS();
            try {
                super.A12();
            } finally {
                this.A0U.A00();
                this.A0C.A04(this.A0U);
            }
        } catch (Throwable th) {
            try {
                super.A12();
                throw th;
            } finally {
                this.A0U.A00();
                this.A0C.A04(this.A0U);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass39, com.facebook.ads.redexgen.X.AbstractC0532Df
    public final void A13() {
        super.A13();
        this.A0D.ACw();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass39, com.facebook.ads.redexgen.X.AbstractC0532Df
    public final void A14() {
        A05();
        this.A0D.pause();
        super.A14();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass39, com.facebook.ads.redexgen.X.AbstractC0532Df
    public final void A15(long j, boolean z) throws A9 {
        super.A15(j, z);
        this.A0D.reset();
        this.A05 = j;
        this.A07 = true;
        this.A08 = true;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass39, com.facebook.ads.redexgen.X.AbstractC0532Df
    public final void A16(boolean z) throws A9 {
        super.A16(z);
        this.A0C.A05(this.A0U);
        int i = A11().A00;
        if (i != 0) {
            this.A0D.A58(i);
        } else {
            this.A0D.A4m();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass39
    public final int A1A(MediaCodec mediaCodec, C0540Dn c0540Dn, Format format, Format format2) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e5  */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.C9 != com.facebook.ads.internal.exoplayer2.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.drm.FrameworkMediaCrypto> */
    @Override // com.facebook.ads.redexgen.X.AnonymousClass39
    public final int A1B(InterfaceC0546Dt interfaceC0546Dt, C9<WT> c9, Format format) throws C0549Dw {
        String str = format.A0O;
        boolean requiresSecureDecryption = false;
        if (!IO.A09(str)) {
            return 0;
        }
        int i = C0664Il.A02 >= 21 ? 32 : 0;
        boolean zA0x = AbstractC0532Df.A0x(c9, format.A0H);
        int i2 = 4;
        if (zA0x && A09(str) && interfaceC0546Dt.A73() != null) {
            int i3 = i | 8;
            if (A0F[7].charAt(17) != 'P') {
                A0F[2] = "2JbhCO8WUJxg1dEMjqsmqHsLUOCbHvmd";
                return i3 | 4;
            }
        } else {
            if ((A04(62, 9, 49).equals(str) && !this.A0D.A8I(format.A0A)) || !this.A0D.A8I(2)) {
                return 1;
            }
            boolean z = false;
            DrmInitData drmInitData = format.A0H;
            if (drmInitData != null) {
                for (int i4 = 0; i4 < i; i4++) {
                    z |= drmInitData.A01(i4).A03;
                }
            }
            C0540Dn c0540DnA6J = interfaceC0546Dt.A6J(str, z);
            if (c0540DnA6J == null) {
                if (!z) {
                    return 1;
                }
                C0540Dn c0540DnA6J2 = interfaceC0546Dt.A6J(str, false);
                if (A0F[7].charAt(17) != 'P') {
                    String[] strArr = A0F;
                    strArr[0] = "5t6lwnZxCy2d0LK1iys4a5spMU1PRxL4";
                    strArr[6] = "MLRfngDPgLR4PHXf8VCaBDfWkQKvwd69";
                    return c0540DnA6J2 != null ? 2 : 1;
                }
            } else {
                if (!zA0x) {
                    return 2;
                }
                if (C0664Il.A02 >= 21) {
                    int i5 = format.A0C;
                    if (A0F[4].length() != 28) {
                        A0F[3] = "H3JynuiL4WZej1bO71t4iZ";
                        if (i5 != -1) {
                            if (c0540DnA6J.A0G(format.A0C)) {
                            }
                        }
                    } else {
                        String[] strArr2 = A0F;
                        strArr2[0] = "MC6ulih8quoQ3V99b3hEbBJ51J8qd52p";
                        strArr2[6] = "Ss9b1ZFAapck4qu7GxyznnEhXuh9ADD0";
                        if (i5 != -1) {
                            if (c0540DnA6J.A0G(format.A0C)) {
                            }
                        }
                    }
                    if (format.A05 == -1 || c0540DnA6J.A0F(format.A05)) {
                        requiresSecureDecryption = true;
                    }
                } else {
                    requiresSecureDecryption = true;
                }
                if (!requiresSecureDecryption) {
                    i2 = 3;
                }
                return i | 8 | i2;
            }
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass39
    public final C0540Dn A1E(InterfaceC0546Dt interfaceC0546Dt, Format format, boolean z) throws C0549Dw {
        C0540Dn c0540DnA73;
        if (A09(format.A0O) && (c0540DnA73 = interfaceC0546Dt.A73()) != null) {
            return c0540DnA73;
        }
        return super.A1E(interfaceC0546Dt, format, z);
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass39
    public final void A1H() throws A9 {
        try {
            this.A0D.ACx();
        } catch (BK e) {
            throw A9.A01(e, A0y());
        }
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass39
    public final void A1K(MediaCodec mediaCodec, MediaFormat mediaFormat) throws A9 {
        int i;
        int[] iArr;
        int i2;
        MediaFormat mediaFormat2 = this.A06;
        if (mediaFormat2 != null) {
            i = IO.A00(mediaFormat2.getString(A04(113, 4, 59)));
            mediaFormat = this.A06;
        } else {
            i = this.A04;
        }
        int integer = mediaFormat.getInteger(A04(71, 13, 107));
        int integer2 = mediaFormat.getInteger(A04(125, 11, 26));
        if (this.A09 && integer == 6 && (i2 = this.A00) < 6) {
            iArr = new int[i2];
            for (int i3 = 0; i3 < this.A00; i3++) {
                iArr[i3] = i3;
            }
        } else {
            iArr = null;
        }
        try {
            this.A0D.A44(i, integer, integer2, 0, iArr, this.A02, this.A03);
        } catch (BH e) {
            throw A9.A01(e, A0y());
        }
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass39
    public final void A1L(Format format) throws A9 {
        int i;
        super.A1L(format);
        this.A0C.A03(format);
        if (A04(62, 9, 49).equals(format.A0O)) {
            i = format.A0A;
        } else {
            i = 2;
        }
        this.A04 = i;
        this.A00 = format.A05;
        this.A02 = format.A06;
        this.A03 = format.A07;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass39
    public final void A1M(WZ wz) {
        if (this.A07 && !wz.A03()) {
            if (Math.abs(wz.A00 - this.A05) > 500000) {
                this.A05 = wz.A00;
            }
            this.A07 = false;
        }
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass39
    public final void A1N(C0540Dn c0540Dn, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) {
        this.A01 = A01(c0540Dn, format, A19());
        this.A09 = A08(c0540Dn.A02);
        this.A0A = c0540Dn.A04;
        MediaFormat mediaFormatA02 = A02(format, c0540Dn.A01 == null ? A04(62, 9, 49) : c0540Dn.A01, this.A01);
        mediaCodec.configure(mediaFormatA02, (Surface) null, mediaCrypto, 0);
        if (this.A0A) {
            this.A06 = mediaFormatA02;
            this.A06.setString(A04(113, 4, 59), format.A0O);
        } else {
            this.A06 = null;
        }
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass39
    public final void A1O(String str, long j, long j2) {
        this.A0C.A06(str, j, j2);
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass39
    public final boolean A1P(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws A9 {
        if (this.A0A && (i2 & 2) != 0) {
            mediaCodec.releaseOutputBuffer(i, false);
            return true;
        }
        if (z) {
            mediaCodec.releaseOutputBuffer(i, false);
            this.A0U.A08++;
            this.A0D.A7p();
            return true;
        }
        try {
            if (!this.A0D.A7m(byteBuffer, j3)) {
                return false;
            }
            mediaCodec.releaseOutputBuffer(i, false);
            this.A0U.A06++;
            return true;
        } catch (BI | BK e) {
            throw A9.A01(e, A0y());
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0532Df, com.facebook.ads.redexgen.X.InterfaceC1018Wn
    public final IM A6r() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.IM
    public final AU A78() {
        return this.A0D.A78();
    }

    @Override // com.facebook.ads.redexgen.X.IM
    public final long A7B() {
        if (A7Q() == 2) {
            A05();
        }
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0532Df, com.facebook.ads.redexgen.X.InterfaceC0465Ae
    public final void A7q(int i, Object obj) throws A9 {
        if (i != 2) {
            if (i != 3) {
                super.A7q(i, obj);
                return;
            } else {
                this.A0D.AEI((B0) obj);
                return;
            }
        }
        BL bl = this.A0D;
        if (A0F[7].charAt(17) == 'P') {
            throw new RuntimeException();
        }
        A0F[4] = "awvXiH99cLu1HaadjiPENScqQYAeI";
        bl.setVolume(((Float) obj).floatValue());
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass39, com.facebook.ads.redexgen.X.InterfaceC1018Wn
    public final boolean A8J() {
        return super.A8J() && this.A0D.A8J();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass39, com.facebook.ads.redexgen.X.InterfaceC1018Wn
    public final boolean A8U() {
        return this.A0D.A7v() || super.A8U();
    }

    @Override // com.facebook.ads.redexgen.X.IM
    public final AU AET(AU au) {
        return this.A0D.AET(au);
    }
}
