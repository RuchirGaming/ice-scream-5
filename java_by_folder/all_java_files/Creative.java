package com.yandex.mobile.ads.video.models.ad;

import android.os.Parcel;
import android.os.Parcelable;
import com.yandex.mobile.ads.impl.kl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Creative implements Parcelable {
    public static final Parcelable.Creator<Creative> CREATOR = new Parcelable.Creator<Creative>() { // from class: com.yandex.mobile.ads.video.models.ad.Creative.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Creative[] newArray(int i) {
            return new Creative[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Creative createFromParcel(Parcel parcel) {
            return new Creative(parcel, (byte) 0);
        }
    };
    private final List<MediaFile> a;
    private final List<Icon> b;
    private final Map<String, List<String>> c;
    private final com.yandex.mobile.ads.video.models.ad.a d;
    private final String e;
    private SkipOffset f;
    private final String g;
    private int h;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* synthetic */ Creative(Parcel parcel, byte b) {
        this(parcel);
    }

    Creative(a aVar) {
        this.g = aVar.g;
        this.h = aVar.h;
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
    }

    private Creative(Parcel parcel) {
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new HashMap();
        this.g = parcel.readString();
        this.h = parcel.readInt();
        parcel.readTypedList(this.a, MediaFile.CREATOR);
        this.d = (com.yandex.mobile.ads.video.models.ad.a) parcel.readParcelable(com.yandex.mobile.ads.video.models.ad.a.class.getClassLoader());
        int i = parcel.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            this.c.put(parcel.readString(), parcel.readArrayList(getClass().getClassLoader()));
        }
        this.e = parcel.readString();
    }

    public String getId() {
        return this.g;
    }

    public int getDurationMillis() {
        return this.h;
    }

    public SkipOffset getSkipOffset() {
        return this.f;
    }

    public List<MediaFile> getMediaFiles() {
        return Collections.unmodifiableList(this.a);
    }

    public List<Icon> getIcons() {
        return Collections.unmodifiableList(this.b);
    }

    public String getClickThroughUrl() {
        return this.e;
    }

    public Map<String, List<String>> getTrackingEvents() {
        return Collections.unmodifiableMap(this.c);
    }

    final com.yandex.mobile.ads.video.models.ad.a a() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Creative creative = (Creative) obj;
        if (this.h != creative.h) {
            return false;
        }
        String str = this.e;
        if (str == null ? creative.e != null : !str.equals(creative.e)) {
            return false;
        }
        String str2 = this.g;
        if (str2 == null ? creative.g != null : !str2.equals(creative.g)) {
            return false;
        }
        List<MediaFile> list = this.a;
        if (list == null ? creative.a != null : !list.equals(creative.a)) {
            return false;
        }
        Map<String, List<String>> map = this.c;
        if (map == null ? creative.c != null : !map.equals(creative.c)) {
            return false;
        }
        com.yandex.mobile.ads.video.models.ad.a aVar = this.d;
        return aVar == null ? creative.d == null : aVar.equals(creative.d);
    }

    public int hashCode() {
        String str = this.g;
        int iHashCode = (((str != null ? str.hashCode() : 0) * 31) + this.h) * 31;
        List<MediaFile> list = this.a;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        Map<String, List<String>> map = this.c;
        int iHashCode3 = (iHashCode2 + (map != null ? map.hashCode() : 0)) * 31;
        String str2 = this.e;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        com.yandex.mobile.ads.video.models.ad.a aVar = this.d;
        return iHashCode4 + (aVar != null ? aVar.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.g);
        parcel.writeInt(this.h);
        parcel.writeTypedList(this.a);
        parcel.writeParcelable(this.d, i);
        parcel.writeInt(this.c.size());
        for (Map.Entry<String, List<String>> entry : this.c.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeList(entry.getValue());
        }
        parcel.writeString(this.e);
    }

    public static class a {
        private final List<MediaFile> a = new ArrayList();
        private final List<Icon> b = new ArrayList();
        private final Map<String, List<String>> c = new HashMap();
        private com.yandex.mobile.ads.video.models.ad.a d;
        private String e;
        private SkipOffset f;
        private String g;
        private int h;

        public final a a(String str) {
            this.g = str;
            return this;
        }

        public final a a(int i) {
            this.h = i;
            return this;
        }

        public final a a(Collection<MediaFile> collection) {
            this.a.addAll(kl.a(collection));
            return this;
        }

        public final a b(Collection<Icon> collection) {
            this.b.addAll(kl.a(collection));
            return this;
        }

        public final a a(Map<String, List<String>> map) {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    a(entry.getKey(), it.next());
                }
            }
            return this;
        }

        public final a a(com.yandex.mobile.ads.video.models.ad.a aVar) {
            this.d = aVar;
            return this;
        }

        public final a a(String str, String str2) {
            List<String> arrayList = this.c.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.c.put(str, arrayList);
            }
            arrayList.add(str2);
            return this;
        }

        public final a b(String str) {
            this.e = str;
            return this;
        }

        public final a a(SkipOffset skipOffset) {
            this.f = skipOffset;
            return this;
        }

        public final Creative a() {
            return new Creative(this);
        }
    }
}
