package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.Format;
import com.facebook.ads.internal.exoplayer2.trackselection.DefaultTrackSelector$Parameters;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class H4 implements Comparable<H4> {
    public static String[] A07 = {"UOhnAWHUvWrKh39blc2", "rJoZ4rjs3", "mwxErCj8CFXQtRdeT7I", "OMBsSVN1m", "xKR0iM7hb", "rY23JmNnbt4", "7JhRM9", "FTdecT"};
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final DefaultTrackSelector$Parameters A06;

    public H4(Format format, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters, int i) {
        this.A06 = defaultTrackSelector$Parameters;
        this.A05 = B6.A0H(i, false) ? 1 : 0;
        this.A03 = B6.A0K(format, defaultTrackSelector$Parameters.A07) ? 1 : 0;
        this.A02 = (format.A0D & 1) != 0 ? 1 : 0;
        this.A01 = format.A05;
        this.A04 = format.A0C;
        this.A00 = format.A04;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(H4 h4) {
        int i = this.A05;
        int i2 = h4.A05;
        if (i != i2) {
            return B6.A01(i, i2);
        }
        int i3 = this.A03;
        int i4 = h4.A03;
        if (i3 != i4) {
            return B6.A01(i3, i4);
        }
        int i5 = this.A02;
        int i6 = h4.A02;
        if (i5 != i6) {
            return B6.A01(i5, i6);
        }
        if (this.A06.A0D) {
            return B6.A01(h4.A00, this.A00);
        }
        int i7 = this.A05 != 1 ? -1 : 1;
        int i8 = this.A01;
        int i9 = h4.A01;
        String[] strArr = A07;
        if (strArr[6].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        A07[3] = "q1nzmC2W0";
        if (i8 != i9) {
            return B6.A01(i8, i9) * i7;
        }
        int i10 = this.A04;
        int i11 = h4.A04;
        return i10 != i11 ? B6.A01(i10, i11) * i7 : B6.A01(this.A00, h4.A00) * i7;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        H4 h4 = (H4) obj;
        if (this.A05 == h4.A05 && this.A03 == h4.A03 && this.A02 == h4.A02 && this.A01 == h4.A01 && this.A04 == h4.A04) {
            int i = this.A00;
            if (A07[5].length() != 11) {
                throw new RuntimeException();
            }
            String[] strArr = A07;
            strArr[0] = "5gFFNpUtyAKNtlVcilC";
            strArr[2] = "oFDw9vE2Y7jHYxyqfLD";
            if (i == h4.A00) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = ((this.A05 * 31) + this.A03) * 31;
        int result = this.A02;
        int i2 = (((i + result) * 31) + this.A01) * 31;
        int result2 = this.A04;
        return ((i2 + result2) * 31) + this.A00;
    }
}
