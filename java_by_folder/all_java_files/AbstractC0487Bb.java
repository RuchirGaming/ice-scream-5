package com.facebook.ads.redexgen.X;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public abstract class AbstractC0487Bb extends WX<C0486Ba, BX, GM> implements InterfaceC0981Uz {
    public static byte[] A01;
    public final String A00;

    static {
        A0J();
    }

    public static String A0I(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 125);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0J() {
        A01 = new byte[]{63, 88, 79, 98, 90, 79, 77, 94, 79, 78, 10, 78, 79, 77, 89, 78, 79, 10, 79, 92, 92, 89, 92};
    }

    public abstract GL A0b(byte[] bArr, int i, boolean z) throws GM;

    public AbstractC0487Bb(String str) {
        super(new C0486Ba[2], new BX[2]);
        this.A00 = str;
        A0Y(1024);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.WX
    /* JADX INFO: renamed from: A0E, reason: merged with bridge method [inline-methods] */
    public final GM A0W(C0486Ba c0486Ba, BX bx, boolean z) {
        try {
            ByteBuffer byteBuffer = c0486Ba.A01;
            bx.A09(((WZ) c0486Ba).A00, A0b(byteBuffer.array(), byteBuffer.limit(), z), c0486Ba.A00);
            bx.A01(Integer.MIN_VALUE);
            return null;
        } catch (GM e) {
            return e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.WX
    /* JADX INFO: renamed from: A0F, reason: merged with bridge method [inline-methods] */
    public final GM A0X(Throwable th) {
        return new GM(A0I(0, 23, 109), th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.WX
    /* JADX INFO: renamed from: A0G, reason: merged with bridge method [inline-methods] */
    public final C0486Ba A0T() {
        return new C0486Ba();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.WX
    /* JADX INFO: renamed from: A0H, reason: merged with bridge method [inline-methods] */
    public final BX A0V() {
        return new BX(this) { // from class: com.facebook.ads.redexgen.X.2x
            public final AbstractC0487Bb A00;

            {
                this.A00 = this;
            }

            @Override // com.facebook.ads.redexgen.X.BX
            public final void A08() {
                this.A00.A0a(this);
            }
        };
    }

    @Override // com.facebook.ads.redexgen.X.WX
    /* JADX INFO: renamed from: A0c, reason: merged with bridge method [inline-methods] */
    public final void A0a(BX bx) {
        super.A0a(bx);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0981Uz
    public final void AEU(long j) {
    }
}
