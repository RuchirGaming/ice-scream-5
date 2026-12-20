package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aa<T> implements Parcelable {
    private final int A;
    private final int B;
    private final int C;
    private final int D;
    private final int E;
    private final com.yandex.mobile.ads.b c;
    private final String d;
    private final String e;
    private final String f;
    private final ar g;
    private final List<String> h;
    private final List<String> i;
    private final List<String> j;
    private ev k;
    private final List<Long> l;
    private final List<Integer> m;
    private final String n;
    private final String o;
    private final String p;
    private final bt q;
    private final String r;
    private final bu s;
    private final by t;
    private final T u;
    private final boolean v;
    private final boolean w;
    private final boolean x;
    private final boolean y;
    private final int z;
    public static final Integer a = 100;
    private static final Integer b = 1000;
    public static final Parcelable.Creator<aa> CREATOR = new Parcelable.Creator<aa>() { // from class: com.yandex.mobile.ads.impl.aa.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ aa[] newArray(int i) {
            return new aa[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ aa createFromParcel(Parcel parcel) {
            return new aa(parcel);
        }
    };

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* synthetic */ aa(a aVar, byte b2) {
        this(aVar);
    }

    private aa(a<T> aVar) {
        this.c = ((a) aVar).a;
        this.f = ((a) aVar).d;
        this.d = ((a) aVar).b;
        this.e = ((a) aVar).c;
        this.D = ((a) aVar).t;
        this.E = ((a) aVar).u;
        this.g = new ar(this.D, this.E, ((a) aVar).f != null ? ((a) aVar).f : ar.a.FIXED);
        this.h = ((a) aVar).g;
        this.i = ((a) aVar).h;
        this.j = ((a) aVar).i;
        this.l = ((a) aVar).k;
        this.m = ((a) aVar).l;
        this.k = ((a) aVar).j;
        this.z = ((a) aVar).v;
        this.A = ((a) aVar).w;
        this.B = ((a) aVar).x;
        this.C = ((a) aVar).y;
        this.n = ((a) aVar).q;
        this.o = ((a) aVar).m;
        this.p = ((a) aVar).r;
        this.q = ((a) aVar).e;
        this.r = ((a) aVar).s;
        this.u = (T) ((a) aVar).p;
        this.s = ((a) aVar).n;
        this.t = ((a) aVar).o;
        this.v = ((a) aVar).z;
        this.w = ((a) aVar).A;
        this.x = ((a) aVar).B;
        this.y = ((a) aVar).C;
    }

    public final com.yandex.mobile.ads.b a() {
        return this.c;
    }

    public final String b() {
        return this.d;
    }

    public final String c() {
        return this.e;
    }

    public final String d() {
        return this.f;
    }

    public final ar e() {
        return this.g;
    }

    public final List<String> f() {
        return this.h;
    }

    public final List<String> g() {
        return this.i;
    }

    public final List<String> h() {
        return this.j;
    }

    public final ev i() {
        return this.k;
    }

    public final List<Long> j() {
        return this.l;
    }

    public final List<Integer> k() {
        return this.m;
    }

    public final String l() {
        return this.n;
    }

    public final String m() {
        return this.o;
    }

    public final String n() {
        return this.p;
    }

    public final bt o() {
        return this.q;
    }

    public final String p() {
        return this.r;
    }

    public final bu q() {
        return this.s;
    }

    public final by r() {
        return this.t;
    }

    public final T s() {
        return this.u;
    }

    public final int t() {
        return this.D;
    }

    public final int u() {
        return this.E;
    }

    public final int v() {
        return this.A;
    }

    public final int w() {
        return this.z;
    }

    public final int x() {
        return this.A * b.intValue();
    }

    public final int y() {
        return this.B * b.intValue();
    }

    public final boolean z() {
        return this.E == 0;
    }

    public final int a(Context context) {
        return fo.a(context, this.D);
    }

    public final int b(Context context) {
        return fo.a(context, this.E);
    }

    public final boolean A() {
        return this.A > 0;
    }

    public final boolean B() {
        return this.v;
    }

    public final boolean C() {
        return this.w;
    }

    public final boolean D() {
        return this.x;
    }

    public final boolean E() {
        return this.y;
    }

    public static class a<T> {
        private boolean A;
        private boolean B;
        private boolean C;
        private com.yandex.mobile.ads.b a;
        private String b;
        private String c;
        private String d;
        private bt e;
        private ar.a f;
        private List<String> g;
        private List<String> h;
        private List<String> i;
        private ev j;
        private List<Long> k;
        private List<Integer> l;
        private String m;
        private bu n;
        private by o;
        private T p;
        private String q;
        private String r;
        private String s;
        private int t;
        private int u;
        private int v;
        private int w;
        private int x;
        private int y;
        private boolean z;

        public final a<T> a(com.yandex.mobile.ads.b bVar) {
            this.a = bVar;
            return this;
        }

        public final a<T> a(String str) {
            this.b = str;
            return this;
        }

        public final a<T> b(String str) {
            this.c = str;
            return this;
        }

        public final a<T> c(String str) {
            this.d = str;
            return this;
        }

        public final a<T> a(int i) {
            this.t = i;
            return this;
        }

        public final a<T> b(int i) {
            this.u = i;
            return this;
        }

        public final a<T> a(ar.a aVar) {
            this.f = aVar;
            return this;
        }

        public final a<T> a(List<String> list) {
            this.g = list;
            return this;
        }

        public final a<T> b(List<String> list) {
            this.h = list;
            return this;
        }

        public final a<T> c(List<String> list) {
            this.i = list;
            return this;
        }

        public final a<T> a(ev evVar) {
            this.j = evVar;
            return this;
        }

        public final a<T> d(List<Long> list) {
            this.k = list;
            return this;
        }

        public final a<T> e(List<Integer> list) {
            this.l = list;
            return this;
        }

        public final a<T> c(int i) {
            this.w = i;
            return this;
        }

        public final a<T> d(int i) {
            this.x = i;
            return this;
        }

        public final a<T> e(int i) {
            this.y = i;
            return this;
        }

        public final a<T> f(int i) {
            this.v = i;
            return this;
        }

        public final a<T> d(String str) {
            this.m = str;
            return this;
        }

        public final a<T> a(bu buVar) {
            this.n = buVar;
            return this;
        }

        public final a<T> a(T t) {
            this.p = t;
            return this;
        }

        public final a<T> a(by byVar) {
            this.o = byVar;
            return this;
        }

        public final a<T> a(boolean z) {
            this.A = z;
            return this;
        }

        public final a<T> b(boolean z) {
            this.B = z;
            return this;
        }

        public final a<T> e(String str) {
            this.q = str;
            return this;
        }

        public final a<T> f(String str) {
            this.r = str;
            return this;
        }

        public final a<T> a(bt btVar) {
            this.e = btVar;
            return this;
        }

        public final a<T> g(String str) {
            this.s = str;
            return this;
        }

        public final a<T> c(boolean z) {
            this.C = z;
            return this;
        }

        public final a<T> d(boolean z) {
            this.z = z;
            return this;
        }

        public final aa<T> a() {
            return new aa<>(this, (byte) 0);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        com.yandex.mobile.ads.b bVar = this.c;
        parcel.writeInt(bVar == null ? -1 : bVar.ordinal());
        bt btVar = this.q;
        parcel.writeInt(btVar != null ? btVar.ordinal() : -1);
        parcel.writeString(this.f);
        parcel.writeString(this.d);
        parcel.writeString(this.o);
        parcel.writeParcelable(this.g, i);
        parcel.writeInt(this.D);
        parcel.writeInt(this.E);
        parcel.writeStringList(this.h);
        parcel.writeStringList(this.i);
        parcel.writeStringList(this.j);
        parcel.writeList(this.l);
        parcel.writeList(this.m);
        parcel.writeInt(this.z);
        parcel.writeInt(this.A);
        parcel.writeInt(this.B);
        parcel.writeInt(this.C);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeString(this.p);
        parcel.writeString(this.r);
        parcel.writeParcelable(this.s, i);
        parcel.writeParcelable(this.t, i);
        parcel.writeSerializable(this.u.getClass());
        parcel.writeValue(this.u);
        parcel.writeByte(this.v ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.w ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.x ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.y ? (byte) 1 : (byte) 0);
    }

    protected aa(Parcel parcel) {
        int i = parcel.readInt();
        T t = null;
        this.c = i == -1 ? null : com.yandex.mobile.ads.b.values()[i];
        int i2 = parcel.readInt();
        this.q = i2 == -1 ? null : bt.values()[i2];
        this.f = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.g = (ar) parcel.readParcelable(ar.class.getClassLoader());
        this.D = parcel.readInt();
        this.E = parcel.readInt();
        this.h = parcel.createStringArrayList();
        this.i = parcel.createStringArrayList();
        this.j = parcel.createStringArrayList();
        ArrayList arrayList = new ArrayList();
        this.l = arrayList;
        parcel.readList(arrayList, Long.class.getClassLoader());
        ArrayList arrayList2 = new ArrayList();
        this.m = arrayList2;
        parcel.readList(arrayList2, Integer.class.getClassLoader());
        this.z = parcel.readInt();
        this.A = parcel.readInt();
        this.B = parcel.readInt();
        this.C = parcel.readInt();
        this.n = parcel.readString();
        this.o = parcel.readString();
        this.p = parcel.readString();
        this.r = parcel.readString();
        this.s = (bu) parcel.readParcelable(bu.class.getClassLoader());
        this.t = (by) parcel.readParcelable(by.class.getClassLoader());
        Class cls = (Class) parcel.readSerializable();
        this.u = cls != null ? (T) parcel.readValue(cls.getClassLoader()) : t;
        this.v = parcel.readByte() != 0;
        this.w = parcel.readByte() != 0;
        this.x = parcel.readByte() != 0;
        this.y = parcel.readByte() != 0;
    }
}
