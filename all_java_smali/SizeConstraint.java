package com.yandex.mobile.ads.nativeads.template;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class SizeConstraint implements Parcelable {
    public static final Parcelable.Creator<SizeConstraint> CREATOR = new Parcelable.Creator<SizeConstraint>() { // from class: com.yandex.mobile.ads.nativeads.template.SizeConstraint.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ SizeConstraint[] newArray(int i) {
            return new SizeConstraint[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SizeConstraint createFromParcel(Parcel parcel) {
            return new SizeConstraint(parcel);
        }
    };
    private final float a;
    private final SizeConstraintType b;

    public enum SizeConstraintType {
        FIXED,
        FIXED_RATIO,
        PREFERRED_RATIO
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public SizeConstraint(SizeConstraintType sizeConstraintType, float f) {
        this.b = sizeConstraintType;
        this.a = f;
    }

    public final float getValue() {
        return this.a;
    }

    public final SizeConstraintType getSizeConstraintType() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            SizeConstraint sizeConstraint = (SizeConstraint) obj;
            if (Float.compare(sizeConstraint.a, this.a) == 0 && this.b == sizeConstraint.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        float f = this.a;
        int iFloatToIntBits = (f != 0.0f ? Float.floatToIntBits(f) : 0) * 31;
        SizeConstraintType sizeConstraintType = this.b;
        return iFloatToIntBits + (sizeConstraintType != null ? sizeConstraintType.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.a);
        SizeConstraintType sizeConstraintType = this.b;
        parcel.writeInt(sizeConstraintType == null ? -1 : sizeConstraintType.ordinal());
    }

    protected SizeConstraint(Parcel parcel) {
        this.a = parcel.readFloat();
        int i = parcel.readInt();
        this.b = i == -1 ? null : SizeConstraintType.values()[i];
    }
}
