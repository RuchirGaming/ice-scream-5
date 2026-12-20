package com.yandex.mobile.ads.video.models.ad;

import android.os.Parcel;
import android.os.Parcelable;
import com.yandex.mobile.ads.impl.ev;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: com.yandex.mobile.ads.video.models.ad.a.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ a[] newArray(int i) {
            return new a[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ a createFromParcel(Parcel parcel) {
            return new a(parcel, (byte) 0);
        }
    };
    private final ev a;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* synthetic */ a(Parcel parcel, byte b) {
        this(parcel);
    }

    private a(Parcel parcel) {
        this.a = (ev) parcel.readParcelable(ev.class.getClassLoader());
    }

    public a(C0210a c0210a) {
        this.a = c0210a.a;
    }

    public final ev a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((a) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.video.models.ad.a$a, reason: collision with other inner class name */
    public static class C0210a {
        private ev a;

        public final void a(ev evVar) {
            this.a = evVar;
        }
    }
}
