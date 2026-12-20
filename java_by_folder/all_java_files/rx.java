package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class rx implements Parcelable {
    public static final Parcelable.Creator<rx> CREATOR = new Parcelable.Creator<rx>() { // from class: com.yandex.mobile.ads.impl.rx.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ rx[] newArray(int i) {
            return new rx[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ rx createFromParcel(Parcel parcel) {
            return new rx(parcel);
        }
    };
    private final a[] a;

    public interface a extends Parcelable {

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rx$a$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static le $default$a(a aVar) {
                return null;
            }

            public static byte[] $default$b(a aVar) {
                return null;
            }
        }

        le a();

        byte[] b();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public rx(a... aVarArr) {
        this.a = aVarArr;
    }

    public rx(List<? extends a> list) {
        a[] aVarArr = new a[list.size()];
        this.a = aVarArr;
        list.toArray(aVarArr);
    }

    rx(Parcel parcel) {
        this.a = new a[parcel.readInt()];
        int i = 0;
        while (true) {
            a[] aVarArr = this.a;
            if (i >= aVarArr.length) {
                return;
            }
            aVarArr[i] = (a) parcel.readParcelable(a.class.getClassLoader());
            i++;
        }
    }

    public final int a() {
        return this.a.length;
    }

    public final a a(int i) {
        return this.a[i];
    }

    public final rx a(rx rxVar) {
        return rxVar == null ? this : a(rxVar.a);
    }

    public final rx a(a... aVarArr) {
        return aVarArr.length == 0 ? this : new rx((a[]) yw.a((Object[]) this.a, (Object[]) aVarArr));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((rx) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return "entries=" + Arrays.toString(this.a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.length);
        for (a aVar : this.a) {
            parcel.writeParcelable(aVar, 0);
        }
    }
}
