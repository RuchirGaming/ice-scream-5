package com.inmobi.media;

import android.graphics.Point;
import java.util.Locale;

/* JADX INFO: compiled from: NativeAssetStyle.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class bi {
    public Point a;
    public Point b;
    public Point c;
    public Point d;
    protected String e;
    protected String f;
    protected String g;
    protected float h;
    protected String i;
    protected String j;
    protected bq k;

    public bi() {
        this.a = new Point(0, 0);
        this.c = new Point(0, 0);
        this.b = new Point(0, 0);
        this.d = new Point(0, 0);
        this.e = "none";
        this.f = "straight";
        this.h = 10.0f;
        this.i = "#ff000000";
        this.j = "#00000000";
        this.g = "fill";
        this.k = null;
    }

    public bi(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, String str, String str2, String str3, String str4, bq bqVar) {
        this(i, i2, i3, i4, i5, i6, i7, i8, "fill", str, str2, str3, str4, bqVar);
    }

    public bi(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, String str, String str2, String str3, String str4, String str5, bq bqVar) {
        this.a = new Point(i3, i4);
        this.b = new Point(i7, i8);
        this.c = new Point(i, i2);
        this.d = new Point(i5, i6);
        this.e = str2;
        this.f = str3;
        this.h = 10.0f;
        this.g = str;
        this.i = str4.length() == 0 ? "#ff000000" : str4;
        this.j = str5.length() == 0 ? "#00000000" : str5;
        this.k = bqVar;
    }

    public final String a() {
        return this.e;
    }

    public final String b() {
        return this.f;
    }

    public final float c() {
        return this.h;
    }

    public final String d() {
        return this.i.toLowerCase(Locale.US);
    }

    public String e() {
        return this.j.toLowerCase(Locale.US);
    }

    public final String f() {
        return this.g;
    }

    public final bq g() {
        return this.k;
    }
}
