package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.common.base.Ascii;
import java.io.File;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class UI extends C0647Hu {
    public static byte[] A00;
    public static final Pattern A01;
    public static final Pattern A02;
    public static final Pattern A03;

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 18);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A00 = new byte[]{120, 86, Ascii.SO, 75, 86, Ascii.GS, 0, Ascii.ETB, 39, 81, 87, 82, 80, 37, 87, 81, 37, Ascii.GS, 82, 80, 37, 87, 81, 37, Ascii.GS, 82, 80, 37, 87, Ascii.SI, 72, 37, 87, Ascii.FS, 1, Ascii.SYN, 93, 107, Ascii.GS, Ascii.ESC, Ascii.RS, Ascii.FS, 105, Ascii.ESC, Ascii.GS, 105, 81, Ascii.RS, Ascii.FS, 105, Ascii.ESC, Ascii.GS, 105, 81, Ascii.RS, Ascii.FS, 105, Ascii.ESC, 67, 7, 105, Ascii.ESC, 80, 77, 90, 17, 85, 35, 87, 111, 32, 34, 87, 37, 35, 87, 111, 32, 34, 87, 37, 35, 87, 111, 32, 34, 87, 37, 125, 56, 87, 37, 110, 115, 100, 47};
    }

    static {
        A07();
        A01 = Pattern.compile(A06(8, 29, 107), 32);
        A02 = Pattern.compile(A06(37, 29, 39), 32);
        A03 = Pattern.compile(A06(66, 30, 25), 32);
    }

    public UI(String str, long j, long j2, long j3, @Nullable File file) {
        super(str, j, j2, j3, file);
    }

    @Nullable
    public static UI A00(File file, C0651Hy c0651Hy) {
        String name = file.getName();
        if (!name.endsWith(A06(1, 7, 106))) {
            file = A05(file, c0651Hy);
            if (file == null) {
                return null;
            }
            name = file.getName();
        }
        Matcher matcher = A03.matcher(name);
        if (!matcher.matches()) {
            return null;
        }
        long length = file.length();
        int id = Integer.parseInt(matcher.group(1));
        String strA0C = c0651Hy.A0C(id);
        if (strA0C == null) {
            return null;
        }
        String key = matcher.group(2);
        long j = Long.parseLong(key);
        String key2 = matcher.group(3);
        return new UI(strA0C, j, length, Long.parseLong(key2), file);
    }

    public static UI A01(String str, long j) {
        return new UI(str, j, -1L, C.TIME_UNSET, null);
    }

    public static UI A02(String str, long j) {
        return new UI(str, j, -1L, C.TIME_UNSET, null);
    }

    public static UI A03(String str, long j, long j2) {
        return new UI(str, j, j2, C.TIME_UNSET, null);
    }

    public static File A04(File file, int i, long j, long j2) {
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        String strA06 = A06(0, 1, 68);
        sb.append(strA06);
        sb.append(j);
        sb.append(strA06);
        sb.append(j2);
        sb.append(A06(1, 7, 106));
        return new File(file, sb.toString());
    }

    @Nullable
    public static File A05(File file, C0651Hy c0651Hy) {
        String strGroup;
        String name = file.getName();
        Matcher matcher = A02.matcher(name);
        if (matcher.matches()) {
            strGroup = C0664Il.A0O(matcher.group(1));
            if (strGroup == null) {
                return null;
            }
        } else {
            matcher = A01.matcher(name);
            if (!matcher.matches()) {
                return null;
            }
            strGroup = matcher.group(1);
        }
        File fileA04 = A04(file.getParentFile(), c0651Hy.A08(strGroup), Long.parseLong(matcher.group(2)), Long.parseLong(matcher.group(3)));
        if (file.renameTo(fileA04)) {
            return fileA04;
        }
        return null;
    }

    public final UI A08(int i) {
        I6.A04(this.A05);
        long now = System.currentTimeMillis();
        return new UI(this.A04, this.A02, this.A01, now, A04(this.A03.getParentFile(), i, this.A02, now));
    }
}
