package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class ER {
    public static String[] A0B = {"s27kRN", "abG5pKADna", "w2jztrB", "I7geUVX8H5XW4NGFgS7QGYJa3", "W37aGUNVZO5G", "W3qhVhIXcY", "2nbP2bKsNJFzfOABHc993I7Qj", "6HcftuEFFeXx4hy"};
    public final int A00;
    public final int A01;
    public final int A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final List<EQ> A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;

    public ER(long j, boolean z, boolean z2, boolean z3, List<EQ> list, long j2, boolean z4, long j3, int i, int i2, int i3) {
        this.A04 = j;
        this.A0A = z;
        this.A08 = z2;
        this.A09 = z3;
        this.A06 = Collections.unmodifiableList(list);
        this.A05 = j2;
        this.A07 = z4;
        this.A03 = j3;
        this.A02 = i;
        this.A00 = i2;
        this.A01 = i3;
    }

    public ER(Parcel parcel) {
        this.A04 = parcel.readLong();
        this.A0A = parcel.readByte() == 1;
        this.A08 = parcel.readByte() == 1;
        this.A09 = parcel.readByte() == 1;
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(EQ.A00(parcel));
        }
        this.A06 = Collections.unmodifiableList(arrayList);
        this.A05 = parcel.readLong();
        this.A07 = parcel.readByte() == 1;
        this.A03 = parcel.readLong();
        this.A02 = parcel.readInt();
        this.A00 = parcel.readInt();
        this.A01 = parcel.readInt();
    }

    public static ER A00(Parcel parcel) {
        return new ER(parcel);
    }

    public static ER A02(IV iv) {
        long jA0M = iv.A0M();
        boolean autoReturn = (iv.A0E() & 128) != 0;
        boolean z = false;
        boolean z2 = false;
        long jA0M2 = C.TIME_UNSET;
        ArrayList arrayList = new ArrayList();
        int iA0I = 0;
        int headerByte = 0;
        int iA0E = 0;
        boolean z3 = false;
        long j = C.TIME_UNSET;
        if (!autoReturn) {
            int iA0E2 = iv.A0E();
            if (A0B[2].length() != 7) {
                throw new RuntimeException();
            }
            A0B[6] = "oYMFgXMCdR9ldlOsYeO";
            z = (iA0E2 & 128) != 0;
            z2 = (iA0E2 & 64) != 0;
            boolean z4 = (iA0E2 & 32) != 0;
            if (z2) {
                jA0M2 = iv.A0M();
            }
            if (!z2) {
                int iA0E3 = iv.A0E();
                arrayList = new ArrayList(iA0E3);
                for (int i = 0; i < iA0E3; i++) {
                    arrayList.add(new EQ(iv.A0E(), iv.A0M(), null));
                }
            }
            if (z4) {
                int componentCount = iv.A0E();
                long j2 = componentCount;
                z3 = (128 & j2) != 0;
                long breakDuration90khz = ((1 & j2) << 32) | iv.A0M();
                j = (1000 * breakDuration90khz) / 90;
            }
            iA0I = iv.A0I();
            headerByte = iv.A0E();
            iA0E = iv.A0E();
        }
        return new ER(jA0M, autoReturn, z, z2, arrayList, jA0M2, z3, j, iA0I, headerByte, iA0E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04(Parcel parcel) {
        parcel.writeLong(this.A04);
        parcel.writeByte(this.A0A ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A08 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A09 ? (byte) 1 : (byte) 0);
        int size = this.A06.size();
        parcel.writeInt(size);
        for (int i = 0; i < size; i++) {
            this.A06.get(i).A02(parcel);
        }
        parcel.writeLong(this.A05);
        parcel.writeByte(this.A07 ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.A03);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
    }
}
