package androidx.core.os;

import android.os.Parcel;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
@Deprecated
public interface ParcelableCompatCreatorCallbacks<T> {
    T createFromParcel(Parcel parcel, ClassLoader classLoader);

    T[] newArray(int i);
}
