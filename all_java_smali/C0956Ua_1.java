package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ua, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0956Ua implements HR {
    public static byte[] A05;
    public static String[] A06 = {"l2rBvT9KAEY6yl2SIp", "0cRN39km0cT", "q9WvQr", "pX7zul93kCJ6F7tIXqRnEpKrjeNmhaPh", "ddKujtHDPllkfb3cyYepVcXFvJyDikdo", "gNoa3Z", "AdKzyhJyCrP", "aoyUT4m5l2MLf3LhSWprSpj54sdxW1uC"};
    public long A00;
    public Uri A01;
    public RandomAccessFile A02;
    public boolean A03;

    @Nullable
    public final InterfaceC0639Hm<? super C0956Ua> A04;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 31);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{37};
    }

    static {
        A01();
    }

    public C0956Ua() {
        this(null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Hm != com.facebook.ads.internal.exoplayer2.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.upstream.FileDataSource> */
    public C0956Ua(@Nullable InterfaceC0639Hm<? super C0956Ua> interfaceC0639Hm) {
        this.A04 = interfaceC0639Hm;
    }

    @Override // com.facebook.ads.redexgen.X.HR
    public final Uri A7d() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.HR
    public final long ACf(HV hv) throws HY {
        try {
            this.A01 = hv.A04;
            this.A02 = new RandomAccessFile(hv.A04.getPath(), A00(0, 1, 72));
            this.A02.seek(hv.A03);
            this.A00 = hv.A02 == -1 ? this.A02.length() - hv.A03 : hv.A02;
            if (this.A00 >= 0) {
                this.A03 = true;
                InterfaceC0639Hm<? super C0956Ua> interfaceC0639Hm = this.A04;
                if (interfaceC0639Hm != null) {
                    interfaceC0639Hm.ACK(this, hv);
                }
                long j = this.A00;
                if (A06[0].length() != 18) {
                    throw new RuntimeException();
                }
                String[] strArr = A06;
                strArr[7] = "qz0up6ppIELboyns2CZBgMvSr8RDOOhA";
                strArr[3] = "iQKzkqELqDYakLKWZdfSUnFo9DHl6nVv";
                return j;
            }
            throw new EOFException();
        } catch (IOException e) {
            throw new HY(e);
        }
    }

    @Override // com.facebook.ads.redexgen.X.HR
    public final void close() throws HY {
        this.A01 = null;
        try {
            try {
                if (this.A02 != null) {
                    this.A02.close();
                }
                this.A02 = null;
                if (this.A03) {
                    this.A03 = false;
                    InterfaceC0639Hm<? super C0956Ua> interfaceC0639Hm = this.A04;
                    if (interfaceC0639Hm != null) {
                        interfaceC0639Hm.ACJ(this);
                    }
                }
            } catch (IOException e) {
                throw new HY(e);
            }
        } catch (Throwable th) {
            this.A02 = null;
            if (this.A03) {
                this.A03 = false;
                InterfaceC0639Hm<? super C0956Ua> interfaceC0639Hm2 = this.A04;
                if (interfaceC0639Hm2 != null) {
                    interfaceC0639Hm2.ACJ(this);
                }
            }
            throw th;
        }
    }

    @Override // com.facebook.ads.redexgen.X.HR
    public final int read(byte[] bArr, int i, int i2) throws HY {
        if (i2 == 0) {
            return 0;
        }
        long j = this.A00;
        if (j == 0) {
            return -1;
        }
        try {
            int i3 = this.A02.read(bArr, i, (int) Math.min(j, i2));
            if (i3 > 0) {
                this.A00 -= (long) i3;
                InterfaceC0639Hm<? super C0956Ua> interfaceC0639Hm = this.A04;
                if (interfaceC0639Hm != null) {
                    interfaceC0639Hm.AA4(this, i3);
                }
            }
            return i3;
        } catch (IOException e) {
            throw new HY(e);
        }
    }
}
