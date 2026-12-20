package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.accessibility.CaptioningManager;
import java.util.Locale;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class vx implements Parcelable {

    @Deprecated
    public static final vx A;
    public static final Parcelable.Creator<vx> CREATOR;
    public static final vx z;
    public final String B;
    public final String C;
    public final int D;
    public final boolean E;
    public final int F;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static class a {
        String a;
        String b;
        int c;
        boolean d;
        int e;

        public a(Context context) {
            this();
            a(context);
        }

        @Deprecated
        public a() {
            this.a = null;
            this.b = null;
            this.c = 0;
            this.d = false;
            this.e = 0;
        }

        public a a(Context context) {
            CaptioningManager captioningManager;
            if (yw.a >= 19 && ((yw.a >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled())) {
                this.c = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale != null) {
                    this.b = yw.a(locale);
                }
            }
            return this;
        }

        public vx b() {
            return new vx(this.a, this.b, this.c, this.d, this.e);
        }
    }

    static {
        vx vxVarB = new a().b();
        z = vxVarB;
        A = vxVarB;
        CREATOR = new Parcelable.Creator<vx>() { // from class: com.yandex.mobile.ads.impl.vx.1
            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ vx[] newArray(int i) {
                return new vx[i];
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ vx createFromParcel(Parcel parcel) {
                return new vx(parcel);
            }
        };
    }

    vx(String str, String str2, int i, boolean z2, int i2) {
        this.B = yw.b(str);
        this.C = yw.b(str2);
        this.D = i;
        this.E = z2;
        this.F = i2;
    }

    vx(Parcel parcel) {
        this.B = parcel.readString();
        this.C = parcel.readString();
        this.D = parcel.readInt();
        this.E = yw.a(parcel);
        this.F = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            vx vxVar = (vx) obj;
            if (TextUtils.equals(this.B, vxVar.B) && TextUtils.equals(this.C, vxVar.C) && this.D == vxVar.D && this.E == vxVar.E && this.F == vxVar.F) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.B;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.C;
        return ((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.D) * 31) + (this.E ? 1 : 0)) * 31) + this.F;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.B);
        parcel.writeString(this.C);
        parcel.writeInt(this.D);
        yw.a(parcel, this.E);
        parcel.writeInt(this.F);
    }
}
