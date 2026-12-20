package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.Format;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class AK implements Parcelable.Creator<Format> {
    /* JADX INFO: Access modifiers changed from: private */
    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final Format createFromParcel(Parcel parcel) {
        return new Format(parcel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final Format[] newArray(int i) {
        return new Format[i];
    }
}
