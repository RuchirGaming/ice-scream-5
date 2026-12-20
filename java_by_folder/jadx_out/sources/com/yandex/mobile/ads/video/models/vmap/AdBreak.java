package com.yandex.mobile.ads.video.models.vmap;

import android.os.Parcel;
import android.os.Parcelable;
import com.yandex.mobile.ads.impl.avf;
import com.yandex.mobile.ads.video.models.common.Extension;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class AdBreak implements Parcelable {
    public static final Parcelable.Creator<AdBreak> CREATOR = new Parcelable.Creator<AdBreak>() { // from class: com.yandex.mobile.ads.video.models.vmap.AdBreak.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ AdBreak[] newArray(int i) {
            return new AdBreak[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AdBreak createFromParcel(Parcel parcel) {
            return new AdBreak(parcel);
        }
    };
    private final AdSource a;
    private final String b;
    private final Long c;
    private final TimeOffset d;
    private final List<String> e;
    private final List<Extension> f;
    private final Map<String, List<String>> g;
    private avf h;

    public static final class BreakId {
        public static final String INPAGE = "inpage";
        public static final String MIDROLL = "midroll";
        public static final String PAUSEROLL = "pauseroll";
        public static final String POSTROLL = "postroll";
        public static final String PREROLL = "preroll";
    }

    public static final class BreakType {
        public static final String DISPLAY = "display";
        public static final String LINEAR = "linear";
        public static final String NONLINEAR = "nonlinear";
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    AdBreak(AdSource adSource, String str, Long l, TimeOffset timeOffset, List<String> list, List<Extension> list2, Map<String, List<String>> map) {
        this.a = adSource;
        this.b = str;
        this.e = list;
        this.c = l;
        this.d = timeOffset;
        this.f = list2;
        this.g = map;
    }

    public final String getBreakId() {
        return this.b;
    }

    public final Long getRepeatAfterMillis() {
        return this.c;
    }

    public final TimeOffset getTimeOffset() {
        return this.d;
    }

    public final List<String> getBreakTypes() {
        return this.e;
    }

    public final List<Extension> getExtensions() {
        return this.f;
    }

    public final AdSource getAdSource() {
        return this.a;
    }

    public final Map<String, List<String>> getTrackingEvents() {
        return this.g;
    }

    final void a(avf avfVar) {
        this.h = avfVar;
    }

    final avf a() {
        return this.h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeString(this.b);
        parcel.writeValue(this.c);
        parcel.writeParcelable(this.d, i);
        parcel.writeStringList(this.e);
        parcel.writeTypedList(this.f);
        parcel.writeParcelable(this.h, i);
        parcel.writeInt(this.g.size());
        for (Map.Entry<String, List<String>> entry : this.g.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeStringList(entry.getValue());
        }
    }

    protected AdBreak(Parcel parcel) {
        this.a = (AdSource) parcel.readParcelable(AdSource.class.getClassLoader());
        this.b = parcel.readString();
        this.c = (Long) parcel.readValue(Long.class.getClassLoader());
        this.d = (TimeOffset) parcel.readParcelable(TimeOffset.class.getClassLoader());
        this.e = parcel.createStringArrayList();
        this.f = parcel.createTypedArrayList(Extension.CREATOR);
        this.h = (avf) parcel.readParcelable(avf.class.getClassLoader());
        this.g = new HashMap();
        int i = parcel.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            this.g.put(parcel.readString(), parcel.createStringArrayList());
        }
    }
}
