package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0650Hx {
    public static byte[] A05;
    public static String[] A06 = {"MBceJWRKAgeQJNY3ZRBdRhYJgpL3jkFQ", "518xlpwWcjlWASul8lHAahT8PqQVPF3u", "9RLjFZMlaqPSYVxgrCr3N29CAF4vaCFh", "Nd9PnywG3g8LluWsmNbg8PXBjZKSlX8G", "s", "C1TdeuC5gtnvKYkq95Rq", "MkXsOhuicHq9DXlwRCZefot2VxsvXJH1", "VJm3srbtmlXEw3gKHWc"};
    public boolean A01;
    public final int A02;
    public final String A03;
    public UK A00 = UK.A04;
    public final TreeSet<UI> A04 = new TreeSet<>();

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 28);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A05 = new byte[]{70, 0, 7, Ascii.SI, 10, 3, 2, 72, 58, 110, 117, 58, 0, 55, 60, 51, 63, 59, 60, 53, 114, 61, 52, 114};
    }

    static {
        A02();
    }

    public C0650Hx(int i, String str) {
        this.A02 = i;
        this.A03 = str;
    }

    public static C0650Hx A00(int id, DataInputStream dataInputStream) throws IOException {
        C0650Hx c0650Hx = new C0650Hx(dataInputStream.readInt(), dataInputStream.readUTF());
        if (id < 2) {
            long j = dataInputStream.readLong();
            I2 mutations = new I2();
            I1.A05(mutations, j);
            c0650Hx.A0F(mutations);
        } else {
            UK ukA00 = UK.A00(dataInputStream);
            if (A06[4].length() == 13) {
                throw new RuntimeException();
            }
            A06[1] = "w2ExrNvXNhLYBLEt12rGyqcfRXmaXRhw";
            c0650Hx.A00 = ukA00;
        }
        return c0650Hx;
    }

    public final int A03(int result) {
        int iHashCode = (this.A02 * 31) + this.A03.hashCode();
        if (result < 2) {
            long jA00 = I1.A00(this.A00);
            return (iHashCode * 31) + ((int) ((jA00 >>> 32) ^ jA00));
        }
        return (iHashCode * 31) + this.A00.hashCode();
    }

    public final long A04(long queryEndPosition, long currentEndPosition) {
        UI uiA06 = A06(queryEndPosition);
        if (uiA06.A01()) {
            long j = -Math.min(uiA06.A02() ? Long.MAX_VALUE : uiA06.A01, currentEndPosition);
            if (A06[3].charAt(14) != 'W') {
                throw new RuntimeException();
            }
            String[] strArr = A06;
            strArr[7] = "ZNj15xTvoSD0UBJTiXr";
            strArr[5] = "u99g5dbJfvVcRXaISwTW";
            return j;
        }
        long j2 = queryEndPosition + currentEndPosition;
        long jMax = uiA06.A02 + uiA06.A01;
        if (jMax < j2) {
            for (UI ui : this.A04.tailSet(uiA06, false)) {
                if (ui.A02 > jMax) {
                    break;
                }
                jMax = Math.max(jMax, ui.A02 + ui.A01);
                if (jMax >= j2) {
                    break;
                }
            }
        }
        return Math.min(jMax - queryEndPosition, currentEndPosition);
    }

    public final I0 A05() {
        return this.A00;
    }

    public final UI A06(long j) {
        UI uiA01 = UI.A01(this.A03, j);
        UI uiFloor = this.A04.floor(uiA01);
        if (uiFloor != null && uiFloor.A02 + uiFloor.A01 > j) {
            return uiFloor;
        }
        UI uiCeiling = this.A04.ceiling(uiA01);
        if (uiCeiling == null) {
            return UI.A02(this.A03, j);
        }
        return UI.A03(this.A03, j, uiCeiling.A02 - j);
    }

    public final UI A07(UI ui) throws C0641Ho {
        I6.A04(this.A04.remove(ui));
        UI uiA08 = ui.A08(this.A02);
        if (ui.A03.renameTo(uiA08.A03)) {
            this.A04.add(uiA08);
            return uiA08;
        }
        throw new C0641Ho(A01(12, 12, 78) + ui.A03 + A01(8, 4, 6) + uiA08.A03 + A01(0, 8, 122));
    }

    public final TreeSet<UI> A08() {
        return this.A04;
    }

    public final void A09(UI ui) {
        this.A04.add(ui);
    }

    public final void A0A(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeInt(this.A02);
        dataOutputStream.writeUTF(this.A03);
        this.A00.A09(dataOutputStream);
    }

    public final void A0B(boolean z) {
        this.A01 = z;
    }

    public final boolean A0C() {
        return this.A04.isEmpty();
    }

    public final boolean A0D() {
        return this.A01;
    }

    public final boolean A0E(C0647Hu c0647Hu) {
        if (this.A04.remove(c0647Hu)) {
            c0647Hu.A03.delete();
            return true;
        }
        return false;
    }

    public final boolean A0F(I2 i2) {
        UK uk = this.A00;
        this.A00 = this.A00.A08(i2);
        return !this.A00.equals(uk);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0650Hx c0650Hx = (C0650Hx) obj;
        if (this.A02 == c0650Hx.A02 && this.A03.equals(c0650Hx.A03)) {
            TreeSet<UI> treeSet = this.A04;
            if (A06[4].length() == 13) {
                throw new RuntimeException();
            }
            A06[4] = "qw9AeUbTiw";
            if (treeSet.equals(c0650Hx.A04) && this.A00.equals(c0650Hx.A00)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (A03(Integer.MAX_VALUE) * 31) + this.A04.hashCode();
    }
}
