package com.facebook.ads.internal.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C0660Ih;
import com.facebook.ads.redexgen.X.ES;
import com.facebook.ads.redexgen.X.IV;
import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new ES();
    public final long A00;
    public final long A01;

    public TimeSignalCommand(long j, long j2) {
        this.A01 = j;
        this.A00 = j2;
    }

    public /* synthetic */ TimeSignalCommand(long j, long j2, ES es) {
        this(j, j2);
    }

    public static long A00(IV iv, long j) {
        long jA0E = iv.A0E();
        if ((128 & jA0E) == 0) {
            return C.TIME_UNSET;
        }
        long ptsTime = 1 & jA0E;
        return (((ptsTime << 32) | iv.A0M()) + j) & 8589934591L;
    }

    public static TimeSignalCommand A01(IV iv, long j, C0660Ih c0660Ih) {
        long jA00 = A00(iv, j);
        return new TimeSignalCommand(jA00, c0660Ih.A07(jA00));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A00);
    }
}
