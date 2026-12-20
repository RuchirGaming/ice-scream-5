package com.fyber.inneractive.sdk.player.c.f;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: com.fyber.inneractive.sdk.player.c.f.a.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ a[] newArray(int i) {
            return new a[0];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }
    };
    public final InterfaceC0107a[] a;

    /* JADX INFO: renamed from: com.fyber.inneractive.sdk.player.c.f.a$a, reason: collision with other inner class name */
    public interface InterfaceC0107a extends Parcelable {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public a(List<? extends InterfaceC0107a> list) {
        InterfaceC0107a[] interfaceC0107aArr = new InterfaceC0107a[list.size()];
        this.a = interfaceC0107aArr;
        list.toArray(interfaceC0107aArr);
    }

    a(Parcel parcel) {
        this.a = new InterfaceC0107a[parcel.readInt()];
        int i = 0;
        while (true) {
            InterfaceC0107a[] interfaceC0107aArr = this.a;
            if (i >= interfaceC0107aArr.length) {
                return;
            }
            interfaceC0107aArr[i] = (InterfaceC0107a) parcel.readParcelable(InterfaceC0107a.class.getClassLoader());
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((a) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.length);
        for (InterfaceC0107a interfaceC0107a : this.a) {
            parcel.writeParcelable(interfaceC0107a, 0);
        }
    }
}
